package com.bytedance.android.live.broadcast.liveexternalcast;

import X.C06KB;
import X.C0PLG;
import X.C0PLJ;
import X.C0PLK;
import X.C0PLR;
import X.C0PLW;
import X.C1446110ncs;
import X.C2359291HGy;
import X.C303170Bnk;
import X.C639320Ovf;
import X.C645330PCu;
import X.C645360PCx;
import X.InterfaceC1162204Zt;
import X.InterfaceC2213031Bcg;
import X.InterfaceC2213151Bcs;
import X.InterfaceC646430PHa;
import X.InterfaceC647670PLu;
import Y.AConsumerS102S0100000_15;
import Y.AObserverS245S0100000_15;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalByteSinkManager;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcastgame.api.xplay.LiveCoreUtilsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class LiveExternalByteSinkManager implements InterfaceC647670PLu {
    public static int LJIILL = -1;
    public static final CopyOnWriteArrayList<LiveExternalByteSinkManager> LJIILLIIL = new CopyOnWriteArrayList<>();
    public static String LJIIZILJ = "external_camera";
    public final String LIZ;
    public C0PLG LIZIZ;
    public LiveLoadingDialog LIZLLL;
    public long LJ;
    public boolean LJFF;
    public boolean LJI;
    public C639320Ovf LJIIIIZZ;
    public AudioDeviceModule.AudioRenderSink LJIIIZ;
    public boolean LJIIJ;
    public final CompositeDisposable LIZJ = new CompositeDisposable();
    public LiveMode LJII = LiveMode.UNDEFINED;
    public final AObserverS245S0100000_15 LJIIJJI = new AObserverS245S0100000_15(this, 0);
    public final C645360PCx LJIIL = new InterfaceC2213151Bcs() { // from class: X.0PCx
        @Override // X.InterfaceC2213151Bcs
        public final void LIZIZ(int i, int i2) {
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
            LiveCore liveCore;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ2;
            LiveCore liveCore2;
            if (Intrinsics.areEqual(this.LIZ.LIZ, "broadcast_page")) {
                return;
            }
            LiveExternalByteSinkManager liveExternalByteSinkManager = this.LIZ;
            if (liveExternalByteSinkManager.LJIIIIZZ == null) {
                C639320Ovf c639320Ovf = new C639320Ovf();
                C0PLG c0plg = liveExternalByteSinkManager.LIZIZ;
                if (c0plg != null && (interfaceC639450OvsLJIIIZ2 = c0plg.LJIIIZ()) != null && (liveCore2 = interfaceC639450OvsLJIIIZ2.getLiveCore()) != null) {
                    LiveCoreUtilsKt.LIZ(liveCore2, c639320Ovf);
                }
                liveExternalByteSinkManager.LJIIIIZZ = c639320Ovf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("backup old push params: ");
                sb.append(liveExternalByteSinkManager.LJIIIIZZ);
                ALogger.d("LiveExternalByteSinkManager", StringBuilderCache.release(sb));
            }
            C639320Ovf c639320Ovf2 = new C639320Ovf();
            c639320Ovf2.LJFF(1);
            c639320Ovf2.LJI(Integer.valueOf(i));
            c639320Ovf2.LJ(Integer.valueOf(i2));
            C0PLG c0plg2 = this.LIZ.LIZIZ;
            if (c0plg2 != null && (interfaceC639450OvsLJIIIZ = c0plg2.LJIIIZ()) != null && (liveCore = interfaceC639450OvsLJIIIZ.getLiveCore()) != null) {
                LiveCoreUtilsKt.LIZIZ(liveCore, c639320Ovf2);
            }
        }

        @Override // X.InterfaceC2213151Bcs
        public final void LIZ(int i, float[] fArr, int i2, int i3, String key, boolean z) {
            Object objCreateFailure;
            String currentScene;
            LiveLoadingDialog liveLoadingDialog;
            LiveLoadingDialog liveLoadingDialog2;
            C0PLW liveByteCastSinkService;
            Intrinsics.checkNotNullParameter(key, "key");
            LiveExternalByteSinkManager liveExternalByteSinkManager = this.LIZ;
            try {
                IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
                    currentScene = liveByteCastSinkService.getCurrentScene();
                } else {
                    currentScene = null;
                }
                if (Intrinsics.areEqual(currentScene, "external_camera")) {
                    if (z) {
                        liveExternalByteSinkManager.getClass();
                        LiveExternalByteSinkManager.LJFF();
                    }
                    if (Intrinsics.areEqual(liveExternalByteSinkManager.LIZ, "take_page")) {
                        if (liveExternalByteSinkManager.LJII == LiveMode.VIDEO) {
                            liveExternalByteSinkManager.LJII(i, i2, i3, fArr);
                            if ((z || ((liveLoadingDialog2 = liveExternalByteSinkManager.LIZLLL) != null && liveLoadingDialog2.isShowing())) && (liveLoadingDialog = liveExternalByteSinkManager.LIZLLL) != null) {
                                liveLoadingDialog.cancel();
                            }
                        }
                    } else if (Intrinsics.areEqual(liveExternalByteSinkManager.LIZ, "broadcast_page")) {
                        liveExternalByteSinkManager.LJII(i, i2, i3, fArr);
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveexternalcast.LiveExternalByteSinkManager$frameAvailableListener$1", "onTextureFrameAvailable", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                ALogger.i("LiveExternalByteSinkManager", StringBuilderCache.release(sb));
            }
        }
    };
    public final C0PLJ LJIILIIL = new InterfaceC2213031Bcg() { // from class: X.0PLJ
        public static void LIZJ(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
            if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
                interfaceC639450Ovs.switchVideoCapture(i);
                return;
            }
            Object[] objArr = {Integer.valueOf(i)};
            if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
                interfaceC639450Ovs.switchVideoCapture(i);
                return;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
            extraInfo.setHashTokenValue(-392356874);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
            interfaceC639450Ovs.switchVideoCapture(i);
        }

        @Override // X.InterfaceC2213031Bcg
        public final void LIZ(JsonObject jsonObject) {
            Intrinsics.areEqual("source_clarity_change_message", "source_clarity_change_message");
        }

        @Override // X.InterfaceC2213031Bcg
        public final void onConnected(String scene) {
            C0PLR c0plrLJJJLIIL;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            Intrinsics.checkNotNullParameter(scene, "scene");
            this.LIZ.LJ = System.currentTimeMillis();
            ToastUtil.centerToast("相机设备连接成功");
            this.LIZ.getClass();
            C0PLK c0plk = (C0PLK) ServiceManager.getService(C0PLK.class);
            String str6 = null;
            if (c0plk != null) {
                c0plrLJJJLIIL = c0plk.LJJJLIIL();
            } else {
                c0plrLJJJLIIL = null;
            }
            Integer first = LivePluginProperties.LIVE_BROADCAST_PREVIEW_LANDSCAPE_RATIO.LIZ().getFirst();
            if (first != null && first.intValue() == 0) {
                str = "vertical";
            } else {
                str = "horizontal";
            }
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Pair[] pairArr = new Pair[6];
            if (c0plrLJJJLIIL != null) {
                str2 = c0plrLJJJLIIL.LJI;
            } else {
                str2 = null;
            }
            pairArr[0] = TuplesKt.to("device_name", str2);
            AnchorVideoResolutionManager anchorVideoResolutionManager = AnchorVideoResolutionManager.LIZ;
            if (c0plrLJJJLIIL == null || (str3 = c0plrLJJJLIIL.LIZIZ) == null) {
                str3 = "";
            }
            anchorVideoResolutionManager.getClass();
            pairArr[1] = TuplesKt.to("clarity", AnchorVideoResolutionManager.LJIILIIL(str3));
            pairArr[2] = TuplesKt.to("result", String.valueOf(1));
            pairArr[3] = TuplesKt.to("shooting_mode", str);
            pairArr[4] = TuplesKt.to("reson", "");
            if (c0plrLJJJLIIL != null) {
                str4 = c0plrLJJJLIIL.LJ;
            } else {
                str4 = null;
            }
            pairArr[5] = TuplesKt.to("device_model", str4);
            iLiveLoggerLIZLLL.sendLog("livesdk_camera_live_take_connect_result", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class, Room.class);
            ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
            Pair[] pairArr2 = new Pair[2];
            if (c0plrLJJJLIIL != null) {
                str5 = c0plrLJJJLIIL.LJI;
            } else {
                str5 = null;
            }
            pairArr2[0] = TuplesKt.to("camera_company", str5);
            if (c0plrLJJJLIIL != null) {
                str6 = c0plrLJJJLIIL.LJ;
            }
            pairArr2[1] = TuplesKt.to("camera_type", str6);
            iLiveLoggerLIZLLL2.sendLog("livesdk_bytecast_sport_camera_onconnect_tech", MapsKt__MapsKt.mapOf(pairArr2), Room.class);
        }

        @Override // X.InterfaceC2213031Bcg
        public final void LIZIZ(int i, String deviceName, String disconnectReason) {
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
            LiveCore liveCore;
            AudioDeviceModule adm;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ2;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ3;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ4;
            LiveCore liveCore2;
            Intrinsics.checkNotNullParameter(deviceName, "deviceName");
            Intrinsics.checkNotNullParameter(disconnectReason, "disconnectReason");
            LiveExternalByteSinkManager liveExternalByteSinkManager = this.LIZ;
            try {
                C639320Ovf c639320Ovf = liveExternalByteSinkManager.LJIIIIZZ;
                if (c639320Ovf != null) {
                    C0PLG c0plg = liveExternalByteSinkManager.LIZIZ;
                    if (c0plg != null && (interfaceC639450OvsLJIIIZ4 = c0plg.LJIIIZ()) != null && (liveCore2 = interfaceC639450OvsLJIIIZ4.getLiveCore()) != null) {
                        LiveCoreUtilsKt.LIZIZ(liveCore2, c639320Ovf);
                    }
                    liveExternalByteSinkManager.LJIIIIZZ = null;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("restoreOldPushStream old push params: ");
                    sb.append(liveExternalByteSinkManager.LJIIIIZZ);
                    ALogger.d("LiveExternalByteSinkManager", StringBuilderCache.release(sb));
                }
                liveExternalByteSinkManager.LJ(i, disconnectReason);
                String str = liveExternalByteSinkManager.LIZ;
                if (Intrinsics.areEqual(str, "take_page")) {
                    C0PLG c0plg2 = liveExternalByteSinkManager.LIZIZ;
                    if (c0plg2 != null && (interfaceC639450OvsLJIIIZ3 = c0plg2.LJIIIZ()) != null) {
                        interfaceC639450OvsLJIIIZ3.LIZIZ();
                    }
                    C0PLG c0plg3 = liveExternalByteSinkManager.LIZIZ;
                    if (c0plg3 != null && (interfaceC639450OvsLJIIIZ2 = c0plg3.LJIIIZ()) != null) {
                        int i2 = LiveExternalByteSinkManager.LJIILL;
                        if (i2 < 0) {
                            i2 = 1;
                        }
                        LIZJ(interfaceC639450OvsLJIIIZ2, i2);
                    }
                    AudioDeviceModule.AudioRenderSink audioRenderSink = liveExternalByteSinkManager.LJIIIZ;
                    if (audioRenderSink != null) {
                        audioRenderSink.enableMix2Output(true);
                    }
                    C0PLG c0plg4 = liveExternalByteSinkManager.LIZIZ;
                    if (c0plg4 != null && (interfaceC639450OvsLJIIIZ = c0plg4.LJIIIZ()) != null && (liveCore = interfaceC639450OvsLJIIIZ.getLiveCore()) != null && (adm = liveCore.getADM()) != null) {
                        adm.setMicMute(false);
                    }
                    if (!Intrinsics.areEqual(disconnectReason, "local")) {
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(liveExternalByteSinkManager, 18));
                    } else {
                        ToastUtil.centerToast("相机设备已断开");
                    }
                } else if (Intrinsics.areEqual(str, "broadcast_page")) {
                    liveExternalByteSinkManager.LJI = true;
                    liveExternalByteSinkManager.LJIIIZ();
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveexternalcast.LiveExternalByteSinkManager$connectionListener$1", "onDisconnected", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    };
    public final C645330PCu LJIILJJIL = new InterfaceC646430PHa() { // from class: X.0PCu
        @Override // X.InterfaceC646430PHa
        public final void LIZ(long j, byte[] bArr, int i, int i2, boolean z) throws JSONException {
            Integer numValueOf;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
            LiveCore liveCore;
            AudioDeviceModule adm;
            C0PLG c0plg;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ2;
            LiveCore liveCore2;
            AudioDeviceModule adm2;
            AudioDeviceModule.AudioRenderSink audioRenderSink;
            C0PLG c0plg2;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ3;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ4;
            LiveCore liveCore3;
            AudioDeviceModule adm3;
            AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSink = null;
            if (bArr != null) {
                numValueOf = Integer.valueOf(bArr.length);
            } else {
                numValueOf = null;
            }
            Intrinsics.checkNotNull(numValueOf);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(numValueOf.intValue());
            if (byteBufferAllocateDirect != null) {
                byteBufferAllocateDirect.put(bArr);
                byteBufferAllocateDirect.flip();
            }
            LiveExternalByteSinkManager liveExternalByteSinkManager = this.LIZ;
            if (!liveExternalByteSinkManager.LJIIJ && (c0plg2 = liveExternalByteSinkManager.LIZIZ) != null && (interfaceC639450OvsLJIIIZ3 = c0plg2.LJIIIZ()) != null && interfaceC639450OvsLJIIIZ3.getLiveCore() != null) {
                LiveExternalByteSinkManager liveExternalByteSinkManager2 = this.LIZ;
                C0PLG c0plg3 = liveExternalByteSinkManager2.LIZIZ;
                if (c0plg3 != null && (interfaceC639450OvsLJIIIZ4 = c0plg3.LJIIIZ()) != null && (liveCore3 = interfaceC639450OvsLJIIIZ4.getLiveCore()) != null && (adm3 = liveCore3.getADM()) != null) {
                    audioRenderSinkCreateRenderSink = adm3.createRenderSink(48000, 2);
                }
                liveExternalByteSinkManager2.LJIIIZ = audioRenderSinkCreateRenderSink;
                if (audioRenderSinkCreateRenderSink != null) {
                    audioRenderSinkCreateRenderSink.setQuirks(2L);
                }
                AudioDeviceModule.AudioRenderSink audioRenderSink2 = liveExternalByteSinkManager2.LJIIIZ;
                if (audioRenderSink2 != null) {
                    audioRenderSink2.enableMix2Output(false);
                }
                AudioDeviceModule.AudioRenderSink audioRenderSink3 = liveExternalByteSinkManager2.LJIIIZ;
                if (audioRenderSink3 != null) {
                    audioRenderSink3.start();
                }
                liveExternalByteSinkManager2.LJIIJ = true;
            }
            if (!z && (audioRenderSink = this.LIZ.LJIIIZ) != null) {
                audioRenderSink.onData(byteBufferAllocateDirect, 1024, i, i2, j);
            }
            C0PLG c0plg4 = this.LIZ.LIZIZ;
            if (c0plg4 != null && (interfaceC639450OvsLJIIIZ = c0plg4.LJIIIZ()) != null && (liveCore = interfaceC639450OvsLJIIIZ.getLiveCore()) != null && (adm = liveCore.getADM()) != null && !adm.isMute() && (c0plg = this.LIZ.LIZIZ) != null && (interfaceC639450OvsLJIIIZ2 = c0plg.LJIIIZ()) != null && (liveCore2 = interfaceC639450OvsLJIIIZ2.getLiveCore()) != null && (adm2 = liveCore2.getADM()) != null) {
                adm2.setMicMute(true);
            }
        }
    };

    @Override // X.InterfaceC647670PLu
    public final void LIZ(int i) {
    }

    public final void LJIIIIZZ() {
        C0PLW liveByteCastSinkService;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.f1(LJIIZILJ, this.LJIIL);
            liveByteCastSinkService.LJJJJIZL(LJIIZILJ, this.LJIILJJIL);
        }
    }

    public final void LJIIJ() {
        C0PLW liveByteCastSinkService;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.LJJJJJ(LJIIZILJ, this.LJIIL);
            liveByteCastSinkService.LJJJLZIJ(LJIIZILJ, this.LJIILJJIL);
        }
    }

    public static boolean LIZLLL() {
        IBroadcastService iBroadcastService;
        C0PLW liveByteCastSinkService;
        if (!Intrinsics.areEqual(LJIIZILJ, "external_camera") || (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) == null || (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) == null || !liveByteCastSinkService.isConnected()) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ() {
        Context sceneContext;
        C0PLG c0plg = this.LIZIZ;
        if (c0plg != null && (sceneContext = c0plg.getSceneContext()) != null && (sceneContext instanceof FragmentActivity) && !this.LJFF) {
            this.LJI = false;
            C0PLK c0plk = (C0PLK) ServiceManager.getService(C0PLK.class);
            if (c0plk != null) {
                c0plk.LJLIL(sceneContext, new ALambdaS540S0200000_15(this, sceneContext, 2), new ALambdaS846S0100000_15(this, 20), new ALambdaS846S0100000_15(this, 21));
            }
            LIZJ("show", null);
        }
    }

    @Override // X.InterfaceC647670PLu
    public final void onPause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(", onPause");
        ALogger.i("LiveExternalByteSinkManager", StringBuilderCache.release(sb));
        if (LIZLLL()) {
            LJIIJ();
        }
    }

    @Override // X.InterfaceC647670PLu
    public final void onResume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(", onResume");
        ALogger.i("LiveExternalByteSinkManager", StringBuilderCache.release(sb));
        if (LIZLLL()) {
            LJIIIIZZ();
        }
    }

    public static void LJFF() {
        C0PLR c0plrLJJJLIIL;
        String str;
        C0PLK c0plk = (C0PLK) ServiceManager.getService(C0PLK.class);
        String str2 = null;
        if (c0plk != null) {
            c0plrLJJJLIIL = c0plk.LJJJLIIL();
        } else {
            c0plrLJJJLIIL = null;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[2];
        if (c0plrLJJJLIIL != null) {
            str = c0plrLJJJLIIL.LJI;
        } else {
            str = null;
        }
        pairArr[0] = TuplesKt.to("camera_company", str);
        if (c0plrLJJJLIIL != null) {
            str2 = c0plrLJJJLIIL.LJ;
        }
        pairArr[1] = TuplesKt.to("camera_type", str2);
        iLiveLoggerLIZLLL.sendLog("livesdk_bytecast_sport_camera_oncast_tech", MapsKt__MapsKt.mapOf(pairArr), Room.class);
    }

    @Override // X.InterfaceC647670PLu
    public final void onDestroy() {
        C0PLW liveByteCastSinkService;
        C0PLW liveByteCastSinkService2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(", onDestroy");
        ALogger.i("LiveExternalByteSinkManager", StringBuilderCache.release(sb));
        CopyOnWriteArrayList<LiveExternalByteSinkManager> copyOnWriteArrayList = LJIILLIIL;
        copyOnWriteArrayList.remove(this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("managerList size: ");
        sb2.append(copyOnWriteArrayList.size());
        ALogger.i("LiveExternalByteSinkManager", StringBuilderCache.release(sb2));
        if (Intrinsics.areEqual(LJIIZILJ, "external_camera")) {
            LJIIJ();
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService != null && (liveByteCastSinkService2 = iBroadcastService.getLiveByteCastSinkService()) != null) {
                liveByteCastSinkService2.LJLIIIL(LJIIZILJ, this.LJIILIIL);
            }
        }
        if (copyOnWriteArrayList.size() == 0) {
            IBroadcastService iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService2 != null && (liveByteCastSinkService = iBroadcastService2.getLiveByteCastSinkService()) != null && Intrinsics.areEqual(liveByteCastSinkService.getCurrentScene(), "external_camera")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LIZ);
                sb3.append(", onDestroy, disconnect");
                ALogger.i("LiveExternalByteSinkManager", StringBuilderCache.release(sb3));
                liveByteCastSinkService.disconnect("");
            }
            ServiceManager.LJIIJJI(C0PLK.class);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.LIZ);
            sb4.append(", unregisterService success");
            ALogger.i("LiveExternalByteSinkManager", StringBuilderCache.release(sb4));
        }
        this.LIZIZ = null;
        this.LIZJ.dispose();
    }

    @Override // X.InterfaceC647670PLu
    public final void onCreate() {
        DataCenter dataCenter;
        DataCenter dataCenter2;
        C0PLW liveByteCastSinkService;
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        Observable<LiveMode> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl12;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(", onCreate");
        ALogger.i("LiveExternalByteSinkManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onCreate: ");
        sb2.append(this.LJII);
        ALogger.i("LiveExternalByteSinkManager", StringBuilderCache.release(sb2));
        if (Intrinsics.areEqual(this.LIZ, "take_page")) {
            PreviewWidgetContext.H.getClass();
            PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
            if (previewWidgetContextLIZ == null || (interfaceC1162204ZtGl12 = previewWidgetContextLIZ.gl1()) == null || (value = interfaceC1162204ZtGl12.getValue()) == null) {
                value = LiveMode.UNDEFINED;
            }
            this.LJII = value;
            Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C1446110ncs.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 21), 12));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            this.LIZJ.add(disposableSubscribe2);
            PreviewWidgetContext previewWidgetContextLIZ2 = C303170Bnk.LIZ();
            if (previewWidgetContextLIZ2 != null && (interfaceC1162204ZtGl1 = previewWidgetContextLIZ2.gl1()) != null && (observableOnValueChanged = interfaceC1162204ZtGl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 22), 12))) != null) {
                this.LIZJ.add(disposableSubscribe);
            }
        } else if (Intrinsics.areEqual(this.LIZ, "broadcast_page")) {
            C0PLG c0plg = this.LIZIZ;
            if (c0plg != null && (dataCenter2 = c0plg.getDataCenter()) != null) {
                dataCenter2.observe("data_broadcast_pause_state", this.LJIIJJI);
            }
            if (C06KB.LIZ.getValue().LJII()) {
                ALogger.i("LiveExternalByteSinkManager", "optVerticalLandScape setListener");
                C0PLG c0plg2 = this.LIZIZ;
                if (c0plg2 != null && (dataCenter = c0plg2.getDataCenter()) != null) {
                    dataCenter.observe("cmd_anchor_broadcast_start", new AObserverS245S0100000_15(this, 1));
                }
            }
        }
        if (Intrinsics.areEqual(LJIIZILJ, "external_camera")) {
            LJIIIIZZ();
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
                liveByteCastSinkService.LJJLIL(LJIIZILJ, this.LJIILIIL);
            }
        }
    }

    @Override // X.InterfaceC647670PLu
    public final InterfaceC647670PLu LIZIZ(C0PLG c0plg) {
        this.LIZIZ = c0plg;
        return this;
    }

    public final void LJI(boolean z) {
        if (!z) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(this, 19));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0PCx] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0PLJ] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0PCu] */
    public LiveExternalByteSinkManager(String str) {
        this.LIZ = str;
    }

    public static void LIZJ(String str, String str2) {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("live_status", "living"));
        if (str2 != null) {
            mapMutableMapOf.put("btn_type", str2);
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_camera_live_take_device_disconnect_page_");
        sb.append(str);
        iLiveLoggerLIZLLL.sendLog(StringBuilderCache.release(sb), mapMutableMapOf, Room.class);
    }

    public final void LJ(int i, String str) {
        C0PLR c0plrLJJJLIIL;
        int i2;
        String str2;
        C0PLK c0plk = (C0PLK) ServiceManager.getService(C0PLK.class);
        String str3 = null;
        if (c0plk != null) {
            c0plrLJJJLIIL = c0plk.LJJJLIIL();
        } else {
            c0plrLJJJLIIL = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJ;
        int iHashCode = str.hashCode();
        if (iHashCode != -934610874) {
            if (iHashCode != 96784904) {
                if (iHashCode == 103145323 && str.equals("local")) {
                    i2 = 0;
                }
            } else {
                str.equals("error");
            }
            i2 = 2;
        } else if (str.equals("remote")) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[5];
        if (c0plrLJJJLIIL != null) {
            str2 = c0plrLJJJLIIL.LJI;
        } else {
            str2 = null;
        }
        pairArr[0] = TuplesKt.to("camera_company", str2);
        if (c0plrLJJJLIIL != null) {
            str3 = c0plrLJJJLIIL.LJ;
        }
        pairArr[1] = TuplesKt.to("camera_type", str3);
        pairArr[2] = TuplesKt.to("cast_duration", String.valueOf(jCurrentTimeMillis));
        pairArr[3] = TuplesKt.to("error_code", String.valueOf(i));
        pairArr[4] = TuplesKt.to("disconnect_type", String.valueOf(i2));
        iLiveLoggerLIZLLL.sendLog("livesdk_bytecast_sport_camera_ondisconnect_tech", MapsKt__MapsKt.mapOf(pairArr), Room.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(int r15, int r16, int r17, float[] r18) {
        /*
            r14 = this;
            r3 = r14
            X.0PLG r0 = r3.LIZIZ
            if (r0 == 0) goto Lab
            X.0Ovs r0 = r0.LJIIIZ()
            if (r0 == 0) goto Lab
            com.ss.avframework.livestreamv2.core.LiveCore r5 = r0.getLiveCore()
            if (r5 == 0) goto Lab
            com.ss.avframework.livestreamv2.core.LiveCore$Builder r0 = r5.getBuilder()
            int r0 = r0.getVideoCaptureDevice()
            r2 = 4
            if (r0 == r2) goto L84
            java.lang.String r1 = "LiveExternalByteSinkManager"
            java.lang.String r0 = "switchVideoCapture"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            com.ss.avframework.livestreamv2.core.LiveCore$Builder r0 = r5.getBuilder()
            int r0 = r0.getVideoCaptureDevice()
            com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalByteSinkManager.LJIILL = r0
            X.0PLG r0 = r3.LIZIZ
            if (r0 == 0) goto L77
            X.0Ovs r10 = r0.LJIIIZ()
            if (r10 == 0) goto L77
            r4 = 9200011(0x8c618b, float:1.2891961E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r10)
            if (r0 != 0) goto Lac
            r0 = 1
            java.lang.Object[] r11 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1 = 0
            r11[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r10, r11)
            if (r0 != 0) goto Lac
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)V"
            r13.<init>(r1, r0)
            r0 = 1872039917(0x6f950fed, float:9.226504E28)
            r13.setHashTokenValue(r0)
            r13.psm = r1
            r7 = 9200011(0x8c618b, float:1.2891961E-38)
            java.lang.String r8 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r9 = "switchVideoCapture"
            java.lang.String r12 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lac
        L77:
            X.0PLG r0 = r3.LIZIZ
            if (r0 == 0) goto L84
            X.0Ovs r0 = r0.LJIIIZ()
            if (r0 == 0) goto L84
            r0.LIZJ()
        L84:
            com.ss.avframework.livestreamv2.core.LiveCore$Builder r0 = r5.getBuilder()
            int r0 = r0.getVideoCaptureDevice()
            if (r0 != r2) goto Lab
            X.0PLG r0 = r3.LIZIZ
            if (r0 == 0) goto Lab
            X.0Ovs r0 = r0.LJIIIZ()
            if (r0 == 0) goto Lab
            long r5 = com.ss.avframework.utils.TimeUtils.currentTimeMs()
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            r4 = r18
            r3 = r17
            r2 = r16
            r1 = r15
            r0.LJIIIIZZ(r1, r2, r3, r4, r5, r7)
        Lab:
            return
        Lac:
            r10.switchVideoCapture(r2)
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalByteSinkManager.LJII(int, int, int, float[]):void");
    }
}
