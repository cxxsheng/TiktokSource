package X;

import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_ENABLE_VIDEO_MOCK_PUSH_STREAM;
import com.bytedance.android.livesdk.config.LIVE_CORE_CAMERA_LOG_LEVEL;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_VE_CAMERA2;
import com.bytedance.android.livesdk.config.PerformanceTestSettingKey;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.CameraResolutionSize;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.capture.IExternalCameraControl;
import com.ss.avframework.livestreamv2.control.IVideoCapturerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.opengl.GlRenderDrawer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ofb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C629360Ofb implements IExternalCameraControl.ExternalCameraListener {
    public final C630610Ohc LIZ;
    public final InterfaceC628910Oes LIZIZ;
    public LiveCore LIZJ;
    public final LiveCore.Builder LIZLLL;
    public C628610OeO LJ;
    public final C628630OeQ LJFF;
    public boolean LJI;
    public List<Pair<Integer, Integer>> LJII;
    public final CopyOnWriteArrayList<InterfaceC629370Ofc> LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // com.ss.avframework.livestreamv2.capture.IExternalCameraControl.ExternalCameraListener
    public final long getAverageExposureTime() {
        C628520OeF c628520OeF;
        C628610OeO c628610OeO = this.LJ;
        if (c628610OeO != null && (c628520OeF = c628610OeO.LJ) != null) {
            return c628520OeF.getAverageExposureTime();
        }
        return 0L;
    }

    @Override // com.ss.avframework.livestreamv2.capture.IExternalCameraControl.ExternalCameraListener
    public final long getAvgFps() {
        C628520OeF c628520OeF;
        C628610OeO c628610OeO = this.LJ;
        if (c628610OeO != null && (c628520OeF = c628610OeO.LJ) != null) {
            return c628520OeF.getAvgFps();
        }
        return 0L;
    }

    @Override // com.ss.avframework.livestreamv2.capture.IExternalCameraControl.ExternalCameraListener
    public final long getISOInfo() {
        C628520OeF c628520OeF;
        C628610OeO c628610OeO = this.LJ;
        if (c628610OeO != null && (c628520OeF = c628610OeO.LJ) != null) {
            return c628520OeF.getISOInfo();
        }
        return 0L;
    }

    @Override // com.ss.avframework.livestreamv2.capture.IExternalCameraControl.ExternalCameraListener
    public final JSONObject getRealCameraStatus() {
        C628520OeF c628520OeF;
        C628610OeO c628610OeO = this.LJ;
        if (c628610OeO != null && (c628520OeF = c628610OeO.LJ) != null) {
            return c628520OeF.getRealCameraStatus();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.capture.IExternalCameraControl.ExternalCameraListener
    public final void stopCamera() {
        IExternalCameraControl.ExternalCameraListener.CC.$default$stopCamera(this);
        C628610OeO c628610OeO = this.LJ;
        if (c628610OeO != null) {
            c628610OeO.LJIILJJIL();
        }
    }

    public final boolean LJ() {
        Pair<Integer, Integer> pair = this.LIZ.LJJJJZI;
        if (pair == null || pair.getFirst().intValue() <= 0) {
            return false;
        }
        return true;
    }

    public final double LIZJ() {
        IVideoCapturerControl videoCapturerControl;
        C628520OeF c628520OeF;
        if (this.LJ != null && !LIVE_ANCHOR_ENABLE_VIDEO_MOCK_PUSH_STREAM.INSTANCE.getValue().booleanValue()) {
            C628610OeO c628610OeO = this.LJ;
            if (c628610OeO == null || (c628520OeF = c628610OeO.LJ) == null) {
                return -1.0d;
            }
            return c628520OeF.getInCaptureRealFps();
        }
        LiveCore liveCore = this.LIZJ;
        if (liveCore == null || (videoCapturerControl = liveCore.getVideoCapturerControl()) == null) {
            return -1.0d;
        }
        return videoCapturerControl.getInCaptureRealFps();
    }

    @Override // com.ss.avframework.livestreamv2.capture.IExternalCameraControl.ExternalCameraListener
    public final void LIZ(JSONObject jSONObject) {
        C628610OeO c628610OeO = this.LJ;
        if (c628610OeO != null) {
            c628610OeO.LJIJ(jSONObject);
        }
    }

    public final void LIZLLL(int i, int i2, List<Pair<Integer, Integer>> list) {
        boolean z;
        this.LJII = list;
        if (LJ()) {
            AnchorVideoResolutionManager.LIZ.getClass();
            List listLJIIIIZZ = AnchorVideoResolutionManager.LJIIIIZZ();
            if (listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                ALogger.i("anchor_resolution", "livecore not have capture resolution");
                if (list != null) {
                    AnchorVideoResolutionManager.LJJI(list);
                }
            }
            Pair pairLJII = AnchorVideoResolutionManager.LJII();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livecore finalResolution is ");
            sb.append(pairLJII);
            ALogger.i("anchor_resolution", StringBuilderCache.release(sb));
            Pair pairLJII2 = AnchorVideoResolutionManager.LJII();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("livecore choose resolution is :");
            sb2.append(pairLJII2);
            ALogger.i("anchor_resolution", StringBuilderCache.release(sb2));
            LiveCore.Builder builder = this.LIZLLL;
            if (builder != null) {
                builder.setVideoCaptureWidth(((Number) pairLJII2.getFirst()).intValue());
            }
            LiveCore.Builder builder2 = this.LIZLLL;
            if (builder2 != null) {
                builder2.setVideoCaptureHeight(((Number) pairLJII2.getSecond()).intValue());
            }
        }
        Iterator<InterfaceC629370Ofc> it = this.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            InterfaceC629370Ofc next = it.next();
            if (next != null) {
                next.onSupportCaptureResolution(i, i2, this.LJII);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.capture.IExternalCameraControl.ExternalCameraListener
    public final void LIZIZ(int i, int i2, int i3, int i4) {
        IExternalCameraControl.ExternalCameraListener.CC.$default$startCamera(this, i, i2, i3, i4);
        C628610OeO c628610OeO = this.LJ;
        if (c628610OeO != null) {
            c628610OeO.LJIILIIL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0OeU] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0Ofg] */
    public C629360Ofb(C630610Ohc config, Handler glHandler, C630670Ohi videoCaptureObserver, LiveCore liveCore, LiveCore.Builder builder) {
        Context applicationContext;
        IExternalCameraControl externalCameraController;
        Integer value;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(glHandler, "glHandler");
        Intrinsics.checkNotNullParameter(videoCaptureObserver, "videoCaptureObserver");
        this.LIZ = config;
        this.LIZIZ = videoCaptureObserver;
        this.LIZJ = liveCore;
        this.LIZLLL = builder;
        this.LJIIIIZZ = new CopyOnWriteArrayList<>();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(96));
        this.LJIIIZ = lazy;
        if (config.LJJLI && this.LIZJ != null) {
            C628630OeQ c628630OeQ = new C628630OeQ();
            Integer value2 = LIVE_CORE_CAMERA_LOG_LEVEL.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            c628630OeQ.LIZLLL().LJIJI = value2.intValue();
            Context context = config.LIZ;
            if (context != null) {
                applicationContext = context.getApplicationContext();
            } else {
                applicationContext = null;
            }
            c628630OeQ.LIZIZ = applicationContext;
            int i = config.LJI;
            C628620OeP c628620OeP = c628630OeQ.LIZ.LIZIZ;
            c628620OeP.LJIIIZ = i;
            c628630OeQ.LIZLLL = config.LJIIJ;
            c628630OeQ.LJ = config.LJIIJJI;
            c628620OeP.LJIILJJIL = config.LJIIL;
            c628630OeQ.LIZLLL().LIZ = config.LJIL;
            Boolean value3 = LIVE_ENABLE_VE_CAMERA2.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            c628630OeQ.LIZLLL().LJII = value3.booleanValue();
            c628630OeQ.LIZ.LIZIZ.LJIIL = config.LJJJJJ;
            c628630OeQ.LIZLLL().LIZIZ = config.LJIIIIZZ;
            c628630OeQ.LIZLLL().LIZJ = config.LJIIIZ;
            if (LJ()) {
                C628620OeP c628620OeP2 = c628630OeQ.LIZ.LIZIZ;
                c628620OeP2.LJIILJJIL = 1;
                c628620OeP2.LJIILIIL = 1;
            }
            c628630OeQ.LIZLLL().LJJIIZI = config.LJJJI;
            c628630OeQ.LJI(config.LJJIJ);
            int i2 = config.LJII;
            if (i2 > 0) {
                c628630OeQ.LIZLLL().LIZLLL = i2;
            }
            PerformanceTestSettingKey<C625700OZh> performanceTestSettingKey = PerformanceTestSettings.TEST_STREAM_CONFIG;
            if (performanceTestSettingKey.getValue() != null && performanceTestSettingKey.getValue().LIZ) {
                c628630OeQ.LJI(performanceTestSettingKey.getValue().LIZ());
            }
            if (LJ()) {
                int i3 = c628630OeQ.LIZLLL;
                C628620OeP c628620OeP3 = c628630OeQ.LIZ.LIZIZ;
                c628620OeP3.LJIIJ = i3;
                c628620OeP3.LJIIJJI = c628630OeQ.LJ;
            }
            if (C629380Ofd.LIZ && ((value = C629400Off.LIZ.getValue()) == null || value.intValue() != 0)) {
                c628630OeQ.LIZLLL().LJIIIZ = true;
            }
            c628630OeQ.LJI = config.LJJL;
            Boolean value4 = C629390Ofe.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            c628630OeQ.LJFF = value4.booleanValue();
            this.LJFF = c628630OeQ;
            final LiveCore liveCore2 = this.LIZJ;
            Intrinsics.checkNotNull(liveCore2);
            this.LJ = new C628610OeO(videoCaptureObserver, c628630OeQ, new InterfaceC628800Oeh(liveCore2) { // from class: X.0Ofg
                public final LiveCore LIZ;

                /* JADX WARN: Type inference failed for: r0v0, types: [X.0Oez] */
                @Override // X.InterfaceC628800Oeh
                public final C628980Oez LIZIZ() {
                    return new InterfaceC629290OfU() { // from class: X.0Oez
                        public final GlRenderDrawer LIZ = new GlRenderDrawer();

                        @Override // X.InterfaceC629290OfU
                        public final void release() {
                            this.LIZ.release();
                        }

                        @Override // X.InterfaceC629290OfU
                        public final boolean LIZ(int i4, int i5, int i6) {
                            return this.LIZ.drawOes(i4, null, null, 0, 0, i5, i6);
                        }
                    };
                }

                {
                    Intrinsics.checkNotNullParameter(liveCore2, "liveCore");
                    this.LIZ = liveCore2;
                }

                @Override // X.InterfaceC628800Oeh
                public final void report(Map map) {
                    Intrinsics.checkNotNullParameter(map, "map");
                    C2359291HGy.LIZLLL().sendLogAsync("livesdk_cap_fps_degrade", map, Room.class);
                }

                @Override // X.InterfaceC628800Oeh
                public final void pushVideoFrame(int i4, boolean z, int i5, int i6, int i7, float[] fArr, long j, Bundle bundle) {
                    this.LIZ.pushVideoFrame(i4, z, i5, i6, i7, fArr, j, bundle);
                }

                @Override // X.InterfaceC628800Oeh
                public final void LIZ(int i4, boolean z, int i5, int i6, int i7, float[] fArr, long j, Bundle bundle, Map<String, ? extends Object> extra) {
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    this.LIZ.pushVideoFrame(i4, z, i5, i6, i7, fArr, j, bundle, extra);
                }
            }, glHandler);
            LiveCore liveCore3 = this.LIZJ;
            if (liveCore3 != null && (externalCameraController = liveCore3.getExternalCameraController()) != null) {
                externalCameraController.registerControl(this);
            }
        }
        C628610OeO c628610OeO = this.LJ;
        if (c628610OeO != 0) {
            c628610OeO.LJIIJ(new InterfaceC629110OfC() { // from class: X.0OeU
                @Override // X.InterfaceC629110OfC
                public final void onSupportCaptureResolution(int i4, int i5, List<? extends C629270OfS> list) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (C629270OfS c629270OfS : list) {
                        arrayList.add(new Pair(Integer.valueOf(c629270OfS.LIZ), Integer.valueOf(c629270OfS.LIZIZ)));
                    }
                    this.LIZ.LIZLLL(i4, i5, arrayList);
                }
            });
        } else {
            LiveCore liveCore4 = this.LIZJ;
            if (liveCore4 != null) {
                liveCore4.registerCameraResolutionListener(new ILiveStream.CameraResolutionListener() { // from class: X.0Oe0
                    @Override // com.ss.avframework.livestreamv2.ILiveStream.CameraResolutionListener
                    public final void onSupportCaptureResolution(int i4, int i5, List<CameraResolutionSize> list) {
                        ArrayList arrayList;
                        if (list != null) {
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            for (CameraResolutionSize cameraResolutionSize : list) {
                                arrayList.add(new Pair(Integer.valueOf(cameraResolutionSize.width), Integer.valueOf(cameraResolutionSize.height)));
                            }
                        } else {
                            arrayList = null;
                        }
                        this.LIZ.LIZLLL(i4, i5, arrayList);
                    }
                });
            }
        }
        ((CompositeDisposable) lazy.getValue()).add(RxBus.LIZJ().LIZIZ(C629350Ofa.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 313), 138), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(90), 138)));
    }
}
