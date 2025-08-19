package com.bytedance.android.live.pushstream;

import X.C0H29;
import X.C0QJA;
import X.C1450450njs;
import X.C1454510nqQ;
import X.C15863062w;
import X.C15873063g;
import X.C1599420rc9;
import X.C1614180rzx;
import X.C21058017Lz;
import X.C442650HHg;
import X.C628520OeF;
import X.C628610OeO;
import X.C628630OeQ;
import X.C628660OeT;
import X.C629360Ofb;
import X.C630130Ogq;
import X.C630400OhH;
import X.C630610Ohc;
import X.C630630Ohe;
import X.C630660Ohh;
import X.C630670Ohi;
import X.C630710Ohm;
import X.C630730Oho;
import X.C630740Ohp;
import X.C630940Oi9;
import X.C631000OiF;
import X.C631020OiH;
import X.C631050OiK;
import X.C631060OiL;
import X.C631450Oiy;
import X.C631510Oj4;
import X.C631520Oj5;
import X.C631740OjR;
import X.C633890Omu;
import X.C636960Orr;
import X.C638160Otn;
import X.C645180PCf;
import X.C937400aON;
import X.C944660aa5;
import X.InterfaceC629420Ofh;
import X.InterfaceC630700Ohl;
import X.InterfaceC630880Oi3;
import X.InterfaceC630920Oi7;
import X.InterfaceC631080OiN;
import X.InterfaceC637670Ot0;
import X.InterfaceC638400OuB;
import X.InterfaceC639450Ovs;
import X.InterfaceC912590ZkM;
import X.InterfaceC936960aNf;
import X.RunnableC630640Ohf;
import Y.ACallableS397S0100000_10;
import Y.AConsumerS102S0100000_15;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.view.SurfaceView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.IBroadcastApiService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveCompanyUtil;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.videocapture.control.VideoCaptureType;
import com.bytedance.android.liveffect.EffectWrapper;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdkapi.model.AVMonitorLogConfig;
import com.bytedance.android.livesdkapi.service.IPushStreamDataManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.ShortVideoAudioPushManager;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.control.IVideoCapturerControl;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.FilterManager;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.livestreamv2.filter.IEffectTrack;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.filter.ve.LiveAlgorithmParam;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.optimizer.live.sdk.dns.DnsOptimizer;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS97S1200000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class LiveStream4 implements InterfaceC639450Ovs {
    public static final float[] LJJJJJL = {-1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f};
    public final C630610Ohc LIZ;
    public final C15873063g LIZIZ;
    public final C15863062w LIZJ;
    public ILiveStream.ILiveStreamErrorListener LIZLLL;
    public final CopyOnWriteArrayList<ILiveStream.ILiveStreamErrorListener> LJ;
    public ILiveStream.ILiveStreamInfoListener LJFF;
    public ILiveStream.ILiveStreamCaptureListener LJI;
    public final CopyOnWriteArrayList<ILiveStream.ILiveStreamInfoListener> LJII;
    public final Map<String, String> LJIIIIZZ;
    public LiveCore LJIIIZ;
    public volatile InterfaceC630700Ohl LJIIJ;
    public Client LJIIJJI;
    public InterfaceC631080OiN LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public C631450Oiy LJIJ;
    public long LJIJI;
    public LiveCore.Builder LJIJJ;
    public final TransmitHandler LJIJJLI;
    public int LJIL;
    public int LJJ;
    public C0H29 LJJI;
    public String LJJIFFI;
    public InterfaceC630920Oi7 LJJII;
    public final CompositeDisposable LJJIII;
    public Bitmap LJJIIJ;
    public final C629360Ofb LJJIIJZLJL;
    public C628660OeT LJJIIZ;
    public C630940Oi9 LJJIIZI;
    public SafeHandlerThread LJJIJ;
    public View LJJIJIIJI;
    public C630130Ogq LJJIJIIJIL;
    public C630400OhH LJJIJIL;
    public boolean LJJIJL;
    public Disposable LJJIJLIJ;
    public final Set<String> LJJIL;
    public final Set<String> LJJIZ;
    public final C630670Ohi LJJJ;
    public final RunnableC630640Ohf LJJJI;
    public final C630660Ohh LJJJIL;
    public final LiveStream4$infoListener$1 LJJJJ;
    public final C636960Orr LJJJJI;
    public final LiveCore.Builder.ILogMonitor LJJJJIZL;
    public final AVMonitorLogConfig LJJJJJ;

    @Override // X.InterfaceC637920OtP
    public final boolean B() {
        return this.LJJIJL;
    }

    @Override // X.InterfaceC637920OtP
    public final boolean audioMute() {
        return this.LJIILLIIL;
    }

    @Override // X.InterfaceC637920OtP
    public final int d0() {
        return this.LJJ;
    }

    @Override // X.InterfaceC637930OtQ
    public final C630130Ogq getEffect() {
        return this.LJJIJIIJIL;
    }

    @Override // X.InterfaceC637920OtP
    public final LiveCore getLiveCore() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC637920OtP
    public final C15873063g getStatus() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC637920OtP
    public final View getSurfaceView() {
        return this.LJJIJIIJI;
    }

    @Override // X.InterfaceC637920OtP
    public final String l0() {
        return this.LJJIFFI;
    }

    @Override // X.InterfaceC637920OtP
    public final C15863062w p0() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC637920OtP
    public final int y() {
        return this.LJIL;
    }

    @Override // X.InterfaceC637930OtQ
    public final boolean LJIJJ() {
        return this.LIZ.LJJLIIIIJ;
    }

    @Override // X.InterfaceC637920OtP
    public final boolean f0() {
        return LJJIIJ();
    }

    @Override // X.InterfaceC637920OtP
    public final void q0() {
        this.LIZ.LJIILLIIL = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    @Override // X.InterfaceC637920OtP
    public final void unregisterScreenAudioPlayBack() {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.unregisterScreenAudioPlayBack();
        }
    }

    @Override // X.InterfaceC637920OtP
    public final LiveCore.Builder L() {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            return liveCore.getBuilder();
        }
        return null;
    }

    @Override // X.InterfaceC639450Ovs
    public final void LIZIZ() {
        C628610OeO c628610OeO;
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null && (c628610OeO = c629360Ofb.LJ) != null) {
            c628610OeO.LJIILL(VideoCaptureType.LIVE_VIDEO_CAPTURE);
        }
    }

    @Override // X.InterfaceC639450Ovs
    public final void LIZJ() {
        C628610OeO c628610OeO;
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null && (c628610OeO = c629360Ofb.LJ) != null) {
            c628610OeO.LJIILL(VideoCaptureType.BYTE_CAST_SINK_CAPTURE);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final ILayerControl LJLJJLL() {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            return liveCore.getLayerControl();
        }
        return null;
    }

    @Override // X.InterfaceC637920OtP
    public final void O() {
        InterfaceC630700Ohl interfaceC630700Ohl = this.LJIIJ;
        if (interfaceC630700Ohl != null) {
            interfaceC630700Ohl.dispose();
        }
        this.LJIIJ = null;
    }

    @Override // X.InterfaceC637920OtP
    public final boolean Q() {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            return liveCore.audioMute();
        }
        return false;
    }

    @Override // X.InterfaceC637920OtP
    public final IInputVideoStream createInputVideoStream() {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            return liveCore.createInputVideoStream();
        }
        return null;
    }

    @Override // X.InterfaceC637920OtP
    public final boolean d() {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore == null) {
            return false;
        }
        return liveCore.isEnableMixer(false);
    }

    @Override // X.InterfaceC637920OtP
    public final IAudioFilterManager getAudioFilterMgr() {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            return liveCore.getAudioFilterMgr();
        }
        return null;
    }

    @Override // X.InterfaceC637920OtP
    public final IRecorderManager getRecorderMgr() {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            return liveCore.getRecorderMgr();
        }
        return null;
    }

    @Override // X.InterfaceC637920OtP
    public final void i0() {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.enableScreenAudioCaptureEchoCancellation(false);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final boolean k() {
        if (!this.LJIILLIIL && this.LJJIJL) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC637920OtP
    public final void pauseEffect() {
        IFilterManager videoFilterMgr;
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            videoFilterMgr.pauseEffect();
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void resumeEffect() {
        IFilterManager videoFilterMgr;
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            videoFilterMgr.resumeEffect();
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void s() {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.setScreenMicAudioVolume(1.0f);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void w() {
        C628610OeO c628610OeO;
        C628520OeF c628520OeF;
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null && (c628610OeO = c629360Ofb.LJ) != null && (c628520OeF = c628610OeO.LJ) != null) {
            c628520OeF.LJIIJ();
        }
    }

    @Override // X.InterfaceC639450Ovs
    public final InterfaceC637670Ot0 LJFF() {
        C628660OeT c628660OeT;
        if (this.LJJIIZ == null) {
            C629360Ofb c629360Ofb = this.LJJIIJZLJL;
            if (c629360Ofb != null) {
                c628660OeT = new C628660OeT(c629360Ofb.LJ, c629360Ofb.LIZJ);
            } else {
                c628660OeT = null;
            }
            this.LJJIIZ = c628660OeT;
        }
        return this.LJJIIZ;
    }

    @Override // X.InterfaceC637870OtK
    public final void LJIIIZ() {
        if (this.LIZ.LJJLIIIIJ) {
            C630130Ogq c630130Ogq = this.LJJIJIIJIL;
            if (c630130Ogq != null) {
                c630130Ogq.LJIIIIZZ = 1;
                c630130Ogq.LIZLLL(0);
                return;
            }
            return;
        }
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ == null) {
            return;
        }
        iFilterManagerLJIIZILJ.setContourDataSendInterval(1);
    }

    public final IFilterManager LJIIZILJ() {
        if (PerformanceTestSettings.TEST_DISABLE_EFFECT.getValue().booleanValue()) {
            return FilterManager.createDummy();
        }
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            return liveCore.getVideoFilterMgr();
        }
        return null;
    }

    @Override // X.InterfaceC637930OtQ
    public final C630400OhH LJIJ() {
        IRenderFilter renderFilter;
        if (this.LJJIJIL == null) {
            LiveCore liveCore = this.LJIIIZ;
            if (liveCore != null) {
                renderFilter = liveCore.getRenderFilter();
            } else {
                renderFilter = null;
            }
            C630400OhH c630400OhH = new C630400OhH(this.LJIJJ, LJJIFFI());
            this.LJJIJIL = c630400OhH;
            c630400OhH.LJFF = renderFilter;
        }
        return this.LJJIJIL;
    }

    @Override // X.InterfaceC637930OtQ
    public final InterfaceC638400OuB LJIJI() {
        if (this.LIZ.LJJLIIIIJ) {
            final C630130Ogq c630130Ogq = this.LJJIJIIJIL;
            return new InterfaceC638400OuB(c630130Ogq) { // from class: X.1IXY
                public final C1IXZ LIZ;
                public boolean LIZIZ;
                public C1IXX LIZJ;

                @Override // X.InterfaceC638400OuB
                public final void LJJLIIIIJ() {
                    LJ();
                }

                @Override // X.InterfaceC638400OuB
                public final void LJJL() {
                    C1IXX c1ixx = this.LIZJ;
                    if (c1ixx != null) {
                        c1ixx.start();
                    }
                }

                @Override // X.InterfaceC638400OuB
                public final void LJJLIIIJ() {
                    C1IXX c1ixx = this.LIZJ;
                    if (c1ixx != null) {
                        c1ixx.stop();
                    }
                }

                @Override // X.InterfaceC638400OuB
                public final void release() {
                    this.LIZIZ = true;
                    LJ();
                }

                @Override // X.InterfaceC638400OuB
                public final void LIZLLL() {
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LIZ.setEffect("");
                }

                public final void LJ() {
                    C1IXX c1ixx = this.LIZJ;
                    if (c1ixx != null) {
                        c1ixx.release();
                        this.LIZ.LIZJ(this.LIZJ);
                        this.LIZJ.LIZ();
                        this.LIZJ = null;
                    }
                }

                @Override // X.InterfaceC638400OuB
                public final int resetFrameCostStatistics() {
                    if (this.LIZIZ) {
                        return 0;
                    }
                    this.LIZ.resetFrameCostStatistics();
                    return this.LIZ.LIZIZ();
                }

                {
                    this.LIZ = c630130Ogq;
                }

                @Override // X.InterfaceC638400OuB
                public final void LIZ(int i) {
                    this.LIZ.LIZ(i);
                }

                @Override // X.InterfaceC638400OuB
                public final int LIZJ(String[] strArr) {
                    if (this.LIZIZ) {
                        return 0;
                    }
                    this.LIZ.composerRemoveNodes(strArr, strArr.length);
                    return 0;
                }

                @Override // X.InterfaceC638400OuB
                public final void enableMockFace(boolean z) {
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LIZ.enableMockFace(z);
                }

                @Override // X.InterfaceC638400OuB
                public final void setSticker(String str) {
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LIZ.setEffect(str);
                }

                @Override // X.InterfaceC638400OuB
                public final void LJJLI(SurfaceView surfaceView) {
                    LJ();
                    C630050Ogi c630050OgiCreateEffectTrack = this.LIZ.createEffectTrack();
                    this.LIZJ = c630050OgiCreateEffectTrack;
                    if (c630050OgiCreateEffectTrack != null) {
                        c630050OgiCreateEffectTrack.LIZJ(surfaceView);
                    }
                }

                @Override // X.InterfaceC638400OuB
                public final int composerSetMode(int i, int i2) {
                    if (this.LIZIZ) {
                        return 0;
                    }
                    this.LIZ.composerSetMode(1, 0);
                    return 0;
                }

                @Override // X.InterfaceC638400OuB
                public final int composerSetNodes(String[] strArr, int i) {
                    if (this.LIZIZ) {
                        return 0;
                    }
                    this.LIZ.composerSetNodes(strArr, i);
                    return 0;
                }

                @Override // X.InterfaceC638400OuB
                public final void processDoubleClickEvent(float f, float f2) {
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LIZ.processDoubleClickEvent(f, f2);
                }

                @Override // X.InterfaceC638400OuB
                public final void processLongPressEvent(float f, float f2) {
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LIZ.processLongPressEvent(f, f2);
                }

                @Override // X.InterfaceC638400OuB
                public final void processScaleEvent(float f, float f2) {
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LIZ.processScaleEvent(f, f2);
                }

                @Override // X.InterfaceC638400OuB
                public final void processTouchEvent(float f, float f2) {
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LIZ.processTouchEvent(f, f2);
                }

                @Override // X.InterfaceC638400OuB
                public final void setCustomEffect(String str, String str2) {
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LIZ.setCustomEffect(str, str2);
                }

                @Override // X.InterfaceC638400OuB
                public final int LIZIZ(String[] strArr, String[] strArr2) {
                    if (this.LIZIZ) {
                        return 0;
                    }
                    LiveCompanyUtil.INSTANCE.getClass();
                    if (C1435870nMM.LIZ.getValue().booleanValue()) {
                        ALogger.i("ttlive_live_company", "startBeauty");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MTS:setScene:108/");
                        sb.append(C1435880nMN.LIZ.getValue());
                        LiveCompanyUtil.LIZ(StringBuilderCache.release(sb));
                    }
                    this.LIZ.composerAppendNodesWithTags(strArr, strArr.length, strArr2);
                    return 0;
                }

                @Override // X.InterfaceC638400OuB
                public final void processTouchDownEvent(float f, float f2, int i) {
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LIZ.processTouchDownEvent(f, f2, i);
                }

                @Override // X.InterfaceC638400OuB
                public final void processTouchUpEvent(float f, float f2, int i) {
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LIZ.processTouchUpEvent(f, f2, i);
                }

                @Override // X.InterfaceC638400OuB
                public final int setStickerPaths(String[] strArr, int[] iArr, String str) {
                    C1IXX c1ixx;
                    if (strArr != null && (c1ixx = this.LIZJ) != null) {
                        c1ixx.setStickerPaths(strArr, iArr, str);
                    }
                    return 0;
                }

                @Override // X.InterfaceC638400OuB
                public final void sendEffectMsg(int i, int i2, int i3, String str) {
                    this.LIZ.sendEffectMsg(i, i2, i3, str);
                }

                @Override // X.InterfaceC638400OuB
                public final void processPanEvent(float f, float f2, float f3, float f4, float f5) {
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LIZ.processPanEvent(f, f2, f3, f4, f5);
                }

                @Override // X.InterfaceC638400OuB
                public final void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2) {
                    if (this.LIZIZ) {
                        return;
                    }
                    this.LIZ.processTouchEventWithTouchType(j, f, f2, f3, f4, i, i2);
                }
            };
        }
        final IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        return new InterfaceC638400OuB(iFilterManagerLJIIZILJ) { // from class: X.0Oj8
            public final IFilterManager LIZ;
            public boolean LIZIZ;
            public IEffectTrack LIZJ;

            @Override // X.InterfaceC638400OuB
            public final void LJJLIIIIJ() {
                LJ();
            }

            @Override // X.InterfaceC638400OuB
            public final void LJJL() {
                IEffectTrack iEffectTrack = this.LIZJ;
                if (iEffectTrack != null) {
                    iEffectTrack.start();
                }
            }

            @Override // X.InterfaceC638400OuB
            public final void LJJLIIIJ() {
                IEffectTrack iEffectTrack = this.LIZJ;
                if (iEffectTrack != null) {
                    iEffectTrack.stop();
                }
            }

            @Override // X.InterfaceC638400OuB
            public final void release() {
                this.LIZIZ = true;
                LJ();
            }

            @Override // X.InterfaceC638400OuB
            public final void LIZLLL() {
                if (this.LIZIZ) {
                    return;
                }
                this.LIZ.setEffect("", false);
            }

            public final void LJ() {
                IEffectTrack iEffectTrack = this.LIZJ;
                if (iEffectTrack != null) {
                    iEffectTrack.release();
                    this.LIZ.removeEffectTrack(this.LIZJ);
                    this.LIZJ.setEventListener(null);
                    this.LIZJ = null;
                }
            }

            @Override // X.InterfaceC638400OuB
            public final int resetFrameCostStatistics() {
                if (this.LIZIZ) {
                    return 0;
                }
                this.LIZ.resetFrameCostStatistics();
                return this.LIZ.resetEventTrackingData(0);
            }

            {
                this.LIZ = iFilterManagerLJIIZILJ;
            }

            @Override // X.InterfaceC638400OuB
            public final void LIZ(int i) {
                this.LIZ.setRenderCacheInt("enable_gputurbo", i);
            }

            @Override // X.InterfaceC638400OuB
            public final int LIZJ(String[] strArr) {
                if (this.LIZIZ) {
                    return 0;
                }
                return this.LIZ.composerRemoveNodes(strArr, strArr.length);
            }

            @Override // X.InterfaceC638400OuB
            public final void LJJLI(SurfaceView surfaceView) {
                LJ();
                IEffectTrack iEffectTrackCreateEffectTrack = this.LIZ.createEffectTrack();
                this.LIZJ = iEffectTrackCreateEffectTrack;
                iEffectTrackCreateEffectTrack.setSurfaceView(surfaceView);
            }

            @Override // X.InterfaceC638400OuB
            public final void enableMockFace(boolean z) {
                if (this.LIZIZ) {
                    return;
                }
                this.LIZ.enableMockFace(z);
            }

            @Override // X.InterfaceC638400OuB
            public final void setSticker(String str) {
                if (this.LIZIZ) {
                    return;
                }
                this.LIZ.setEffect(str, false);
            }

            @Override // X.InterfaceC638400OuB
            public final int LIZIZ(String[] strArr, String[] strArr2) {
                if (this.LIZIZ) {
                    return 0;
                }
                return this.LIZ.composerAppendNodesWithTags(strArr, strArr.length, strArr2);
            }

            @Override // X.InterfaceC638400OuB
            public final int composerSetMode(int i, int i2) {
                if (this.LIZIZ) {
                    return 0;
                }
                return this.LIZ.composerSetMode(1, 0);
            }

            @Override // X.InterfaceC638400OuB
            public final int composerSetNodes(String[] strArr, int i) {
                if (this.LIZIZ) {
                    return 0;
                }
                return this.LIZ.composerSetNodes(strArr, i);
            }

            @Override // X.InterfaceC638400OuB
            public final void processDoubleClickEvent(float f, float f2) {
                if (this.LIZIZ) {
                    return;
                }
                this.LIZ.processDoubleClickEvent(f, f2);
            }

            @Override // X.InterfaceC638400OuB
            public final void processLongPressEvent(float f, float f2) {
                if (this.LIZIZ) {
                    return;
                }
                this.LIZ.processLongPressEvent(f, f2);
            }

            @Override // X.InterfaceC638400OuB
            public final void processScaleEvent(float f, float f2) {
                if (this.LIZIZ) {
                    return;
                }
                this.LIZ.processScaleEvent(f, f2);
            }

            @Override // X.InterfaceC638400OuB
            public final void processTouchEvent(float f, float f2) {
                if (this.LIZIZ) {
                    return;
                }
                this.LIZ.processTouchEvent(f, f2);
            }

            @Override // X.InterfaceC638400OuB
            public final void setCustomEffect(String str, String str2) {
                if (this.LIZIZ) {
                    return;
                }
                this.LIZ.setCustomEffect(str, str2);
            }

            @Override // X.InterfaceC638400OuB
            public final void processTouchDownEvent(float f, float f2, int i) {
                if (this.LIZIZ) {
                    return;
                }
                this.LIZ.processTouchDownEvent(f, f2, i);
            }

            @Override // X.InterfaceC638400OuB
            public final void processTouchUpEvent(float f, float f2, int i) {
                if (this.LIZIZ) {
                    return;
                }
                this.LIZ.processTouchUpEvent(f, f2, i);
            }

            @Override // X.InterfaceC638400OuB
            public final int setStickerPaths(String[] strArr, int[] iArr, String str) {
                IEffectTrack iEffectTrack;
                if (strArr == null || (iEffectTrack = this.LIZJ) == null) {
                    return 0;
                }
                return iEffectTrack.setStickerPaths(strArr, iArr, str);
            }

            @Override // X.InterfaceC638400OuB
            public final void sendEffectMsg(int i, int i2, int i3, String str) {
                this.LIZ.sendEffectMsg(i, i2, i3, str);
            }

            @Override // X.InterfaceC638400OuB
            public final void processPanEvent(float f, float f2, float f3, float f4, float f5) {
                if (this.LIZIZ) {
                    return;
                }
                this.LIZ.processPanEvent(f, f2, f3, f4, f5);
            }

            @Override // X.InterfaceC638400OuB
            public final void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2) {
                if (this.LIZIZ) {
                    return;
                }
                this.LIZ.processTouchEventWithTouchType(j, f, f2, f3, f4, i, i2);
            }
        };
    }

    @Override // X.InterfaceC637930OtQ
    public final void LJJ() {
        IFilterManager iFilterManager;
        if (this.LIZ.LJJLIIIIJ) {
            C630130Ogq c630130Ogq = this.LJJIJIIJIL;
            if (c630130Ogq != null && (iFilterManager = c630130Ogq.LJIIZILJ) != null) {
                iFilterManager.setupAudioGraphStickerContext(false, false, false, false);
                return;
            }
            return;
        }
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ == null) {
            return;
        }
        iFilterManagerLJIIZILJ.setupAudioGraphStickerContext(false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Handler LJJIFFI() {
        /*
            r1 = this;
            com.ss.avframework.utils.SafeHandlerThread r0 = r1.LJJIJ
            if (r0 != 0) goto L11
            java.lang.String r0 = "LiveStreamWorkThread"
            com.ss.avframework.utils.SafeHandlerThread r0 = com.ss.avframework.utils.SafeHandlerThreadPoolExecutor.lockThread(r0)
            if (r0 == 0) goto L17
            com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.start(r0)
            r1.LJJIJ = r0
        L11:
            android.os.Handler r0 = r0.getHandler()
            if (r0 != 0) goto L19
        L17:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r1.LJIJJLI
        L19:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.LJJIFFI():android.os.Handler");
    }

    public final boolean LJJIIJ() {
        Pair<Integer, Integer> pair = this.LIZ.LJJJJZI;
        if (pair == null || pair.getFirst().intValue() <= 0) {
            return false;
        }
        return true;
    }

    public final void LJJIJL() {
        this.LJJIL.clear();
        LJIIL(Integer.valueOf(this.LIZ.LJIL));
        LJIILL();
    }

    @Override // X.InterfaceC637930OtQ
    public final void destroyAudioGraphStickerContext() {
        IFilterManager iFilterManager;
        if (this.LIZ.LJJLIIIIJ) {
            C630130Ogq c630130Ogq = this.LJJIJIIJIL;
            if (c630130Ogq != null && (iFilterManager = c630130Ogq.LJIIZILJ) != null) {
                iFilterManager.destroyAudioGraphStickerContext();
                return;
            }
            return;
        }
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ == null) {
            return;
        }
        iFilterManagerLJIIZILJ.destroyAudioGraphStickerContext();
    }

    @Override // X.InterfaceC637920OtP
    public final void e0() throws JSONException {
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null) {
            LiveCore liveCore = c629360Ofb.LIZJ;
            if (liveCore != null) {
                liveCore.resetSdkParams();
            }
            C628610OeO c628610OeO = c629360Ofb.LJ;
            if (c628610OeO != null) {
                c628610OeO.LJIIJJI();
            }
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void f() {
        IVideoCapturerControl videoCapturerControl;
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null) {
            C628610OeO c628610OeO = c629360Ofb.LJ;
            if (c628610OeO != null) {
                C628520OeF c628520OeF = c628610OeO.LJ;
                if (c628520OeF != null) {
                    c628520OeF.stopCameraRhythmAlgorithm();
                    return;
                }
                return;
            }
            LiveCore liveCore = c629360Ofb.LIZJ;
            if (liveCore == null || (videoCapturerControl = liveCore.getVideoCapturerControl()) == null) {
                return;
            }
            videoCapturerControl.stopCameraRhythmAlgorithm();
        }
    }

    @Override // X.InterfaceC637920OtP
    public final float t() {
        AudioDeviceModule adm;
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null && (adm = liveCore.getADM()) != null) {
            return adm.getMicVolume();
        }
        return 0.0f;
    }

    public static void LJJIIZI() {
        InterfaceC630880Oi3 interfaceC630880Oi3AnchorAiService;
        InterfaceC630880Oi3 interfaceC630880Oi3AnchorAiService2;
        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
        if (iAiService != null && (interfaceC630880Oi3AnchorAiService2 = iAiService.anchorAiService()) != null) {
            interfaceC630880Oi3AnchorAiService2.LIZ();
        }
        IAiService iAiService2 = (IAiService) ServiceManager.getService(IAiService.class);
        if (iAiService2 != null && (interfaceC630880Oi3AnchorAiService = iAiService2.anchorAiService()) != null) {
            interfaceC630880Oi3AnchorAiService.LIZJ();
        }
    }

    public static void LJJIJ() {
        InterfaceC630880Oi3 interfaceC630880Oi3AnchorAiService;
        InterfaceC630880Oi3 interfaceC630880Oi3AnchorAiService2;
        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
        if (iAiService != null && (interfaceC630880Oi3AnchorAiService2 = iAiService.anchorAiService()) != null) {
            interfaceC630880Oi3AnchorAiService2.LJ();
        }
        IAiService iAiService2 = (IAiService) ServiceManager.getService(IAiService.class);
        if (iAiService2 != null && (interfaceC630880Oi3AnchorAiService = iAiService2.anchorAiService()) != null) {
            interfaceC630880Oi3AnchorAiService.LIZIZ();
        }
    }

    public final void LJIILL() {
        this.LJJIZ.clear();
        if (this.LJIILLIIL) {
            this.LJJIZ.add("2");
            return;
        }
        this.LJJIZ.add(ProfileManager.VERSION);
        int i = this.LIZ.LIZJ;
        if (i != 2 && i != 3) {
            return;
        }
        this.LJJIZ.add("3");
    }

    @Override // X.InterfaceC637930OtQ
    public final void LJIJJLI() {
        IFilterManager iFilterManager;
        if (this.LIZ.LJJLIIIIJ) {
            C630130Ogq c630130Ogq = this.LJJIJIIJIL;
            if (c630130Ogq != null && (iFilterManager = c630130Ogq.LJIIZILJ) != null) {
                iFilterManager.setupAudioGraphStickerContext(false, false, false, false, 1.0f, 1.0f);
                return;
            }
            return;
        }
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ == null) {
            return;
        }
        iFilterManagerLJIIZILJ.setupAudioGraphStickerContext(false, false, false);
    }

    @Override // X.InterfaceC637920OtP
    public final void LJLJL() {
        InterfaceC912590ZkM featureManager;
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null) {
            String cacheSdkParams = this.LJJIFFI;
            Intrinsics.checkNotNullParameter(cacheSdkParams, "cacheSdkParams");
            LiveCore liveCore = c629360Ofb.LIZJ;
            if (liveCore != null) {
                liveCore.updateSdkParams(cacheSdkParams);
            }
            C628610OeO c628610OeO = c629360Ofb.LJ;
            if (c628610OeO != null) {
                c628610OeO.LJIIZILJ(cacheSdkParams);
            }
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIILL("is_strategy_support_scene", Boolean.TRUE, FeatureType.DYNAMIC);
        }
        LJJIJIIJIL(this.LJIIIZ);
        InterfaceC630920Oi7 interfaceC630920Oi7 = this.LJJII;
        if (interfaceC630920Oi7 != null) {
            interfaceC630920Oi7.onReset();
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void r() {
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null) {
            boolean z = !c629360Ofb.LJI;
            c629360Ofb.LJI = z;
            C628610OeO c628610OeO = c629360Ofb.LJ;
            if (c628610OeO != null) {
                c628610OeO.LJII(z);
            } else {
                LiveCore liveCore = c629360Ofb.LIZJ;
                if (liveCore != null) {
                    liveCore.enableMirror(z, true);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableMirror, new state: ");
            sb.append(c629360Ofb.LJI);
            ALogger.d("LiveStream", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC637870OtK
    public final void LJ() {
        if (this.LIZ.LJJLIIIIJ) {
            C630130Ogq c630130Ogq = this.LJJIJIIJIL;
            if (c630130Ogq != null) {
                if (!c630130Ogq.LJFF()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setSendContourInfoType fail. mEffect = ");
                    sb.append(c630130Ogq.LIZJ);
                    AVLog.iow("LiveEffectManager", StringBuilderCache.release(sb));
                }
                EffectWrapper effectWrapper = c630130Ogq.LIZJ;
                if (effectWrapper != null) {
                    effectWrapper.setSendContourInfoType(2);
                }
                c630130Ogq.LJIIIZ = 2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setSendContourInfoType success. type = ");
                sb2.append(2);
                AVLog.ioi("LiveEffectManager", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("setSendContourInfoType fail. type = ");
                sb3.append(2);
                AVLog.iow("LiveEffectManager", StringBuilderCache.release(sb3));
                return;
            }
            return;
        }
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ == null) {
            return;
        }
        iFilterManagerLJIIZILJ.setSendContourInfoType(2);
    }

    public final Handler LJJI() {
        C630940Oi9 c630940Oi9 = this.LJJIIZI;
        GLThread gLThread = null;
        if (c630940Oi9 == null) {
            c630940Oi9 = new C630940Oi9();
            this.LJJIIZI = c630940Oi9;
            GLThread gLThreadLockGLThread = SafeHandlerThreadPoolExecutor.lockGLThread("LiveGlThreadImp");
            Intrinsics.checkNotNullExpressionValue(gLThreadLockGLThread, "lockGLThread(...)");
            c630940Oi9.LIZ = gLThreadLockGLThread;
            ThreadMethodProxy.start(gLThreadLockGLThread);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start ");
            GLThread gLThread2 = c630940Oi9.LIZ;
            if (gLThread2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mGlThread");
                gLThread2 = null;
            }
            sb.append(gLThread2.getThreadId());
            sb.append(" , useNaitveThread ");
            sb.append(SafeHandlerThreadPoolExecutor.usingNativeThread());
            C1614180rzx.LIZ(4, "GlThreadImp", StringBuilderCache.release(sb));
        }
        if (this.LIZ.LJJJLL) {
            GLThread gLThread3 = c630940Oi9.LIZ;
            if (gLThread3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mGlThread");
                gLThread3 = null;
            }
            ThreadMethodProxy.setPriority(gLThread3, 10);
            ALogger.i("LiveStream", "set glThread high priority");
        }
        GLThread gLThread4 = c630940Oi9.LIZ;
        if (gLThread4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGlThread");
        } else {
            gLThread = gLThread4;
        }
        Handler handler = gLThread.getHandler();
        Intrinsics.checkNotNullExpressionValue(handler, "getHandler(...)");
        return handler;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJI() {
        /*
            r10 = this;
            X.0Ohc r0 = r10.LIZ
            X.0Oi4 r1 = r0.LJJJJ
            if (r1 == 0) goto Lb
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r10.LJIIIZ
            r1.LIZ(r0)
        Lb:
            com.ss.avframework.livestreamv2.core.LiveCore r6 = r10.LJIIIZ
            if (r6 == 0) goto L48
            r2 = 9200023(0x8c6197, float:1.2891978E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L4c
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L4c
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = 1202750520(0x47b08438, float:90376.44)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200023(0x8c6197, float:1.2891978E-38)
            java.lang.String r4 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r5 = "startAudioCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L4c
        L48:
            r0 = 1
            r10.LJJIJL = r0
            return
        L4c:
            r6.startAudioCapture()
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.LJJIJIIJI():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V() {
        /*
            r11 = this;
            X.0Ofb r2 = r11.LJJIIJZLJL
            if (r2 == 0) goto L63
            com.ss.avframework.livestreamv2.core.LiveCore r7 = r2.LIZJ
            if (r7 == 0) goto L41
            r3 = 9200022(0x8c6196, float:1.2891977E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L64
            r1 = 0
            java.lang.Object[] r8 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L64
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r10.<init>(r1, r0)
            r0 = 102024890(0x614c6ba, float:2.7981707E-35)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 9200022(0x8c6196, float:1.2891977E-38)
            java.lang.String r5 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r6 = "release"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L64
        L41:
            X.0OeO r2 = r2.LJ
            if (r2 == 0) goto L63
            java.lang.String r1 = "LiveVideoHandlerImp"
            java.lang.String r0 = "release"
            com.bytedance.android.live.core.log.ALogger.d(r1, r0)
            java.util.concurrent.atomic.AtomicInteger r1 = r2.LJFF
            r0 = 7
            r1.set(r0)
            X.0OeF r0 = r2.LJ
            if (r0 == 0) goto L59
            r0.LJJIIJZLJL()
        L59:
            X.0OeF r0 = r2.LJ
            if (r0 == 0) goto L60
            r0.LJIJJLI()
        L60:
            r0 = 0
            r2.LJ = r0
        L63:
            return
        L64:
            r7.release()
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.V():void");
    }

    @Override // X.InterfaceC637920OtP
    public final void c() {
        ILayerControl layerControl;
        ILayerControl.ILayer localOriginLayer;
        if (!LJJIIJ()) {
            return;
        }
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null && (layerControl = liveCore.getLayerControl()) != null && (localOriginLayer = layerControl.getLocalOriginLayer()) != null) {
            VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
            videoMixerDescription.setVisibility(true);
            videoMixerDescription.left = 0.0f;
            videoMixerDescription.top = 0.0f;
            videoMixerDescription.right = 1.0f;
            videoMixerDescription.bottom = 1.0f;
            videoMixerDescription.setMode(2);
            localOriginLayer.updateDescription(videoMixerDescription);
        }
        LiveCore liveCore2 = this.LJIIIZ;
        if (liveCore2 != null) {
            RectF rectF = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
            int i = C638160Otn.LIZ;
            liveCore2.setDisplayArea(rectF, new RectF(0.0f, C638160Otn.LIZ / ScreenUtils.getScreenHeight(), -1.0f, -1.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startVideoCapture() {
        /*
            r9 = this;
            X.0Oj4 r0 = X.C631510Oj4.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L11
            r9.LJJIJL()
        L11:
            X.0Ofb r1 = r9.LJJIIJZLJL
            if (r1 == 0) goto L5b
            r2 = 0
            r1.LJI = r2
            X.0OeO r0 = r1.LJ
            if (r0 == 0) goto L1f
            r0.LJIILIIL()
        L1f:
            com.ss.avframework.livestreamv2.core.LiveCore r5 = r1.LIZJ
            if (r5 == 0) goto L5b
            r1 = 9200018(0x8c6192, float:1.2891971E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r5)
            if (r0 != 0) goto L73
            java.lang.Object[] r6 = new java.lang.Object[r2]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r5, r6)
            if (r0 != 0) goto L73
            com.bytedance.helios.statichook.api.HeliosApiHook r1 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r1.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r8 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r8.<init>(r2, r0)
            r0 = -1457164314(0xffffffffa9256fe6, float:-3.6734416E-14)
            r8.setHashTokenValue(r0)
            r8.psm = r2
            r2 = 9200018(0x8c6192, float:1.2891971E-38)
            java.lang.String r3 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r4 = "startVideoCapture"
            java.lang.String r7 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r1.preInvoke(r2, r3, r4, r5, r6, r7, r8)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L73
        L5b:
            X.062w r1 = r9.LIZJ
            r0 = 1
            r1.LIZ = r0
            X.0Ohc r0 = r9.LIZ
            boolean r0 = r0.LJJLIIIIJ
            if (r0 == 0) goto L72
            android.os.Handler r1 = r9.LJJIFFI()
            X.0Ogb r0 = new X.0Ogb
            r0.<init>()
            r1.post(r0)
        L72:
            return
        L73:
            r5.startVideoCapture()
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.startVideoCapture():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void stopVideoCapture() {
        /*
            r10 = this;
            X.0Oj4 r0 = X.C631510Oj4.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L26
            java.util.Set<java.lang.String> r0 = r10.LJJIL
            r0.clear()
            java.util.Set<java.lang.String> r1 = r10.LJJIL
            java.lang.String r0 = "6"
            r1.add(r0)
            java.util.Set<java.lang.String> r0 = r10.LJJIZ
            r0.clear()
            java.util.Set<java.lang.String> r1 = r10.LJJIZ
            java.lang.String r0 = "0"
            r1.add(r0)
        L26:
            X.0Ofb r1 = r10.LJJIIJZLJL
            if (r1 == 0) goto L6e
            X.0OeO r0 = r1.LJ
            if (r0 == 0) goto L31
            r0.LJIILJJIL()
        L31:
            com.ss.avframework.livestreamv2.core.LiveCore r6 = r1.LIZJ
            if (r6 == 0) goto L6e
            r2 = 9200019(0x8c6193, float:1.2891972E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L74
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L74
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = -689421434(0xffffffffd6e84386, float:-1.27688354E14)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200019(0x8c6193, float:1.2891972E-38)
            java.lang.String r4 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r5 = "stopVideoCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L74
        L6e:
            X.062w r1 = r10.LIZJ
            r0 = 2
            r1.LIZ = r0
            return
        L74:
            r6.stopVideoCapture()
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.stopVideoCapture():void");
    }

    @Override // X.InterfaceC637920OtP
    public final Map<String, Double> LIZ() {
        double dDoubleValue;
        double dDoubleValue2;
        C631450Oiy c631450Oiy = this.LJIJ;
        if (c631450Oiy != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c631450Oiy.LIZ);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(C631450Oiy.LIZ((JSONObject) it.next()));
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    for (Map.Entry entry : ((Map) it2.next()).entrySet()) {
                        Double d = (Double) linkedHashMap.get(entry.getKey());
                        if (d != null) {
                            dDoubleValue2 = d.doubleValue();
                        } else {
                            dDoubleValue2 = 0.0d;
                        }
                        linkedHashMap.put(entry.getKey(), Double.valueOf(dDoubleValue2 + ((Number) entry.getValue()).doubleValue()));
                    }
                }
                int size = arrayList.size();
                if (size > 0) {
                    for (String str : linkedHashMap.keySet()) {
                        Double d2 = (Double) linkedHashMap.get(str);
                        if (d2 != null) {
                            dDoubleValue = d2.doubleValue();
                        } else {
                            dDoubleValue = 0.0d;
                        }
                        linkedHashMap.put(str, Double.valueOf(dDoubleValue / size));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pus1.mon.pus23", "gd", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("PushStreamPerformanceMonitor", "getData", e);
            }
            return linkedHashMap;
        }
        return null;
    }

    @Override // X.InterfaceC637920OtP
    public final void LJIILJJIL() throws JSONException {
        LiveCore liveCore;
        ILayerControl layerControl;
        ILayerControl.ILayer localOriginLayer;
        Rect rectLIZ;
        ILayerControl layerControl2;
        ILayerControl.ILayer localOriginLayer2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isVerticalLandScapeMode", LJJIIJ());
        C21058017Lz.LIZ.LJFF(LiveTracingMonitor.EventModule.PK, "updateSingleViewOneAnchor", jSONObject);
        if (LJJIIJ()) {
            if (LJJIIJ() && (rectLIZ = C638160Otn.LIZ()) != null) {
                int screenHeight = ScreenUtils.getScreenHeight();
                LiveCore liveCore2 = this.LJIIIZ;
                if (liveCore2 != null) {
                    liveCore2.setDisplayArea(new RectF(0.0f, 0.0f, 1.0f, 1.0f), new RectF(0.0f, 0.0f, 1.0f, 1.0f));
                }
                LiveCore liveCore3 = this.LJIIIZ;
                if (liveCore3 != null && (layerControl2 = liveCore3.getLayerControl()) != null && (localOriginLayer2 = layerControl2.getLocalOriginLayer()) != null) {
                    VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
                    videoMixerDescription.setVisibility(true);
                    videoMixerDescription.left = 0.0f;
                    float f = screenHeight;
                    videoMixerDescription.top = rectLIZ.top / f;
                    videoMixerDescription.right = 1.0f;
                    videoMixerDescription.bottom = rectLIZ.bottom / f;
                    videoMixerDescription.setMode(2);
                    localOriginLayer2.updateDescription(videoMixerDescription);
                    return;
                }
                return;
            }
            return;
        }
        if (LJJIIJ() || (liveCore = this.LJIIIZ) == null || (layerControl = liveCore.getLayerControl()) == null || (localOriginLayer = layerControl.getLocalOriginLayer()) == null) {
            return;
        }
        VideoMixer.VideoMixerDescription videoMixerDescription2 = new VideoMixer.VideoMixerDescription();
        videoMixerDescription2.setVisibility(true);
        videoMixerDescription2.left = 0.0f;
        videoMixerDescription2.top = 0.0f;
        videoMixerDescription2.right = 1.0f;
        videoMixerDescription2.bottom = 1.0f;
        videoMixerDescription2.setMode(2);
        localOriginLayer.updateDescription(videoMixerDescription2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M() {
        /*
            r11 = this;
            r0 = 0
            r11.LJJIJLIJ(r0)
            X.0Ofb r2 = r11.LJJIIJZLJL
            if (r2 == 0) goto L92
            X.0OeO r0 = r2.LJ
            r1 = 2
            r4 = 0
            r5 = 1
            if (r0 == 0) goto L21
            X.0OeQ r0 = r2.LJFF
            if (r0 == 0) goto L99
            int r0 = r0.LIZJ()
            if (r0 != r5) goto L99
            r3 = 2
        L1a:
            X.0OeO r0 = r2.LJ
            if (r0 == 0) goto L21
            r0.LJIILLIIL(r3)
        L21:
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r2.LIZJ
            if (r0 == 0) goto L97
            com.ss.avframework.livestreamv2.core.LiveCore$Builder r0 = r0.getBuilder()
            if (r0 == 0) goto L97
            int r0 = r0.getVideoCaptureDevice()
            if (r0 != r5) goto L97
        L31:
            com.ss.avframework.livestreamv2.core.LiveCore r7 = r2.LIZJ
            if (r7 == 0) goto L73
            r3 = 9200021(0x8c6195, float:1.2891975E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L93
            java.lang.Object[] r8 = new java.lang.Object[r5]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r8[r4] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L93
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)V"
            r10.<init>(r4, r0)
            r0 = -919160904(0xffffffffc936b7b8, float:-748411.5)
            r10.setHashTokenValue(r0)
            r10.psm = r4
            r4 = 9200021(0x8c6195, float:1.2891975E-38)
            java.lang.String r5 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r6 = "switchVideoCapture"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L93
        L73:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "switchVideoCapture, CAMERA_MIRROR: "
            r3.append(r0)
            boolean r0 = r2.LJI
            r3.append(r0)
            java.lang.String r0 = ", CAPTURE: "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r0 = "LiveStream"
            com.bytedance.android.live.core.log.ALogger.w(r0, r1)
        L92:
            return
        L93:
            r7.switchVideoCapture(r1)
            goto L73
        L97:
            r1 = 1
            goto L31
        L99:
            r3 = 1
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.M():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j0() {
        /*
            r11 = this;
            java.lang.Exception r1 = new java.lang.Exception
            r1.<init>()
            java.lang.String r0 = "create_duration"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
            X.0Oj4 r0 = X.C631510Oj4.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 1
            if (r0 == 0) goto L1f
            r11.LJJIJIL(r2)
            LJJIIZI()
        L1f:
            com.ss.avframework.livestreamv2.core.LiveCore r7 = r11.LJIIIZ
            r1 = 0
            if (r7 == 0) goto L60
            r3 = 9200025(0x8c6199, float:1.2891981E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto Lc6
            java.lang.Object[] r8 = new java.lang.Object[r2]
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r8[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto Lc6
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Z)V"
            r10.<init>(r1, r0)
            r0 = 1259344594(0x4b1012d2, float:9442002.0)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 9200025(0x8c6199, float:1.2891981E-38)
            java.lang.String r5 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r6 = "setAudioMute"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lc6
        L60:
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r11.LJIIIZ
            if (r0 == 0) goto L6e
            com.ss.avframework.livestreamv2.core.LiveCore$Builder r2 = r0.getBuilder()
            if (r2 == 0) goto L6e
            r0 = 3
            r2.setBgMode(r0)
        L6e:
            X.0Ofb r2 = r11.LJJIIJZLJL
            if (r2 == 0) goto Lb5
            X.0OeO r0 = r2.LJ
            if (r0 == 0) goto L79
            r0.LJIIIIZZ()
        L79:
            com.ss.avframework.livestreamv2.core.LiveCore r6 = r2.LIZJ
            if (r6 == 0) goto Lb5
            r2 = 9200020(0x8c6194, float:1.2891974E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto Lc2
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto Lc2
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = -1222363022(0xffffffffb7243872, float:-9.788304E-6)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200020(0x8c6194, float:1.2891974E-38)
            java.lang.String r4 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r5 = "pause"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lc2
        Lb5:
            X.063g r1 = r11.LIZIZ
            r0 = 6
            r1.LIZ = r0
            java.lang.String r1 = "ttlive_pause_live"
            java.lang.String r0 = "manual"
            com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LJIIL(r1, r0)
            return
        Lc2:
            r6.pause()
            goto Lb5
        Lc6:
            r7.setAudioMute(r2)
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.j0():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b6  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void stop() throws org.json.JSONException {
        /*
            r11 = this;
            int r2 = r11.LJIILIIL
            r1 = 2
            r0 = 0
            if (r2 == r1) goto L8
            r11.LJIILIIL = r0
        L8:
            X.0Oj4 r1 = X.C631510Oj4.LIZ
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L2e
            java.util.Set<java.lang.String> r1 = r11.LJJIL
            r1.clear()
            java.util.Set<java.lang.String> r2 = r11.LJJIL
            java.lang.String r1 = "6"
            r2.add(r1)
            java.util.Set<java.lang.String> r1 = r11.LJJIZ
            r1.clear()
            java.util.Set<java.lang.String> r2 = r11.LJJIZ
            java.lang.String r1 = "0"
            r2.add(r1)
        L2e:
            com.ss.avframework.livestreamv2.core.LiveCore r7 = r11.LJIIIZ
            r2 = -190553477(0xfffffffff4a4627b, float:-1.04191175E32)
            java.lang.String r1 = "()V"
            if (r7 == 0) goto L6a
            r4 = 9200027(0x8c619b, float:1.2891984E-38)
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7)
            if (r3 != 0) goto Lb6
            java.lang.Object[] r8 = new java.lang.Object[r0]
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7, r8)
            if (r3 != 0) goto Lb6
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            r10.<init>(r0, r1)
            r10.setHashTokenValue(r2)
            r10.psm = r0
            r4 = 9200027(0x8c619b, float:1.2891984E-38)
            java.lang.String r5 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r6 = "stop"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r3 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r3 = r3.isIntercept()
            if (r3 == 0) goto Lb6
        L6a:
            java.lang.String r5 = "stop live stream"
            java.lang.String r4 = "stopAudioCapture"
            java.lang.String r3 = "reason=stop live stream"
            r11.LJJIIJZLJL(r4, r3, r5)
            com.ss.avframework.livestreamv2.core.LiveCore r7 = r11.LJIIIZ
            if (r7 == 0) goto Laa
            r4 = 9200024(0x8c6198, float:1.289198E-38)
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7)
            if (r3 != 0) goto Lb2
            java.lang.Object[] r8 = new java.lang.Object[r0]
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7, r8)
            if (r3 != 0) goto Lb2
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            r10.<init>(r0, r1)
            r10.setHashTokenValue(r2)
            r10.psm = r0
            r4 = 9200024(0x8c6198, float:1.289198E-38)
            java.lang.String r5 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r6 = "stopAudioCapture"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = r1.isIntercept()
            if (r1 == 0) goto Lb2
        Laa:
            r11.LJJIJL = r0
            X.063g r1 = r11.LIZIZ
            r0 = 4
            r1.LIZ = r0
            return
        Lb2:
            r7.stopAudioCapture()
            goto Laa
        Lb6:
            r7.stop()
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.stop():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0239  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void release() {
        /*
            Method dump skipped, instructions count: 653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.release():void");
    }

    @Override // X.InterfaceC637920OtP
    public final void H(InterfaceC631080OiN interfaceC631080OiN) {
        this.LJIIL = interfaceC631080OiN;
    }

    @Override // X.InterfaceC637920OtP
    public final void g0(C631020OiH c631020OiH) {
        this.LJJII = c631020OiH;
    }

    @Override // X.InterfaceC639450Ovs
    public final void setCaptureListener(ILiveStream.ILiveStreamCaptureListener iLiveStreamCaptureListener) {
        this.LJI = iLiveStreamCaptureListener;
    }

    @Override // X.InterfaceC637920OtP
    public final void setErrorListener(ILiveStream.ILiveStreamErrorListener iLiveStreamErrorListener) {
        this.LIZLLL = iLiveStreamErrorListener;
    }

    @Override // X.InterfaceC637920OtP
    public final void setInfoListener(ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener) {
        this.LJFF = iLiveStreamInfoListener;
    }

    @Override // X.InterfaceC637920OtP
    public final void Y(ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.removeTextureFrameAvailableListener(iTextureFrameAvailableListener);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void b0(DnsOptimizer dnsOptimizer) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.setDns(dnsOptimizer);
        }
    }

    @Override // X.InterfaceC637870OtK
    public final void enableEffect(boolean z) {
        LJIIJ(z, null, null);
    }

    @Override // X.InterfaceC637920OtP
    public final void j(boolean z) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.setDisplayPlanarRender(z);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void n(Bitmap bitmap) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.setBackGroundPhotoPath(bitmap);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void o(C1454510nqQ c1454510nqQ) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.setAudioDeviceInfoListener(c1454510nqQ);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void setPublishPlanarRender(boolean z) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.setPublishPlanarRender(z);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void E(ILiveStream.ITextureFrameAvailableListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.addTextureFrameAvailableListener(listener);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void K(String streamControlMessage) {
        Intrinsics.checkNotNullParameter(streamControlMessage, "streamControlMessage");
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.sendSdkControlMsg(streamControlMessage);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final RenderVideoSink LLD(String str) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            return liveCore.createRenderVideoSink(str, 0, 0);
        }
        return null;
    }

    @Override // X.InterfaceC637920OtP
    public final void LLF(int i) {
        InterfaceC637670Ot0 interfaceC637670Ot0LJFF = LJFF();
        if (interfaceC637670Ot0LJFF != null) {
            ((C628660OeT) interfaceC637670Ot0LJFF).LIZIZ(i);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void R(String str) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.addUserMetaData("signResult", str, 1);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void S(C631740OjR c631740OjR) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.enableScreenAudioCaptureStereo(true);
        }
        LiveCore liveCore2 = this.LJIIIZ;
        if (liveCore2 != null) {
            liveCore2.registerScreenAudioPlayBack(c631740OjR, 1);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void T(ILiveStream.ILiveStreamErrorListener iLiveStreamErrorListener) {
        if (this.LJ.contains(iLiveStreamErrorListener)) {
            this.LJ.remove(iLiveStreamErrorListener);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void c0(ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener) {
        if (this.LJII.contains(iLiveStreamInfoListener)) {
            this.LJII.remove(iLiveStreamInfoListener);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void e(boolean z) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.enableMixer(false, z);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void n0(int i) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.enableAudioDeviceInputMonitor(true, i);
        }
    }

    @Override // X.InterfaceC637920OtP
    @Deprecated(message = "视频相关的设置一定不要走这个方法")
    public final void updateSdkParams(TEBundle tEBundle) {
        LiveCore liveCore;
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null && (liveCore = c629360Ofb.LIZJ) != null) {
            liveCore.updateSdkParams(tEBundle);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void A(String str) {
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null) {
            C628610OeO c628610OeO = c629360Ofb.LJ;
            if (c628610OeO != null) {
                c628610OeO.LJIIZILJ(str);
            }
            LiveCore liveCore = c629360Ofb.LIZJ;
            if (liveCore != null) {
                liveCore.updateSdkParams(str);
            }
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void C(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        X(view);
        c();
        if (LJJIIJ()) {
            I(0);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final int F(Object obj) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            return liveCore.addSeiField("signResult", obj, 2, true, true, 1);
        }
        return -1;
    }

    @Override // X.InterfaceC637920OtP
    public final void J(ILiveStream.ILiveStreamInfoListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LJII.contains(listener)) {
            this.LJII.add(listener);
        }
    }

    @Override // X.InterfaceC637870OtK
    public final int LJI(boolean z) {
        if (this.LIZ.LJJLIIIIJ) {
            C630130Ogq c630130Ogq = this.LJJIJIIJIL;
            if (c630130Ogq == null) {
                return -1;
            }
            return c630130Ogq.LJ(z, "{\n            \"version\": \"1.0\",\n            \"mode\": 2,\n            \"nodes\": [\n                {\n                    \"name\": \"blit_0\",\n                    \"type\": \"blit\",\n                    \"config\": {\n                        \"keymaps\": {\n                            \"intParam\": {},\n                            \"floatParam\": {},\n                            \"stringParam\": {}\n                        },\n                        \"size\": {\n                            \"width\": 360,\n                            \"height\": 640\n                        }\n                    }\n                },\n                {\n                    \"name\": \"matting_0\",\n                    \"type\": \"matting\",\n                    \"config\": {\n                        \"keymaps\": {\n                            \"intParam\": {},\n                            \"floatParam\": {},\n                            \"stringParam\": {}\n                        },\n                        \"size\": {\n                            \"width\": 360,\n                            \"height\": 640\n                        }\n                    }\n                },\n                {\n                    \"name\": \"find_contour_0\",\n                    \"type\": \"find_contour\",\n                    \"config\": {\n                        \"keymaps\": {\n                            \"intParam\": {\n                                \"find_contour_mode\": 0,\n                                \"find_contour_method\": 1,\n                                \"find_contour_use_matting\": 1\n                            }\n                        }\n                    }\n                }\n            ],\n            \"links\": [\n                {\n                    \"fromNode\": \"blit_0\",\n                    \"fromIndex\": 0,\n                    \"toNode\": \"matting_0\",\n                    \"toIndex\": 0\n                },\n                {\n                    \"fromNode\": \"blit_0\",\n                    \"fromIndex\": 0,\n                    \"toNode\": \"find_contour_0\",\n                    \"toIndex\": 0\n                },\n                {\n                    \"fromNode\": \"matting_0\",\n                    \"fromIndex\": 0,\n                    \"toNode\": \"find_contour_0\",\n                    \"toIndex\": 1\n                }\n            ]\n        }");
        }
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ == null) {
            return -1;
        }
        return iFilterManagerLJIIZILJ.enableFindContour(z, "{\n            \"version\": \"1.0\",\n            \"mode\": 2,\n            \"nodes\": [\n                {\n                    \"name\": \"blit_0\",\n                    \"type\": \"blit\",\n                    \"config\": {\n                        \"keymaps\": {\n                            \"intParam\": {},\n                            \"floatParam\": {},\n                            \"stringParam\": {}\n                        },\n                        \"size\": {\n                            \"width\": 360,\n                            \"height\": 640\n                        }\n                    }\n                },\n                {\n                    \"name\": \"matting_0\",\n                    \"type\": \"matting\",\n                    \"config\": {\n                        \"keymaps\": {\n                            \"intParam\": {},\n                            \"floatParam\": {},\n                            \"stringParam\": {}\n                        },\n                        \"size\": {\n                            \"width\": 360,\n                            \"height\": 640\n                        }\n                    }\n                },\n                {\n                    \"name\": \"find_contour_0\",\n                    \"type\": \"find_contour\",\n                    \"config\": {\n                        \"keymaps\": {\n                            \"intParam\": {\n                                \"find_contour_mode\": 0,\n                                \"find_contour_method\": 1,\n                                \"find_contour_use_matting\": 1\n                            }\n                        }\n                    }\n                }\n            ],\n            \"links\": [\n                {\n                    \"fromNode\": \"blit_0\",\n                    \"fromIndex\": 0,\n                    \"toNode\": \"matting_0\",\n                    \"toIndex\": 0\n                },\n                {\n                    \"fromNode\": \"blit_0\",\n                    \"fromIndex\": 0,\n                    \"toNode\": \"find_contour_0\",\n                    \"toIndex\": 0\n                },\n                {\n                    \"fromNode\": \"matting_0\",\n                    \"fromIndex\": 0,\n                    \"toNode\": \"find_contour_0\",\n                    \"toIndex\": 1\n                }\n            ]\n        }");
    }

    @Override // X.InterfaceC637870OtK
    public final void LJIIJJI(C1599420rc9 c1599420rc9) {
        if (this.LIZ.LJJLIIIIJ) {
            C630130Ogq c630130Ogq = this.LJJIJIIJIL;
            if (c630130Ogq != null) {
                c630130Ogq.LJIIL = c1599420rc9;
                return;
            }
            return;
        }
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ == null) {
            return;
        }
        iFilterManagerLJIIZILJ.setContourDataCallBack(c1599420rc9);
    }

    @Override // X.InterfaceC637920OtP
    public final void k0(Bitmap bitmap) {
        ILayerControl layerControl;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.LJJIIJ = bitmap;
            LiveCore liveCore = this.LJIIIZ;
            if (liveCore != null && (layerControl = liveCore.getLayerControl()) != null) {
                layerControl.setBgBitmap(bitmap);
            }
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void p(C630730Oho c630730Oho) {
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null && c629360Ofb.LJIIIIZZ.contains(c630730Oho)) {
            c629360Ofb.LJIIIIZZ.remove(c630730Oho);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void u(ILiveStream.ILiveStreamErrorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LJ.contains(listener)) {
            this.LJ.add(listener);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void updateSdkParams(String str) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            if (str == null) {
                str = "";
            }
            liveCore.updateSdkParams(str);
        }
        LJJIJIIJIL(this.LJIIIZ);
    }

    @Override // X.InterfaceC637920OtP
    public final void z(float f) {
        LiveCore liveCore;
        if (0.0f <= f && f <= 2.0f && (liveCore = this.LJIIIZ) != null) {
            liveCore.setScreenInteralAudioVolume(f);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void I(int i) {
        LiveCore liveCore;
        ILayerControl layerControl;
        ILayerControl layerControl2;
        if (i > 0) {
            LiveCore liveCore2 = this.LJIIIZ;
            if (liveCore2 != null && (layerControl2 = liveCore2.getLayerControl()) != null) {
                layerControl2.setBgBitmap(null);
                return;
            }
            return;
        }
        Bitmap bitmap = this.LJJIIJ;
        if (bitmap == null || (liveCore = this.LJIIIZ) == null || (layerControl = liveCore.getLayerControl()) == null) {
            return;
        }
        layerControl.setBgBitmap(bitmap);
    }

    public final void LJJIJIL(boolean z) {
        int i = this.LIZIZ.LIZ;
        if (i != 3 && i != 6) {
            this.LJJIL.clear();
            this.LJJIL.add("6");
            this.LJJIL.add(GeckoXAdapter.DEFAULT_BUCKET_ID);
            this.LJJIZ.clear();
            if (!this.LJIILLIIL && !z) {
                this.LJJIZ.add("0");
            } else {
                this.LJJIZ.add("2");
            }
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void N(float f) throws JSONException {
        AudioDeviceModule adm;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("volume=");
        sb.append(f);
        sb.append(", reason=");
        sb.append("perf on freeze");
        LJJIIJZLJL("setMicVolume", StringBuilderCache.release(sb), "perf on freeze");
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null && (adm = liveCore.getADM()) != null) {
            adm.setMicVolume(f);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void P(boolean z) {
        IVideoCapturerControl videoCapturerControl;
        IVideoCapturerControl videoCapturerControl2;
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null) {
            C628610OeO c628610OeO = c629360Ofb.LJ;
            if (c628610OeO != null) {
                if (z) {
                    C628520OeF c628520OeF = c628610OeO.LJ;
                    if (c628520OeF != null) {
                        c628520OeF.startLiveOneKeyProcess();
                        return;
                    }
                    return;
                }
                C628520OeF c628520OeF2 = c628610OeO.LJ;
                if (c628520OeF2 == null) {
                    return;
                }
                c628520OeF2.stopLiveOneKeyProcess();
                return;
            }
            if (z) {
                LiveCore liveCore = c629360Ofb.LIZJ;
                if (liveCore == null || (videoCapturerControl2 = liveCore.getVideoCapturerControl()) == null) {
                    return;
                }
                videoCapturerControl2.startLiveOneKeyProcess();
                return;
            }
            LiveCore liveCore2 = c629360Ofb.LIZJ;
            if (liveCore2 == null || (videoCapturerControl = liveCore2.getVideoCapturerControl()) == null) {
                return;
            }
            videoCapturerControl.stopLiveOneKeyProcess();
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void U(C630730Oho c630730Oho) {
        int captureAdaptedWidth;
        LiveCore.Builder builder;
        LiveCore.Builder builder2;
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null && !c629360Ofb.LJIIIIZZ.contains(c630730Oho)) {
            c629360Ofb.LJIIIIZZ.add(c630730Oho);
            LiveCore liveCore = c629360Ofb.LIZJ;
            int captureAdaptedHeight = -1;
            if (liveCore != null && (builder2 = liveCore.getBuilder()) != null) {
                captureAdaptedWidth = builder2.getCaptureAdaptedWidth();
            } else {
                captureAdaptedWidth = -1;
            }
            LiveCore liveCore2 = c629360Ofb.LIZJ;
            if (liveCore2 != null && (builder = liveCore2.getBuilder()) != null) {
                captureAdaptedHeight = builder.getCaptureAdaptedHeight();
            }
            c630730Oho.onSupportCaptureResolution(captureAdaptedWidth, captureAdaptedHeight, c629360Ofb.LJII);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void X(View view) {
        if (PerformanceTestSettings.TEST_DISABLE_STREAM_PREVIEW.getValue().booleanValue()) {
            return;
        }
        this.LJJIJIIJI = view;
        if (LJJIIJ()) {
            LiveCore liveCore = this.LJIIIZ;
            if (liveCore != null) {
                liveCore.setDisplay(view, 1024L);
                return;
            }
            return;
        }
        LiveCore liveCore2 = this.LJIIIZ;
        if (liveCore2 == null) {
            return;
        }
        liveCore2.setDisplay(view);
    }

    public static void LJJIJIIJIL(LiveCore liveCore) {
        IFeatureService iFeatureService;
        InterfaceC912590ZkM featureManager;
        if (liveCore != null && (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            String currentResolutionKey = ((IBroadcastApiService) ServiceManager.LJIIJ(IBroadcastApiService.class)).getCurrentResolutionKey();
            FeatureType featureType = FeatureType.MONITOR;
            featureManager.LJIILL("anchor_push_resolution", currentResolutionKey, featureType);
            featureManager.LJIILL("anchor_push_fps", Integer.valueOf(liveCore.getBuilder().getVideoFps()), featureType);
            featureManager.LJIILL("anchor_push_max_bitrate", Integer.valueOf(liveCore.getBuilder().getVideoMaxBitrate()), featureType);
            featureManager.LJIILL("anchor_push_min_bitrate", Integer.valueOf(liveCore.getBuilder().getVideoMinBitrate()), featureType);
            featureManager.LJIILL("anchor_push_default_bitrate", Integer.valueOf(liveCore.getBuilder().getVideoBitrate()), featureType);
        }
    }

    public final void LJIIL(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                this.LJJIL.add("0");
                return;
            }
            if (num.intValue() == 1) {
                if (this.LIZ.LJJLI) {
                    this.LJJIL.add("3");
                    return;
                } else {
                    this.LJJIL.add(ProfileManager.VERSION);
                    return;
                }
            }
            if (num.intValue() == 2) {
                if (this.LIZ.LJJLI) {
                    this.LJJIL.add("4");
                    return;
                } else {
                    this.LJJIL.add("2");
                    return;
                }
            }
            if (num.intValue() == 4) {
                this.LJJIL.add("6");
            } else if (num.intValue() == 3) {
                this.LJJIL.add("5");
            } else {
                if (num.intValue() != 5) {
                    return;
                }
                this.LJJIL.add("7");
            }
        }
    }

    public final void LJJIJLIJ(Integer num) {
        Integer numValueOf;
        LiveCore.Builder builder;
        this.LJJIL.clear();
        if (num == null) {
            Set<String> set = this.LJJIL;
            C629360Ofb c629360Ofb = this.LJJIIJZLJL;
            if (c629360Ofb != null) {
                int i = 1;
                if (c629360Ofb.LJ != null) {
                    C628630OeQ c628630OeQ = c629360Ofb.LJFF;
                    i = (c628630OeQ == null || c628630OeQ.LIZJ() != 1) ? 3 : 4;
                } else {
                    LiveCore liveCore = c629360Ofb.LIZJ;
                    if (liveCore != null && (builder = liveCore.getBuilder()) != null && builder.getVideoCaptureDevice() == 1) {
                        i = 2;
                    }
                }
                numValueOf = Integer.valueOf(i);
            } else {
                numValueOf = null;
            }
            set.add(String.valueOf(numValueOf));
            return;
        }
        LJIIL(num);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJL(java.lang.String r11) throws org.json.JSONException {
        /*
            r10 = this;
            java.lang.String r0 = "reason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startAudioCapture "
            r1.append(r0)
            r1.append(r11)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "reason="
            r1.append(r0)
            r1.append(r11)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "startAudioCapture"
            r10.LJJIIJZLJL(r0, r1, r11)
            X.0Oj4 r0 = X.C631510Oj4.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3a
            r10.LJIILL()
        L3a:
            com.ss.avframework.livestreamv2.core.LiveCore r6 = r10.LJIIIZ
            if (r6 == 0) goto L77
            r2 = 9200023(0x8c6197, float:1.2891978E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L7b
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L7b
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = -1843663595(0xffffffff921bed15, float:-4.92016E-28)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200023(0x8c6197, float:1.2891978E-38)
            java.lang.String r4 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r5 = "startAudioCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L7b
        L77:
            r0 = 1
            r10.LJJIJL = r0
            return
        L7b:
            r6.startAudioCapture()
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.LJJJJL(java.lang.String):void");
    }

    @Override // X.InterfaceC637920OtP
    public final void LL(JSONObject jSONObject) {
        IVideoCapturerControl videoCapturerControl;
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null && jSONObject != null) {
            C628610OeO c628610OeO = c629360Ofb.LJ;
            if (c628610OeO != null) {
                C628520OeF c628520OeF = c628610OeO.LJ;
                if (c628520OeF != null) {
                    c628520OeF.LJFF(jSONObject);
                    return;
                }
                return;
            }
            LiveAlgorithmParam.RhythmicMotion rhythmicMotion = new LiveAlgorithmParam.RhythmicMotion(new float[3], 0.0f, 0.0f);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cropList");
            if (jSONArrayOptJSONArray != null) {
                float[] fArr = new float[jSONArrayOptJSONArray.length()];
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    fArr[i] = (float) jSONArrayOptJSONArray.optDouble(i);
                }
                rhythmicMotion.setCropList(fArr);
            }
            rhythmicMotion.setMaxAlpha((float) jSONObject.optDouble("maxAlpha"));
            rhythmicMotion.setMaxVelocity((float) jSONObject.optDouble("maxVelocity"));
            LiveCore liveCore = c629360Ofb.LIZJ;
            if (liveCore == null || (videoCapturerControl = liveCore.getVideoCapturerControl()) == null) {
                return;
            }
            videoCapturerControl.startCameraRhythmAlgorithm(rhythmicMotion);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void start(String str) {
        if (PerformanceTestSettings.TEST_DISABLE_PUSH_STREAM.getValue().booleanValue()) {
            return;
        }
        if (str == null || str.length() == 0) {
            str = this.LIZ.LIZIZ;
        }
        LJJIJIIJI();
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.start(str);
        }
        this.LIZIZ.LIZ = 1;
        if (ServiceManager.getService(IPushStreamDataManager.class) == null && C442650HHg.LIZIZ()) {
            ServiceManager.registerService(IPushStreamDataManager.class, new C630630Ohe(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startZoom(float r4) {
        /*
            r3 = this;
            X.0Ofb r2 = r3.LJJIIJZLJL
            if (r2 == 0) goto L32
            X.0OeO r0 = r2.LJ
            r1 = 1
            if (r0 == 0) goto L33
            X.0OeF r0 = r0.LJ
            if (r0 == 0) goto L46
            int r0 = r0.startZoom(r1, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L15:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "start Zoom:Ratio:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ",result:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LiveStream"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
        L32:
            return
        L33:
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r2.LIZJ
            if (r0 == 0) goto L46
            com.ss.avframework.livestreamv2.control.IVideoCapturerControl r0 = r0.getVideoCapturerControl()
            if (r0 == 0) goto L46
            int r0 = r0.startZoom(r1, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            goto L15
        L46:
            r2 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.startZoom(float):void");
    }

    @Override // X.InterfaceC637920OtP
    public final void switchVideoCapture(int i) {
        LJJIJLIJ(Integer.valueOf(i));
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null) {
            C628610OeO c628610OeO = c629360Ofb.LJ;
            if (c628610OeO != null) {
                c628610OeO.LJIILLIIL(i);
            }
            LiveCore liveCore = c629360Ofb.LIZJ;
            if (liveCore != null) {
                if (!HeliosOptimize.shouldSkip(9200021, liveCore)) {
                    Object[] objArr = {Integer.valueOf(i)};
                    if (!HeliosOptimize.shouldSkip(9200021, liveCore, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
                        extraInfo.setHashTokenValue(-917937551);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(9200021, "com/ss/avframework/livestreamv2/core/LiveCore", "switchVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                liveCore.switchVideoCapture(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0083  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI(java.lang.String r11) throws org.json.JSONException {
        /*
            r10 = this;
            java.lang.String r0 = "reason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "stopAudioCapture "
            r1.append(r0)
            r1.append(r11)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0Oj4 r0 = X.C631510Oj4.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2e
            java.util.Set<java.lang.String> r0 = r10.LJJIZ
            r0.clear()
            java.util.Set<java.lang.String> r1 = r10.LJJIZ
            java.lang.String r0 = "0"
            r1.add(r0)
        L2e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "reason="
            r1.append(r0)
            r1.append(r11)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "stopAudioCapture"
            r10.LJJIIJZLJL(r0, r1, r11)
            com.ss.avframework.livestreamv2.core.LiveCore r6 = r10.LJIIIZ
            r1 = 0
            if (r6 == 0) goto L80
            r2 = 9200024(0x8c6198, float:1.289198E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L83
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L83
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = -1075920715(0xffffffffbfdec0b5, float:-1.740256)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200024(0x8c6198, float:1.289198E-38)
            java.lang.String r4 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r5 = "stopAudioCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L83
        L80:
            r10.LJJIJL = r1
            return
        L83:
            r6.stopAudioCapture()
            goto L80
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.LJJJJLI(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void pause(java.lang.String r11) throws org.json.JSONException {
        /*
            r10 = this;
            java.lang.String r0 = "reason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "pause "
            r1.append(r0)
            r1.append(r11)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0Ohc r0 = r10.LIZ
            long r2 = r0.LJIILLIIL
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L25
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r10.LJIJJLI
            X.0Ohf r0 = r10.LJJJI
            r1.postDelayed(r0, r2)
        L25:
            X.0Oj4 r0 = X.C631510Oj4.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 3
            r3 = 0
            if (r0 == 0) goto L48
            r10.LJJIJIL(r3)
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r10.LJIIIZ
            if (r0 == 0) goto L45
            com.ss.avframework.livestreamv2.core.LiveCore$Builder r0 = r0.getBuilder()
            if (r0 == 0) goto L45
            r0.setBgMode(r1)
        L45:
            LJJIIZI()
        L48:
            java.lang.Exception r2 = new java.lang.Exception
            r2.<init>()
            java.lang.String r0 = "create_duration"
            com.bytedance.android.live.core.log.ALogger.e(r0, r2)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "reason="
            r2.append(r0)
            r2.append(r11)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "pause"
            r10.LJJIIJZLJL(r0, r2, r11)
            com.bytedance.android.livelinksdk.Client r0 = r10.LJIIJJI
            if (r0 == 0) goto L6e
            r0.pause()
        L6e:
            X.0Ofb r2 = r10.LJJIIJZLJL
            if (r2 == 0) goto Lb5
            X.0OeO r0 = r2.LJ
            if (r0 == 0) goto L79
            r0.LJIIIIZZ()
        L79:
            com.ss.avframework.livestreamv2.core.LiveCore r6 = r2.LIZJ
            if (r6 == 0) goto Lb5
            r2 = 9200020(0x8c6194, float:1.2891974E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto Lba
            java.lang.Object[] r7 = new java.lang.Object[r3]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto Lba
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r3, r0)
            r0 = 296598681(0x11adbc99, float:2.741082E-28)
            r9.setHashTokenValue(r0)
            r9.psm = r3
            r3 = 9200020(0x8c6194, float:1.2891974E-38)
            java.lang.String r4 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r5 = "pause"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lba
        Lb5:
            X.063g r0 = r10.LIZIZ
            r0.LIZ = r1
            return
        Lba:
            r6.pause()
            goto Lb5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.pause(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(int r12) {
        /*
            r11 = this;
            X.0Oj4 r0 = X.C631510Oj4.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L14
            r11.LJJIJL()
            LJJIJ()
        L14:
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r11.LJIIIZ
            if (r0 == 0) goto L21
            com.ss.avframework.livestreamv2.core.LiveCore$Builder r0 = r0.getBuilder()
            if (r0 == 0) goto L21
            r0.setBgMode(r12)
        L21:
            X.0Ofb r2 = r11.LJJIIJZLJL
            r1 = 0
            if (r2 == 0) goto L69
            X.0OeO r0 = r2.LJ
            if (r0 == 0) goto L2d
            r0.LJIIL()
        L2d:
            com.ss.avframework.livestreamv2.core.LiveCore r6 = r2.LIZJ
            if (r6 == 0) goto L69
            r2 = 9200026(0x8c619a, float:1.2891982E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto Ld0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto Ld0
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = -506745604(0xffffffffe1cbacfc, float:-4.6964424E20)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200026(0x8c619a, float:1.2891982E-38)
            java.lang.String r4 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r5 = "resume"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Ld0
        L69:
            com.ss.avframework.livestreamv2.core.LiveCore r7 = r11.LJIIIZ
            if (r7 == 0) goto Lae
            boolean r2 = r11.LJIILLIIL
            r3 = 9200025(0x8c6199, float:1.2891981E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto Lcc
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r8[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto Lcc
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Z)V"
            r10.<init>(r1, r0)
            r0 = 1974962012(0x75b7875c, float:4.6530065E32)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 9200025(0x8c6199, float:1.2891981E-38)
            java.lang.String r5 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r6 = "setAudioMute"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lcc
        Lae:
            X.063g r1 = r11.LIZIZ
            r0 = 2
            r1.LIZ = r0
            java.lang.String r1 = "ttlive_resume_live"
            r0 = 0
            X.0aa5 r2 = com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LIZJ(r1, r0, r0, r0)
            java.lang.String r1 = "manual"
            r2.LIZJ(r1)
            java.lang.String r0 = "status_msg"
            r2.LJIIIIZZ(r1, r0)
            com.bytedance.android.live.core.monitor.LiveMonitor r0 = r2.LIZ()
            r0.LIZ()
            return
        Lcc:
            r7.setAudioMute(r2)
            goto Lae
        Ld0:
            r6.resume()
            goto L69
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.q(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void start(java.util.List<java.lang.String> r11) {
        /*
            r10 = this;
            com.bytedance.android.livesdk.config.PerformanceTestSettingKey<java.lang.Boolean> r0 = com.bytedance.android.livesdk.config.PerformanceTestSettings.TEST_DISABLE_PUSH_STREAM
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lf
            return
        Lf:
            r3 = 0
            r1 = 1
            if (r11 == 0) goto L3d
            boolean r0 = r11.isEmpty()
            if (r0 != 0) goto L3d
            r0 = 0
        L1a:
            java.lang.String r4 = "zbd-test-push"
            if (r0 == 0) goto L3f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "url = "
            r1.append(r0)
            X.0Ohc r0 = r10.LIZ
            java.lang.String r0 = r0.LIZIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r4, r0)
            X.0Ohc r0 = r10.LIZ
            java.lang.String r0 = r0.LIZIZ
            r10.start(r0)
            return
        L3d:
            r0 = 1
            goto L1a
        L3f:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "urlList = "
            r2.append(r0)
            int r0 = r11.size()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.bytedance.android.live.core.log.ALogger.i(r4, r0)
            r10.LJJIJIIJI()
            com.ss.avframework.livestreamv2.core.LiveCore r6 = r10.LJIIIZ
            if (r6 == 0) goto L97
            r2 = 9200017(0x8c6191, float:1.289197E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto Lb4
            java.lang.Object[] r7 = new java.lang.Object[r1]
            r7[r3] = r11
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto Lb4
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/util/List;)V"
            r9.<init>(r3, r0)
            r0 = 1559503308(0x5cf421cc, float:5.49736435E17)
            r9.setHashTokenValue(r0)
            r9.psm = r3
            r3 = 9200017(0x8c6191, float:1.289197E-38)
            java.lang.String r4 = "com/ss/avframework/livestreamv2/core/LiveCore"
            java.lang.String r5 = "start"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lb4
        L97:
            X.063g r0 = r10.LIZIZ
            r0.LIZ = r1
            java.lang.Class<com.bytedance.android.livesdkapi.service.IPushStreamDataManager> r0 = com.bytedance.android.livesdkapi.service.IPushStreamDataManager.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            if (r0 != 0) goto Lb3
            boolean r0 = X.C442650HHg.LIZIZ()
            if (r0 == 0) goto Lb3
            java.lang.Class<com.bytedance.android.livesdkapi.service.IPushStreamDataManager> r1 = com.bytedance.android.livesdkapi.service.IPushStreamDataManager.class
            X.0Ohe r0 = new X.0Ohe
            r0.<init>(r10)
            com.bytedance.android.live.utility.ServiceManager.registerService(r1, r0)
        Lb3:
            return
        Lb4:
            r6.start(r11)
            goto L97
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.start(java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00df A[Catch: all -> 0x00fb, TryCatch #0 {, blocks: (B:6:0x007a, B:8:0x007e, B:10:0x008c, B:12:0x0098, B:14:0x009e, B:15:0x00a4, B:17:0x00b0, B:19:0x00b8, B:21:0x00cb, B:22:0x00db, B:24:0x00df, B:25:0x00e8), top: B:54:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e8 A[Catch: all -> 0x00fb, TryCatch #0 {, blocks: (B:6:0x007a, B:8:0x007e, B:10:0x008c, B:12:0x0098, B:14:0x009e, B:15:0x00a4, B:17:0x00b0, B:19:0x00b8, B:21:0x00cb, B:22:0x00db, B:24:0x00df, B:25:0x00e8), top: B:54:0x007a }] */
    /* JADX WARN: Type inference failed for: r0v49, types: [X.0PBj] */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livelinksdk.Client LJLJJL(X.C641020OyP r15) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.LJLJJL(X.0OyP):com.bytedance.android.livelinksdk.Client");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fd  */
    @Override // X.InterfaceC637920OtP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resume(java.lang.String r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.resume(java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0195, code lost:
    
        r1 = kotlin.text.StringsKt__StringsKt.trim((java.lang.CharSequence) r1.get(1)).toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x01a9, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x01ad, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Removed duplicated region for block: B:252:0x074e  */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0Ohi] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0Ohf] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0Orr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveStream4(X.C630610Ohc r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1941
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.pushstream.LiveStream4.<init>(X.0Ohc):void");
    }

    @Override // X.InterfaceC637920OtP
    public final void G(Bundle bundle, ILiveStream.CatchPicCallback catchPicCallback) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.catchMediaData(bundle, catchPicCallback);
        }
    }

    public static double LJIILLIIL(String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                return JSONObjectProtectorUtils.getDouble(jSONObject, str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pus1.liv39", "gdou1fjob", "org/json/JSONException", ProfileManager.VERSION);
                return -1.0d;
            }
        }
        return -1.0d;
    }

    public final void LJJIIZ(int i, C0QJA c0qja) {
        QmiHandler.removeCallbacksAndMessages2(this.LJIJJLI, null);
        InterfaceC631080OiN interfaceC631080OiN = this.LJIIL;
        if (interfaceC631080OiN != null) {
            interfaceC631080OiN.onStreamEnd(i, c0qja);
        }
        if (C631520Oj5.LIZ.getValue().booleanValue()) {
            this.LJIIL = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Oi5] */
    @Override // X.InterfaceC637920OtP
    public final void Z(final C1450450njs dirtyDetectCallBack, String path) {
        Intrinsics.checkNotNullParameter(dirtyDetectCallBack, "dirtyDetectCallBack");
        Intrinsics.checkNotNullParameter(path, "path");
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null) {
            ?? r1 = new InterfaceC629420Ofh() { // from class: X.0Oi5
                @Override // X.InterfaceC629420Ofh
                public final void onSuccess(int i, float f, int i2) {
                    if (i == 21) {
                        dirtyDetectCallBack.LIZ(f, i2);
                    }
                }
            };
            C628610OeO c628610OeO = c629360Ofb.LJ;
            if (c628610OeO != 0) {
                c628610OeO.LJFF(r1, path);
            }
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void l(String str, C633890Omu c633890Omu) {
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null) {
            C628610OeO c628610OeO = c629360Ofb.LJ;
            if (c628610OeO != null) {
                c628610OeO.LJIIZILJ(str);
            }
            LiveCore liveCore = c629360Ofb.LIZJ;
            if (liveCore != null) {
                liveCore.updateSdkParams(str, c633890Omu);
            }
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void o0(Bundle bundle, ILiveStream.CatchMediaDataCallback callback) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.catchMediaData(bundle, callback);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void LLFF(int i, int i2) throws JSONException {
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", i);
            jSONObject2.put("height", i2);
            jSONObject.put("PushBase", jSONObject2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            LiveCore liveCore = c629360Ofb.LIZJ;
            if (liveCore != null) {
                liveCore.updateSdkParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            C628610OeO c628610OeO = c629360Ofb.LJ;
            if (c628610OeO != null) {
                c628610OeO.LJIIZILJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
        LJJIJIIJIL(this.LJIIIZ);
    }

    @Override // X.InterfaceC637920OtP
    public final void h0(final String sdkParams, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(sdkParams, "sdkParams");
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.updateSdkParams(sdkParams, new ILiveStream.ISdkParamsUpdateCallback() { // from class: X.0OdX
                @Override // com.ss.avframework.livestreamv2.ILiveStream.ISdkParamsUpdateCallback
                public final void onSdkParamsUpdate(ILiveStream.SdkParamsUpdateStatus sdkParamsUpdateStatus) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("changeBitrateDegradeRatio updateSdkParams result: ");
                    sb.append(sdkParamsUpdateStatus);
                    sb.append(" sdkParams:");
                    sb.append(sdkParams);
                    ALogger.i("LiveStream", StringBuilderCache.release(sb));
                }
            });
        }
        LJJIJIIJIL(this.LJIIIZ);
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_CHANGE_BITRATE_DEGRADE_RATIO, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LIZJ("anchor_bitrate_degrade_ratio_strategy_config");
        c944660aa5LIZJ.LJ = jSONObject;
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @Override // X.InterfaceC637920OtP
    public final void m0(int i, int i2) {
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null) {
            C628630OeQ c628630OeQ = c629360Ofb.LJFF;
            if (c628630OeQ != null) {
                c628630OeQ.LIZLLL().LIZIZ = i;
                c628630OeQ.LIZLLL().LIZJ = i2;
            }
            LiveCore.Builder builder = c629360Ofb.LIZLLL;
            if (builder != null) {
                builder.setVideoCaptureWidth(i);
                builder.setVideoCaptureHeight(i2);
            }
        }
        LJJIJIIJIL(this.LJIIIZ);
    }

    @Override // X.InterfaceC637870OtK
    public final void setRenderCacheString(String str, String str2) {
        EffectWrapper effectWrapper;
        if (this.LIZ.LJJLIIIIJ) {
            C630130Ogq c630130Ogq = this.LJJIJIIJIL;
            if (c630130Ogq != null && c630130Ogq.LJFF() && (effectWrapper = c630130Ogq.LIZJ) != null) {
                effectWrapper.setRenderCacheString(str, str2);
                return;
            }
            return;
        }
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ == null) {
            return;
        }
        iFilterManagerLJIIZILJ.setRenderCacheString(str, str2);
    }

    @Override // X.InterfaceC637930OtQ
    public final void LJIL(final JSONObject jSONObject, final C645180PCf c645180PCf) {
        final C630130Ogq c630130Ogq;
        if (this.LIZ.LJJLIIIIJ) {
            final C630130Ogq c630130Ogq2 = this.LJJIJIIJIL;
            if (c630130Ogq2 != null) {
                c630130Ogq2.LIZIZ.post(new Runnable() { // from class: X.0OhQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        EffectWrapper effectWrapper = c630130Ogq2.LIZJ;
                        if (effectWrapper != null) {
                            Intrinsics.checkNotNull(effectWrapper, "null cannot be cast to non-null type com.bytedance.android.liveffect.EffectWrapper");
                            effectWrapper.setEffectInfoChangeListener(c645180PCf);
                        }
                    }
                });
            }
            if (jSONObject != null && (c630130Ogq = this.LJJIJIIJIL) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                c630130Ogq.LIZIZ.post(new Runnable() { // from class: X.0Oh0
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String c = "live";
                    public final /* synthetic */ String d = "";

                    @Override // java.lang.Runnable
                    public final void run() {
                        int effectABInfo;
                        if (c630130Ogq.LJFF()) {
                            EffectWrapper effectWrapper = c630130Ogq.LIZJ;
                            if (effectWrapper != null) {
                                effectABInfo = effectWrapper.setEffectABInfo(jSONObject, this.c);
                                if (effectABInfo == 0) {
                                    return;
                                }
                            } else {
                                effectABInfo = -1;
                            }
                            c630130Ogq.LJIILL.onError(effectABInfo, this.d);
                        }
                    }
                });
            }
            final C630130Ogq c630130Ogq3 = this.LJJIJIIJIL;
            if (c630130Ogq3 != null) {
                c630130Ogq3.LIZIZ.post(new Runnable() { // from class: X.0OhT
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String b = "live";

                    @Override // java.lang.Runnable
                    public final void run() {
                        EffectWrapper effectWrapper;
                        if (c630130Ogq3.LJFF() && (effectWrapper = c630130Ogq3.LIZJ) != null) {
                            effectWrapper.insertEffectLicense(this.b);
                        }
                    }
                });
                return;
            }
            return;
        }
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ != null) {
            iFilterManagerLJIIZILJ.setEffectInfoChangeListener(c645180PCf);
        }
        IFilterManager iFilterManagerLJIIZILJ2 = LJIIZILJ();
        if (iFilterManagerLJIIZILJ2 != null) {
            iFilterManagerLJIIZILJ2.setABInfoToEffect(jSONObject, "live");
        }
        IFilterManager iFilterManagerLJIIZILJ3 = LJIIZILJ();
        if (iFilterManagerLJIIZILJ3 == null) {
            return;
        }
        iFilterManagerLJIIZILJ3.setLicenseToEffect("live", true);
    }

    @Override // X.InterfaceC637920OtP
    public final void W(Boolean bool, String str) {
        InterfaceC912590ZkM featureManager;
        boolean zBooleanValue;
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && str != null) {
            this.LJJIFFI = str;
        }
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null) {
            LiveCore liveCore = c629360Ofb.LIZJ;
            if (liveCore != null) {
                liveCore.updateSdkParams(str);
            }
            C628610OeO c628610OeO = c629360Ofb.LJ;
            if (c628610OeO != null) {
                c628610OeO.LJIIZILJ(str);
            }
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            Boolean bool2 = Boolean.FALSE;
            FeatureType featureType = FeatureType.MONITOR;
            featureManager.LJIILL("is_strategy_support_scene", bool2, featureType);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            featureManager.LJIILL("is_cache_sdkParams_changed", Boolean.valueOf(zBooleanValue), featureType);
        }
        LJJIJIIJIL(this.LJIIIZ);
    }

    @Override // X.InterfaceC637920OtP
    public final void a0(int i, String reason) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("fps", i);
            jSONObject.put("PushBase", jSONObject2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            LiveCore liveCore = c629360Ofb.LIZJ;
            if (liveCore != null) {
                liveCore.updateSdkParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            C628610OeO c628610OeO = c629360Ofb.LJ;
            if (c628610OeO != null) {
                c628610OeO.LJIIZILJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_CHANGE_VIDEO_FPS, null, null, null);
            c944660aa5LIZJ.LJIILIIL(0);
            c944660aa5LIZJ.LIZJ(reason);
            c944660aa5LIZJ.LJIIIIZZ(Integer.valueOf(i), "target_fps");
            c944660aa5LIZJ.LIZ().LIZ();
        }
        LJJIJIIJIL(this.LJIIIZ);
    }

    @Override // X.InterfaceC637920OtP
    public final void x(String reason, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mute=");
        sb.append(z);
        sb.append(", reason=");
        sb.append(reason);
        LJJIIJZLJL("setAudioMute", StringBuilderCache.release(sb), reason);
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            if (!HeliosOptimize.shouldSkip(9200025, liveCore)) {
                Object[] objArr = {Boolean.valueOf(z)};
                if (!HeliosOptimize.shouldSkip(9200025, liveCore, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Z)V");
                    extraInfo.setHashTokenValue(-1493940952);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200025, "com/ss/avframework/livestreamv2/core/LiveCore", "setAudioMute", liveCore, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            liveCore.setAudioMute(z);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void LJZL(boolean z, String reason) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mute=");
        sb.append(z);
        sb.append(", reason=");
        sb.append(reason);
        LJJIIJZLJL("setAudioMute", StringBuilderCache.release(sb), reason);
        this.LJIILLIIL = z;
        if (C631510Oj4.LIZ.getValue().booleanValue()) {
            this.LJJIZ.clear();
            if (this.LJIILLIIL) {
                this.LJJIZ.add("2");
            } else {
                this.LJJIZ.add(ProfileManager.VERSION);
            }
        }
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            if (!HeliosOptimize.shouldSkip(9200025, liveCore)) {
                Object[] objArr = {Boolean.valueOf(z)};
                if (!HeliosOptimize.shouldSkip(9200025, liveCore, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Z)V");
                    extraInfo.setHashTokenValue(-2130950694);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200025, "com/ss/avframework/livestreamv2/core/LiveCore", "setAudioMute", liveCore, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            liveCore.setAudioMute(z);
        }
    }

    public final void LJIILIIL(C630610Ohc c630610Ohc, LiveCore.Builder builder) throws JSONException {
        Point point;
        int iLIZ;
        int i;
        int i2;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type:");
        sb.append(c630610Ohc.LIZJ);
        sb.append(" ,currentResolutionKey:");
        AnchorVideoResolutionManager.LIZ.getClass();
        sb.append(AnchorVideoResolutionManager.LJII);
        sb.append(" LIVE_ANCHOR_SCREEN_RECORD_RESOULITON_OPTIMIZE.value:");
        C631050OiK c631050OiK = C631050OiK.LIZ;
        sb.append(c631050OiK.getValue());
        ALogger.i("resolution_opti", StringBuilderCache.release(sb));
        boolean z2 = false;
        if (C631060OiL.LIZ.getValue().booleanValue() && c630610Ohc.LIZJ == 2 && c631050OiK.getValue().contains(AnchorVideoResolutionManager.LJII)) {
            int i3 = c630610Ohc.LJIIIIZZ;
            int i4 = c630610Ohc.LJIIIZ;
            int videoWidth = builder.getVideoWidth();
            int videoHeight = builder.getVideoHeight();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("liveStream4-displayWidth:");
            sb2.append(i3);
            sb2.append(" displayHeight:");
            sb2.append(i4);
            sb2.append(" ,targetWidth:");
            sb2.append(videoWidth);
            sb2.append(" ,targetHeight:");
            sb2.append(videoHeight);
            ALogger.i("resolution_opti", StringBuilderCache.release(sb2));
            if (i3 > 0 && i4 > 0) {
                if (videoWidth > videoHeight) {
                    z = true;
                } else {
                    z = false;
                }
                float fMax = Math.max(videoWidth, videoHeight);
                float fMax2 = Math.max(i3, i4);
                float fMin = Math.min(i3, i4);
                if (fMax2 <= fMax) {
                    if (z) {
                        int i5 = (int) fMax2;
                        int i6 = (int) fMin;
                        point = new Point(i5 - (i5 % 16), i6 - (i6 % 16));
                    } else {
                        int i7 = (int) fMin;
                        int i8 = (int) fMax2;
                        point = new Point(i7 - (i7 % 16), i8 - (i8 % 16));
                    }
                } else {
                    float f = (fMin / fMax2) * fMax;
                    point = z ? new Point((int) fMax, (int) f) : new Point((int) f, (int) fMax);
                }
            } else {
                point = new Point(videoWidth, videoHeight);
            }
        } else {
            int i9 = c630610Ohc.LJIIIIZZ;
            int i10 = c630610Ohc.LJIIIZ;
            int videoWidth2 = builder.getVideoWidth();
            int videoHeight2 = builder.getVideoHeight();
            point = new Point(videoWidth2, videoHeight2);
            if (i9 > i10) {
                iLIZ = C631000OiF.LIZ(i9, i10);
            } else {
                iLIZ = C631000OiF.LIZ(i10, i9);
            }
            int i11 = (i9 / iLIZ) * 16;
            int i12 = (i10 / iLIZ) * 16;
            int i13 = i11;
            int i14 = i12;
            while (true) {
                i = i13 * i14;
                i2 = videoWidth2 * videoHeight2;
                if (i >= i2) {
                    break;
                }
                i13 += i11;
                i14 += i12;
                z2 = true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("live_core cover preview size: ");
            sb3.append(i9);
            sb3.append(':');
            sb3.append(i10);
            sb3.append("  target: ");
            sb3.append(videoWidth2);
            sb3.append(':');
            sb3.append(videoHeight2);
            sb3.append("   gcd: ");
            sb3.append(iLIZ);
            sb3.append(" shouldAdjust: ");
            sb3.append(z2);
            ALogger.i("game-screen-capture", StringBuilderCache.release(sb3));
            if (z2) {
                point.x = i13;
                point.y = i14;
            } else if (i != i2) {
                float f2 = i9 / i10;
                if (videoHeight2 > videoWidth2) {
                    point.x = (int) (f2 * videoHeight2);
                    point.y = videoHeight2;
                } else {
                    point.x = videoWidth2;
                    point.y = (int) (videoWidth2 / f2);
                }
            }
            point.x = ((point.x + 1) / 2) * 2;
            point.y = ((point.y + 1) / 2) * 2;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("live_core cover final size ");
            sb4.append(point.x);
            sb4.append(':');
            sb4.append(point.y);
            ALogger.i("game-screen-capture", StringBuilderCache.release(sb4));
            C630710Ohm value = C630740Ohp.LIZ.getValue();
            if (value.LIZ() && Math.min(i9, i10) >= Math.min(videoWidth2, videoHeight2)) {
                String strLJ = value.LJ();
                AnchorVideoResolutionManager.LIZ.getClass();
                if (Intrinsics.areEqual(strLJ, AnchorVideoResolutionManager.LJII) && Math.min(value.LIZJ(), value.LIZIZ()) == Math.min(videoWidth2, videoHeight2) && Math.max(value.LIZJ(), value.LIZIZ()) == Math.max(videoWidth2, videoHeight2) && point.x * point.y >= value.LIZLLL()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("live_core cover fix final size ");
                    sb5.append(point.x);
                    sb5.append(':');
                    sb5.append(point.y);
                    ALogger.i("game-screen-capture", StringBuilderCache.release(sb5));
                    point.x = i9;
                    point.y = i10;
                }
            }
        }
        builder.setVideoWidth(point.x);
        builder.setVideoHeight(point.y);
        try {
            JSONObject jSONObject = new JSONObject(this.LJJIFFI);
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "PushBase");
            jSONObject2.put("width", point.x);
            jSONObject2.put("height", point.y);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            this.LJJIFFI = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("cacheSdkParams changed:");
            sb6.append(this.LJJIFFI);
            ALogger.w("cacheSdkParams", StringBuilderCache.release(sb6));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pus1.liv39", "adjsitscr", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC637930OtQ
    public final void setupAudioGraphStickerContext(boolean z, boolean z2, boolean z3) {
        IFilterManager iFilterManager;
        if (this.LIZ.LJJLIIIIJ) {
            C630130Ogq c630130Ogq = this.LJJIJIIJIL;
            if (c630130Ogq != null && (iFilterManager = c630130Ogq.LJIIZILJ) != null) {
                iFilterManager.setupAudioGraphStickerContext(z, z2, z3);
                return;
            }
            return;
        }
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ == null) {
            return;
        }
        iFilterManagerLJIIZILJ.setupAudioGraphStickerContext(z, z2, z3);
    }

    @Override // X.InterfaceC637870OtK
    public final void LIZLLL(final IFilterManager.FaceDetectListener faceDetectListener, final IFilterManager.ExpressionDetectListener expressionDetectListener, final IFilterManager.EffectMsgListener effectMsgListener) {
        if (this.LIZ.LJJLIIIIJ) {
            final C630130Ogq c630130Ogq = this.LJJIJIIJIL;
            if (c630130Ogq != null) {
                c630130Ogq.LIZIZ.post(new Runnable() { // from class: X.0OhV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        EffectWrapper effectWrapper = c630130Ogq.LIZJ;
                        if (effectWrapper != null) {
                            effectWrapper.setFaceDetectListener(faceDetectListener);
                        }
                    }
                });
            }
            final C630130Ogq c630130Ogq2 = this.LJJIJIIJIL;
            if (c630130Ogq2 != null) {
                c630130Ogq2.LIZIZ.post(new Runnable() { // from class: X.0OhU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        EffectWrapper effectWrapper = c630130Ogq2.LIZJ;
                        if (effectWrapper != null) {
                            effectWrapper.setExpressionDetectListener(expressionDetectListener);
                        }
                    }
                });
            }
            final C630130Ogq c630130Ogq3 = this.LJJIJIIJIL;
            if (c630130Ogq3 != null) {
                c630130Ogq3.LJIILJJIL = effectMsgListener;
                c630130Ogq3.LIZIZ.post(new Runnable() { // from class: X.0Oga
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        EffectWrapper effectWrapper = c630130Ogq3.LIZJ;
                        if (effectWrapper != null) {
                            effectWrapper.setEffectMsgListener(effectMsgListener);
                        }
                    }
                });
                return;
            }
            return;
        }
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ != null) {
            iFilterManagerLJIIZILJ.setFaceDetectListener(faceDetectListener);
        }
        IFilterManager iFilterManagerLJIIZILJ2 = LJIIZILJ();
        if (iFilterManagerLJIIZILJ2 != null) {
            iFilterManagerLJIIZILJ2.setExpressionDetectListener(expressionDetectListener);
        }
        IFilterManager iFilterManagerLJIIZILJ3 = LJIIZILJ();
        if (iFilterManagerLJIIZILJ3 == null) {
            return;
        }
        iFilterManagerLJIIZILJ3.setEffectMsgListener(effectMsgListener);
    }

    @Override // X.InterfaceC637870OtK
    public final void LJIIJ(boolean z, Pair<Integer, Integer> pair, Boolean bool) {
        IFilterManager iFilterManagerLJIIZILJ;
        C630130Ogq c630130Ogq;
        IFilterManager iFilterManager;
        if (this.LIZ.LJJLIIIIJ) {
            C630130Ogq c630130Ogq2 = this.LJJIJIIJIL;
            if (c630130Ogq2 != null && (iFilterManager = c630130Ogq2.LJIIZILJ) != null) {
                iFilterManager.enable(z);
            }
            if (pair != null && (c630130Ogq = this.LJJIJIIJIL) != null) {
                c630130Ogq.composerSetMode(pair.getFirst().intValue(), pair.getSecond().intValue());
            }
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                C630130Ogq c630130Ogq3 = this.LJJIJIIJIL;
                if (c630130Ogq3 != null) {
                    c630130Ogq3.LIZLLL = zBooleanValue;
                    return;
                }
                return;
            }
            return;
        }
        IFilterManager iFilterManagerLJIIZILJ2 = LJIIZILJ();
        if (iFilterManagerLJIIZILJ2 != null) {
            iFilterManagerLJIIZILJ2.enable(z);
        }
        if (pair != null && (iFilterManagerLJIIZILJ = LJIIZILJ()) != null) {
            iFilterManagerLJIIZILJ.composerSetMode(pair.getFirst().intValue(), pair.getSecond().intValue());
        }
        if (bool == null) {
            return;
        }
        boolean zBooleanValue2 = bool.booleanValue();
        IFilterManager iFilterManagerLJIIZILJ3 = LJIIZILJ();
        if (iFilterManagerLJIIZILJ3 == null) {
            return;
        }
        iFilterManagerLJIIZILJ3.enableMockFace(zBooleanValue2);
    }

    @Override // X.InterfaceC637920OtP
    public final void m(int i, int i2, int i3) throws JSONException {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("defaultBitrate", i);
            jSONObject2.put("minBitrate", i2);
            jSONObject2.put("maxBitrate", i3);
            jSONObject.put("PushBase", jSONObject2);
            liveCore.updateSdkParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        LJJIJIIJIL(this.LJIIIZ);
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_CHANGE_VIDEO_BITRATE, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LIZJ("anchor_bitrate_strategy_config");
        c944660aa5LIZJ.LJIIIIZZ(Integer.valueOf(i), "target_bitrate_default");
        c944660aa5LIZJ.LJIIIIZZ(Integer.valueOf(i2), "target_bitrate_min");
        c944660aa5LIZJ.LJIIIIZZ(Integer.valueOf(i3), "target_bitrate_max");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public final void LJJIIJZLJL(String str, String str2, String str3) throws JSONException {
        int currentScene;
        JSONObject jSONObject = new JSONObject();
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        int curUILayout = 0;
        if (iInteractService != null) {
            currentScene = iInteractService.getCurrentScene();
        } else {
            currentScene = 0;
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null) {
            curUILayout = iInteractService2.getCurUILayout();
        }
        jSONObject.put("event_key", str).put(MiPushCommandMessage.KEY_REASON, str3).put("msg", str2).put("multi_link_scene", currentScene).put("multi_link_ui_layout", curUILayout);
        AVMonitorLogConfig aVMonitorLogConfig = this.LJJJJJ;
        if (aVMonitorLogConfig.stackTrace) {
            int i = aVMonitorLogConfig.stackTraceDepth;
            StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
            StringBuilder sb = new StringBuilder();
            int iMin = Math.min(i, stackTrace.length);
            for (int i2 = 2; i2 < iMin; i2++) {
                sb.append(stackTrace[i2].toString());
                sb.append("\n");
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            jSONObject.put("stack_trace", string);
        }
        IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService3 != null) {
            iInteractService3.onLiveCoreAVLinkLogMonitor(LiveTracingMonitor.EventType.SDK_INTERFACE_CALL.getName(), str, jSONObject);
        }
    }

    public static String LJJII(int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("INFO (");
        sb.append(i);
        sb.append(',');
        sb.append(i2);
        sb.append(',');
        sb.append(i3);
        sb.append(") ");
        String strRelease = StringBuilderCache.release(sb);
        switch (i) {
            case 1:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("starting_publish");
                return StringBuilderCache.release(sb2);
            case 2:
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("started_publish");
                return StringBuilderCache.release(sb3);
            case 3:
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append("stoped_publish");
                return StringBuilderCache.release(sb4);
            case 4:
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease);
                sb5.append("video_starting_capture");
                return StringBuilderCache.release(sb5);
            case 5:
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease);
                sb6.append("video_started_capture");
                return StringBuilderCache.release(sb6);
            case 6:
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(strRelease);
                sb7.append("video_stoped_capture");
                return StringBuilderCache.release(sb7);
            case 7:
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(strRelease);
                sb8.append("audio_starting_capture");
                return StringBuilderCache.release(sb8);
            case 8:
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(strRelease);
                sb9.append("audio_started_capture");
                return StringBuilderCache.release(sb9);
            case 9:
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(strRelease);
                sb10.append("audio_stoped_capture");
                return StringBuilderCache.release(sb10);
            case 10:
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(strRelease);
                sb11.append("rtmp_connecting");
                return StringBuilderCache.release(sb11);
            case 11:
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append(strRelease);
                sb12.append("rtmp_connected");
                return StringBuilderCache.release(sb12);
            case 12:
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append(strRelease);
                sb13.append("rtmp_connect_fail");
                return StringBuilderCache.release(sb13);
            case 13:
                StringBuilder sb14 = StringBuilderCache.get();
                sb14.append(strRelease);
                sb14.append("network too weak");
                return StringBuilderCache.release(sb14);
            case 14:
                StringBuilder sb15 = StringBuilderCache.get();
                sb15.append(strRelease);
                sb15.append("rtmp_disconnected");
                return StringBuilderCache.release(sb15);
            case 15:
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append(strRelease);
                sb16.append("rtmp_reconnecting");
                return StringBuilderCache.release(sb16);
            case 16:
                StringBuilder sb17 = StringBuilderCache.get();
                sb17.append(strRelease);
                sb17.append("video_encoder_format_changed");
                return StringBuilderCache.release(sb17);
            default:
                StringBuilder sb18 = StringBuilderCache.get();
                sb18.append(strRelease);
                sb18.append("UNKONW???");
                return StringBuilderCache.release(sb18);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final long v(AudioDeviceModule.AudioRenderSink audioRenderSink, int i, int i2, boolean z) {
        return ShortVideoAudioPushManager.getAudioLongAddress(audioRenderSink, i, i2, z);
    }

    @Override // X.InterfaceC637930OtQ
    public final void updateAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4) {
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ != null) {
            iFilterManagerLJIIZILJ.updateAudioGraphStickerContext(z, z2, z3, z4);
        }
    }

    @Override // X.InterfaceC637920OtP
    public final void D(int i, int i2, int i3, long j) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.pushVideoFrame(i, false, i2, i3, 180, LJJJJJL, j * 1000);
        }
    }

    @Override // X.InterfaceC639450Ovs
    public final void LJII(int i, float[] fArr, long j, Bundle bundle) {
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            liveCore.pushVideoFrame(i, true, 1920, 864, 0, fArr, j, bundle);
        }
    }

    @Override // X.InterfaceC637870OtK
    public final int sendEffectMsg(int i, int i2, int i3, String str) {
        if (this.LIZ.LJJLIIIIJ) {
            C630130Ogq c630130Ogq = this.LJJIJIIJIL;
            if (c630130Ogq == null) {
                return -1;
            }
            c630130Ogq.sendEffectMsg(i, i2, i3, str);
            return 0;
        }
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ == null) {
            return -1;
        }
        return iFilterManagerLJIIZILJ.sendEffectMsg(i, i2, i3, str);
    }

    @Override // X.InterfaceC637920OtP
    public final int addSeiField(String key, Object obj, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(key, "key");
        LiveCore liveCore = this.LJIIIZ;
        if (liveCore != null) {
            return liveCore.addSeiField(key, obj, i, z, z2);
        }
        return -1;
    }

    @Override // X.InterfaceC639450Ovs
    public final void LJIIIIZZ(int i, int i2, int i3, float[] fArr, long j, Bundle bundle) {
        C628610OeO c628610OeO;
        C629360Ofb c629360Ofb = this.LJJIIJZLJL;
        if (c629360Ofb != null && (c628610OeO = c629360Ofb.LJ) != null) {
            c628610OeO.LJIIIZ(i, i2, i3, fArr, j, bundle);
        }
    }

    @Override // X.InterfaceC637930OtQ
    public final void updateAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2) {
        IFilterManager iFilterManagerLJIIZILJ = LJIIZILJ();
        if (iFilterManagerLJIIZILJ != null) {
            iFilterManagerLJIIZILJ.updateAudioGraphStickerContext(z, z2, z3, z4, f, f2);
        }
    }

    public static void LJJIII(LiveStream4 liveStream4, boolean z, LiveCore liveCore, boolean z2, Client client, int i) {
        String path;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            liveCore = null;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            client = null;
        }
        liveStream4.getClass();
        if (z || z2) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C442650HHg.LIZ().getApplicationContext());
            if ((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null || (path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath()) == null) && (path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C442650HHg.LIZ().getApplicationContext()).getPath()) == null) {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
            StringBuilder sb = new StringBuilder(path);
            String str = File.separator;
            sb.append(str);
            sb.append("audio_metrics");
            sb.append(str);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            try {
                File file = new File(string);
                if (!file.exists()) {
                    file.mkdirs();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(string);
                sb2.append("audio_metrics_v1.3.model");
                File file2 = new File(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("createLiveStream: file.exists(): ");
                sb3.append(file2.exists());
                sb3.append("file size: ");
                sb3.append(file2.length());
                ALogger.d("AudioSamiDiagnosisImpl", StringBuilderCache.release(sb3));
                RxUtilKt.LIZIZ(Observable.fromCallable(new ACallableS397S0100000_10(file2, 9)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS97S1200000_15(string, liveCore, client, 2), 136), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(89), 136)), liveStream4.LJJIII);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pus1.liv39", "injaumet2fi", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("createLiveStream: e: ");
                sb4.append(e);
                ALogger.e("AudioSamiDiagnosisImpl", StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("AudioSamiDiagnosisImpl ");
                sb5.append(e.getMessage());
                String strRelease = StringBuilderCache.release(sb5);
                InterfaceC936960aNf interfaceC936960aNf = (InterfaceC936960aNf) C937400aON.LIZ(InterfaceC936960aNf.class);
                if (interfaceC936960aNf != null) {
                    interfaceC936960aNf.ensureNotReachHere(e, strRelease);
                }
            }
        }
    }
}
