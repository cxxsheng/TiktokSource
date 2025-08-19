package com.bytedance.android.live.broadcast.liveprocast.service;

import X.C0PLG;
import X.C0PLH;
import X.C0PLU;
import X.C0PLW;
import X.C1446110ncs;
import X.C2359291HGy;
import X.C303170Bnk;
import X.C645340PCv;
import X.C645350PCw;
import X.C657202ad;
import X.InterfaceC1162204Zt;
import X.InterfaceC20862516dg;
import X.InterfaceC2213031Bcg;
import X.InterfaceC2213151Bcs;
import X.InterfaceC646430PHa;
import X.InterfaceC647480PLb;
import X.InterfaceC647670PLu;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProGameByteSinkManager;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.TimeUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS191S1100000_15;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS41S2000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveProGameByteSinkManager implements InterfaceC647670PLu {
    public static final CopyOnWriteArrayList<LiveProGameByteSinkManager> LJIIJ = new CopyOnWriteArrayList<>();
    public final String LIZ;
    public C0PLG LIZJ;
    public AudioDeviceModule.AudioRenderSink LJFF;
    public boolean LJI;
    public final Map<String, String> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("标清", "ld"), TuplesKt.to("高清", "sd"), TuplesKt.to("超清", "hd"), TuplesKt.to("蓝光", "uhd"), TuplesKt.to("", "hd"), TuplesKt.to(null, "hd"), TuplesKt.to("ld", "标清"), TuplesKt.to("sd", "高清"), TuplesKt.to("hd", "超清"), TuplesKt.to("uhd", "蓝光"));
    public final CompositeDisposable LIZLLL = new CompositeDisposable();
    public LiveMode LJ = LiveMode.UNDEFINED;
    public final C645350PCw LJII = new InterfaceC2213151Bcs() { // from class: X.0PCw
        public static void LIZJ(InterfaceC639450Ovs interfaceC639450Ovs) {
            if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
                interfaceC639450Ovs.switchVideoCapture(4);
                return;
            }
            Object[] objArr = {4};
            if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
                interfaceC639450Ovs.switchVideoCapture(4);
                return;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
            extraInfo.setHashTokenValue(-1641503805);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
            interfaceC639450Ovs.switchVideoCapture(4);
        }

        @Override // X.InterfaceC2213151Bcs
        public final void LIZIZ(int i, int i2) {
        }

        @Override // X.InterfaceC2213151Bcs
        public final void LIZ(int i, float[] fArr, int i2, int i3, String key, boolean z) {
            Object objCreateFailure;
            String currentScene;
            C0PLG c0plg;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
            LiveCore liveCore;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ2;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ3;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ4;
            C0PLW liveByteCastSinkService;
            Intrinsics.checkNotNullParameter(key, "key");
            LiveProGameByteSinkManager liveProGameByteSinkManager = this.LIZ;
            try {
                IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
                    currentScene = liveByteCastSinkService.getCurrentScene();
                } else {
                    currentScene = null;
                }
                if (Intrinsics.areEqual(currentScene, "douyin_screencast") && Intrinsics.areEqual(liveProGameByteSinkManager.LIZ, "broadcast_page") && (c0plg = liveProGameByteSinkManager.LIZJ) != null && (interfaceC639450OvsLJIIIZ = c0plg.LJIIIZ()) != null && (liveCore = interfaceC639450OvsLJIIIZ.getLiveCore()) != null) {
                    if (liveCore.getBuilder().getVideoCaptureDevice() != 4) {
                        C0PLG c0plg2 = liveProGameByteSinkManager.LIZJ;
                        if (c0plg2 != null && (interfaceC639450OvsLJIIIZ4 = c0plg2.LJIIIZ()) != null) {
                            LIZJ(interfaceC639450OvsLJIIIZ4);
                        }
                        C0PLG c0plg3 = liveProGameByteSinkManager.LIZJ;
                        if (c0plg3 != null && (interfaceC639450OvsLJIIIZ3 = c0plg3.LJIIIZ()) != null) {
                            interfaceC639450OvsLJIIIZ3.LIZJ();
                        }
                    }
                    C0PLG c0plg4 = liveProGameByteSinkManager.LIZJ;
                    if (c0plg4 != null && (interfaceC639450OvsLJIIIZ2 = c0plg4.LJIIIZ()) != null) {
                        interfaceC639450OvsLJIIIZ2.LJII(i, fArr, TimeUtils.currentTimeMs(), new Bundle());
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveprocast.se.LiveProGameByteSinkManager$gameFrameAvailableListener$1", "onTextureFrameAvailable", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                ALogger.i("LiveProGameByteSinkManager", StringBuilderCache.release(sb));
            }
        }
    };
    public final C0PLH LJIIIIZZ = new InterfaceC2213031Bcg() { // from class: X.0PLH
        @Override // X.InterfaceC2213031Bcg
        public final void onConnected(String scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (this.LIZ.LJ == LiveMode.SCREEN_RECORD) {
                ToastUtil.centerToast("手机投屏连接成功");
            }
        }

        @Override // X.InterfaceC2213031Bcg
        public final void LIZ(JsonObject jsonObject) {
            if (Intrinsics.areEqual("source_clarity_change_message", "source_clarity_change_message") && jsonObject != null) {
                LiveProGameByteSinkManager liveProGameByteSinkManager = this.LIZ;
                if (jsonObject.has("quality")) {
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS191S1100000_15(liveProGameByteSinkManager, jsonObject.get("quality").getAsString(), 3));
                }
            }
        }

        @Override // X.InterfaceC2213031Bcg
        public final void LIZIZ(int i, String deviceName, String disconnectReason) {
            Context sceneContext;
            Context sceneContext2;
            Intrinsics.checkNotNullParameter(deviceName, "deviceName");
            Intrinsics.checkNotNullParameter(disconnectReason, "disconnectReason");
            LiveProGameByteSinkManager liveProGameByteSinkManager = this.LIZ;
            try {
                String str = liveProGameByteSinkManager.LIZ;
                Unit unit = null;
                if (Intrinsics.areEqual(str, "take_page")) {
                    if (Intrinsics.areEqual(disconnectReason, "error")) {
                        C0PLG c0plg = liveProGameByteSinkManager.LIZJ;
                        if (c0plg != null && (sceneContext2 = c0plg.getSceneContext()) != null) {
                            if (!(sceneContext2 instanceof FragmentActivity)) {
                                return;
                            }
                            FragmentManager supportFragmentManager = ((FragmentActivity) sceneContext2).getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            InterfaceC647480PLb interfaceC647480PLb = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class);
                            if (liveProGameByteSinkManager.LJ == LiveMode.SCREEN_RECORD && interfaceC647480PLb != null) {
                                interfaceC647480PLb.LLIIZ(sceneContext2, "取消", "连接的手游设备已断开，请重新连接后\n继续直播", new ALambdaS191S1100000_15(liveProGameByteSinkManager, deviceName, 2), new ALambdaS289S0300000_15(interfaceC647480PLb, supportFragmentManager, liveProGameByteSinkManager, 2));
                            }
                            liveProGameByteSinkManager.LIZJ("show", null);
                            unit = Unit.INSTANCE;
                        }
                    } else {
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS41S2000000_15(disconnectReason, deviceName, 1));
                        unit = Unit.INSTANCE;
                    }
                } else if (Intrinsics.areEqual(str, "broadcast_page")) {
                    C0PLG c0plg2 = liveProGameByteSinkManager.LIZJ;
                    if (c0plg2 != null && (sceneContext = c0plg2.getSceneContext()) != null) {
                        if (!(sceneContext instanceof FragmentActivity)) {
                            return;
                        }
                        FragmentManager supportFragmentManager2 = ((FragmentActivity) sceneContext).getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                        InterfaceC647480PLb interfaceC647480PLb2 = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class);
                        if (liveProGameByteSinkManager.LJ == LiveMode.SCREEN_RECORD && interfaceC647480PLb2 != null) {
                            interfaceC647480PLb2.LLIIZ(sceneContext, "取消", "连接的手游设备已断开，请重新连接后\n继续直播", new ALambdaS846S0100000_15(liveProGameByteSinkManager, 24), new ALambdaS289S0300000_15(interfaceC647480PLb2, supportFragmentManager2, liveProGameByteSinkManager, 3));
                        }
                        liveProGameByteSinkManager.LIZJ("show", null);
                        unit = Unit.INSTANCE;
                    }
                } else {
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveprocast.se.LiveProGameByteSinkManager$gameConnectionListener$1", "onDisconnected", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    };
    public final C645340PCv LJIIIZ = new InterfaceC646430PHa() { // from class: X.0PCv
        @Override // X.InterfaceC646430PHa
        public final void LIZ(long j, byte[] bArr, int i, int i2, boolean z) {
            Integer numValueOf;
            AudioDeviceModule.AudioRenderSink audioRenderSink;
            C0PLG c0plg;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ2;
            LiveCore liveCore;
            AudioDeviceModule adm;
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
            LiveProGameByteSinkManager liveProGameByteSinkManager = this.LIZ;
            if (!liveProGameByteSinkManager.LJI && (c0plg = liveProGameByteSinkManager.LIZJ) != null && (interfaceC639450OvsLJIIIZ = c0plg.LJIIIZ()) != null && interfaceC639450OvsLJIIIZ.getLiveCore() != null) {
                LiveProGameByteSinkManager liveProGameByteSinkManager2 = this.LIZ;
                C0PLG c0plg2 = liveProGameByteSinkManager2.LIZJ;
                if (c0plg2 != null && (interfaceC639450OvsLJIIIZ2 = c0plg2.LJIIIZ()) != null && (liveCore = interfaceC639450OvsLJIIIZ2.getLiveCore()) != null && (adm = liveCore.getADM()) != null) {
                    audioRenderSinkCreateRenderSink = adm.createRenderSink(48000, 2);
                }
                liveProGameByteSinkManager2.LJFF = audioRenderSinkCreateRenderSink;
                if (audioRenderSinkCreateRenderSink != null) {
                    audioRenderSinkCreateRenderSink.setQuirks(2L);
                }
                AudioDeviceModule.AudioRenderSink audioRenderSink2 = liveProGameByteSinkManager2.LJFF;
                if (audioRenderSink2 != null) {
                    audioRenderSink2.start();
                }
                liveProGameByteSinkManager2.LJI = true;
            }
            if (!z && (audioRenderSink = this.LIZ.LJFF) != null) {
                audioRenderSink.onData(byteBufferAllocateDirect, 1024, i, i2, j);
            }
        }
    };

    @Override // X.InterfaceC647670PLu
    public final void onPause() {
        C0PLW liveByteCastSinkService;
        C0PLW liveByteCastSinkService2;
        C0PLW liveByteCastSinkService3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(", onPause");
        ALogger.i("LiveProGameByteSinkManager", StringBuilderCache.release(sb));
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService3 = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService3.LJJJJJ("douyin_screencast", this.LJII);
        }
        IBroadcastService iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService2 != null && (liveByteCastSinkService2 = iBroadcastService2.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService2.LJLIIIL("douyin_screencast", this.LJIIIIZZ);
        }
        IBroadcastService iBroadcastService3 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService3 != null && (liveByteCastSinkService = iBroadcastService3.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.LJJJLZIJ("douyin_screencast", this.LJIIIZ);
        }
    }

    @Override // X.InterfaceC647670PLu
    public final void onResume() {
        C0PLW liveByteCastSinkService;
        C0PLW liveByteCastSinkService2;
        C0PLW liveByteCastSinkService3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(", onResume");
        ALogger.i("LiveProGameByteSinkManager", StringBuilderCache.release(sb));
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService3 = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService3.f1("douyin_screencast", this.LJII);
        }
        IBroadcastService iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService2 != null && (liveByteCastSinkService2 = iBroadcastService2.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService2.LJJLIL("douyin_screencast", this.LJIIIIZZ);
        }
        IBroadcastService iBroadcastService3 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService3 != null && (liveByteCastSinkService = iBroadcastService3.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.LJJJJIZL("douyin_screencast", this.LJIIIZ);
        }
    }

    @Override // X.InterfaceC647670PLu
    public final void onCreate() {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        Observable<LiveMode> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl12;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(", onCreate");
        ALogger.i("LiveProGameByteSinkManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onCreate: ");
        sb2.append(this.LJ);
        ALogger.i("LiveProGameByteSinkManager", StringBuilderCache.release(sb2));
        if (Intrinsics.areEqual(this.LIZ, "take_page")) {
            PreviewWidgetContext.H.getClass();
            PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
            if (previewWidgetContextLIZ == null || (interfaceC1162204ZtGl12 = previewWidgetContextLIZ.gl1()) == null || (value = interfaceC1162204ZtGl12.getValue()) == null) {
                value = LiveMode.UNDEFINED;
            }
            this.LJ = value;
            Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C1446110ncs.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 26), 14));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            this.LIZLLL.add(disposableSubscribe2);
            PreviewWidgetContext previewWidgetContextLIZ2 = C303170Bnk.LIZ();
            if (previewWidgetContextLIZ2 != null && (interfaceC1162204ZtGl1 = previewWidgetContextLIZ2.gl1()) != null && (observableOnValueChanged = interfaceC1162204ZtGl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 27), 14))) != null) {
                this.LIZLLL.add(disposableSubscribe);
            }
        }
    }

    @Override // X.InterfaceC647670PLu
    public final void onDestroy() {
        C0PLW liveByteCastSinkService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene:");
        sb.append(this.LIZ);
        sb.append(", liveMode:");
        sb.append(this.LJ);
        sb.append(", onDestroy");
        ALogger.i("LiveProGameByteSinkManager", StringBuilderCache.release(sb));
        CopyOnWriteArrayList<LiveProGameByteSinkManager> copyOnWriteArrayList = LJIIJ;
        copyOnWriteArrayList.remove(this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("gameManagerList size: ");
        sb2.append(copyOnWriteArrayList.size());
        ALogger.i("LiveProGameByteSinkManager", StringBuilderCache.release(sb2));
        if (copyOnWriteArrayList.size() == 0) {
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LIZ);
                sb3.append(", onDestroy, disconnect");
                ALogger.i("LiveProGameByteSinkManager", StringBuilderCache.release(sb3));
                liveByteCastSinkService.disconnect("");
            }
            ServiceManager.LJIIJJI(InterfaceC647480PLb.class);
            ServiceManager.LJIIJJI(InterfaceC20862516dg.class);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.LIZ);
            sb4.append(", unregisterService success");
            ALogger.i("LiveProGameByteSinkManager", StringBuilderCache.release(sb4));
        }
        this.LIZJ = null;
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.LJFF;
        if (audioRenderSink != null) {
            audioRenderSink.stop();
        }
        AudioDeviceModule.AudioRenderSink audioRenderSink2 = this.LJFF;
        if (audioRenderSink2 != null) {
            audioRenderSink2.release();
        }
        this.LJFF = null;
        this.LJI = false;
        this.LIZLLL.dispose();
    }

    @Override // X.InterfaceC647670PLu
    public final InterfaceC647670PLu LIZIZ(C0PLG c0plg) {
        this.LIZJ = c0plg;
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0PCw] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0PLH] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0PCv] */
    public LiveProGameByteSinkManager(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC647670PLu
    public final void LIZ(int i) {
        Object objCreateFailure;
        C0PLW liveByteCastSinkService;
        ALogger.i("LiveProGameByteSinkManager", "sendBroadcastStatusToLivePro: " + i);
        try {
            HashMap map = new HashMap();
            map.put(Scene.SCENE_SERVICE, "douyin_camera");
            map.put("system", "Android");
            map.put("app", "douyin");
            map.put("status", String.valueOf(i));
            String string = C657202ad.LIZIZ(map).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
                liveByteCastSinkService.LJLLLL(string);
                ALogger.i("LiveProGameByteSinkManager", "sendBroadcastStatusToLivePro success");
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveprocast.se.LiveProGameByteSinkManager", "sendBroadcastStatusToLivePro", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            ALogger.e("LiveProGameByteSinkManager", "sendBroadcastStatusToLivePro failed");
        }
    }

    public final void LIZJ(String str, String str2) {
        String str3;
        LiveProGameByteSinkManager liveProGameByteSinkManagerLIZIZ = C0PLU.LIZIZ("game");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("event_type", str);
        pairArr[1] = TuplesKt.to("live_type", "game");
        if (liveProGameByteSinkManagerLIZIZ != null) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[2] = TuplesKt.to("is_live", str3);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (str2 != null) {
            mapMutableMapOf.put("click_area", str2);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_multi_device_live_abnormal_disconnect", mapMutableMapOf, new Object[0]);
    }
}
