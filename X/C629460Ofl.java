package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.cameraalgorithm.TEOneKeyProcessParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ofl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C629460Ofl extends AbstractC629520Ofr {
    public final C1767280vyt LIZLLL;
    public final Handler LJ;
    public final CountDownLatch LJFF;
    public final JSONObject LJI;

    @Override // X.AbstractC629520Ofr
    public final JSONObject LIZIZ() {
        return this.LJI;
    }

    @Override // X.AbstractC629520Ofr
    public final void LIZLLL() {
        this.LJ.post(new Runnable() { // from class: X.0Ofo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ALogger.i(this.a.LIZIZ, "stop LiveOneKeyProcess");
                this.a.LIZLLL.getClass();
                C1767280vyt.LJII(2);
                this.a.LIZLLL.getClass();
                C1767280vyt.LJII(256);
                C629460Ofl c629460Ofl = this.a;
                InterfaceC629540Oft interfaceC629540Oft = c629460Ofl.LIZJ;
                if (interfaceC629540Oft != null) {
                    interfaceC629540Oft.onStopped(c629460Ofl.LIZ);
                }
            }
        });
    }

    @Override // X.AbstractC629520Ofr
    public final boolean LIZ(AbstractC629150OfG param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return param instanceof C629440Ofj;
    }

    @Override // X.AbstractC629520Ofr
    public final void LIZJ(final AbstractC629150OfG param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LJ.post(new Runnable() { // from class: X.0Ofk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ALogger.i(this.a.LIZIZ, "startLiveOneKeyProcess");
                final int[] iArr = new int[1];
                final C629460Ofl c629460Ofl = this.a;
                c629460Ofl.LIZLLL.LJ(new InterfaceC629670Og6() { // from class: X.0Ofq
                    @Override // X.InterfaceC629670Og6
                    public final void getCurrentISO(int i) {
                        iArr[0] = i;
                        String str = c629460Ofl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("get iso ");
                        sb.append(i);
                        ALogger.e(str, StringBuilderCache.release(sb));
                        c629460Ofl.LJFF.countDown();
                    }
                });
                final int[][] iArr2 = {new int[2]};
                final C629460Ofl c629460Ofl2 = this.a;
                C1767280vyt c1767280vyt = c629460Ofl2.LIZLLL;
                InterfaceC629560Ofv interfaceC629560Ofv = new InterfaceC629560Ofv() { // from class: X.0Ofs
                    @Override // X.InterfaceC629560Ofv
                    public final void getISORange(int[] isoRange) {
                        Intrinsics.checkNotNullParameter(isoRange, "isoRange");
                        iArr2[0] = isoRange;
                        c629460Ofl2.LJFF.countDown();
                    }
                };
                c1767280vyt.getClass();
                TECameraServer.INSTANCE.getISORange(c1767280vyt, interfaceC629560Ofv);
                try {
                    this.a.LJFF.await(1000L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.vid.ve.CameraAlgorithm$OneKeyProcess$start$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                AbstractC629150OfG abstractC629150OfG = param;
                Intrinsics.checkNotNull(abstractC629150OfG, "null cannot be cast to non-null type com.bytedance.android.live.videocapture.ve.LiveAlgorithmParam.OneKeyProcess");
                C629440Ofj c629440Ofj = (C629440Ofj) abstractC629150OfG;
                c629440Ofj.LJIIJ = RangesKt___RangesKt.coerceAtLeast(Math.max(iArr[0], 0), 0);
                int[] iArr3 = iArr2[0];
                c629440Ofj.LJIIJJI = RangesKt___RangesKt.coerceAtLeast(Math.max(iArr3[0], iArr3[1]), 0);
                int[] iArr4 = iArr2[0];
                c629440Ofj.LJIIL = RangesKt___RangesKt.coerceAtLeast(Math.min(iArr4[0], iArr4[1]), 0);
                TEOneKeyProcessParams oneKeyParam = c629440Ofj.LIZ();
                C629460Ofl c629460Ofl3 = this.a;
                c629460Ofl3.getClass();
                Intrinsics.checkNotNullParameter(oneKeyParam, "oneKeyParam");
                c629460Ofl3.LJI.put("enableHDR", oneKeyParam.enableHDR);
                c629460Ofl3.LJI.put("enableDenoise", oneKeyParam.enableDenoise);
                c629460Ofl3.LJI.put("enableAfs", oneKeyParam.enableAfs);
                c629460Ofl3.LJI.put("enableHdrV2", oneKeyParam.enableHdrV2);
                c629460Ofl3.LJI.put("enableAsyncProcess", oneKeyParam.enableAsyncProcess);
                c629460Ofl3.LJI.put("enableDayScene", oneKeyParam.enableDayScene);
                c629460Ofl3.LJI.put("isFirstFrame", oneKeyParam.isFirstFrame);
                c629460Ofl3.LJI.put("enableAlgoConfig", oneKeyParam.enableAlgoConfig);
                c629460Ofl3.LJI.put("cvdetectFrames", oneKeyParam.cvdetectFrames);
                c629460Ofl3.LJI.put("iso", oneKeyParam.iso);
                c629460Ofl3.LJI.put("maxIso", oneKeyParam.maxIso);
                c629460Ofl3.LJI.put("minIso", oneKeyParam.minIso);
                c629460Ofl3.LJI.put("algParams", oneKeyParam.algParams);
                this.a.LIZLLL.getClass();
                C1767280vyt.LIZ(oneKeyParam);
                this.a.LIZLLL.getClass();
                TECameraServer.INSTANCE.updateCameraAlgorithmParam(oneKeyParam);
                C629460Ofl c629460Ofl4 = this.a;
                InterfaceC629540Oft interfaceC629540Oft = c629460Ofl4.LIZJ;
                if (interfaceC629540Oft != null) {
                    interfaceC629540Oft.onStarted(c629460Ofl4.LIZ);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C629460Ofl(C1767280vyt capture, Handler handler, InterfaceC629540Oft observer) {
        super(2, "LiveOneKeyProcess", observer);
        Intrinsics.checkNotNullParameter(capture, "capture");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL = capture;
        this.LJ = handler;
        this.LJFF = new CountDownLatch(2);
        this.LJI = new JSONObject();
    }
}
