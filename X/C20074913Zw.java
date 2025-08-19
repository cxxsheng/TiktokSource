package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.simreporter.callback.UpdateCallback;
import com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.StartFailed;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.13Zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20074913Zw implements IPlayerEventReporter {
    public UpdateCallback LIZ;

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIILIIL() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void init() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void release() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LIZIZ(UpdateCallback updateCallback) {
        this.LIZ = updateCallback;
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIILJJIL(C20075513a2 vps) throws JSONException {
        Intrinsics.checkNotNullParameter(vps, "vps");
        C20090413cR c20090413cR = new C20090413cR(0);
        c20090413cR.LIZ.LIZ = this.LIZ;
        final C20074813Zv c20074813Zv = c20090413cR.LIZ;
        c20074813Zv.LIZIZ = vps;
        if (C13ZA.LIZ() && C20059413Tx.LJI() == null) {
            throw new RuntimeException("SimContext.getSpecifiedExecutor() is null !");
        }
        if (PlayerSettingCenter.INSTANCE.getEnableHandleTrackingUsingThreadOnce()) {
            c20074813Zv.LIZIZ();
            return;
        }
        ExecutorService executorServiceLJI = C20059413Tx.LJI();
        if (executorServiceLJI == null) {
            return;
        }
        executorServiceLJI.execute(new Runnable() { // from class: X.13cA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                c20074813Zv.LIZIZ();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJ(C20082313b8 vpfi, VideoInfo videoInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(vpfi, "vpfi");
        C20090613cT c20090613cT = new C20090613cT(0);
        c20090613cT.LIZ.getClass();
        final C20075713a4 c20075713a4 = c20090613cT.LIZ;
        c20075713a4.LIZ = vpfi;
        if (C13ZA.LIZ() && C20059413Tx.LJI() == null) {
            throw new RuntimeException("SimContext.getSpecifiedExecutor() is null !");
        }
        if (PlayerSettingCenter.INSTANCE.getEnableHandleTrackingUsingThreadOnce()) {
            c20075713a4.LIZ();
            return;
        }
        ExecutorService executorServiceLJI = C20059413Tx.LJI();
        if (executorServiceLJI == null) {
            return;
        }
        executorServiceLJI.execute(new Runnable() { // from class: X.13cC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                c20075713a4.LIZ();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJI(C20074413Zr vpi, VideoInfo vi) throws JSONException {
        Intrinsics.checkNotNullParameter(vpi, "vpi");
        Intrinsics.checkNotNullParameter(vi, "vi");
        C20090213cP c20090213cP = new C20090213cP(0);
        c20090213cP.LIZ.LIZ = vi;
        final C13ZZ c13zz = c20090213cP.LIZ;
        c13zz.LIZIZ = vpi;
        if (C13ZA.LIZ() && C20059413Tx.LJI() == null) {
            throw new RuntimeException("SimContext.getSpecifiedExecutor() is null !");
        }
        if (PlayerSettingCenter.INSTANCE.getEnableHandleTrackingUsingThreadOnce()) {
            c13zz.LIZIZ();
            return;
        }
        ExecutorService executorServiceLJI = C20059413Tx.LJI();
        if (executorServiceLJI == null) {
            return;
        }
        executorServiceLJI.execute(new Runnable() { // from class: X.13c8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                c13zz.LIZIZ();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIIIIZZ(C13Z5 vff, VideoInfo videoInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(vff, "vff");
        C13ZC c13zc = new C13ZC(0);
        C13Z6 c13z6 = c13zc.LIZ;
        c13z6.LIZ = videoInfo;
        c13z6.LIZIZ = this.LIZ;
        final C13Z6 c13z62 = c13zc.LIZ;
        c13z62.LIZJ = vff;
        if (C13ZA.LIZ() && C20059413Tx.LJI() == null) {
            throw new RuntimeException("SimContext.getSpecifiedExecutor() is null !");
        }
        if (PlayerSettingCenter.INSTANCE.getEnableHandleTrackingUsingThreadOnce()) {
            c13z62.LIZIZ();
            return;
        }
        ExecutorService executorServiceLJI = C20059413Tx.LJI();
        if (executorServiceLJI == null) {
            return;
        }
        executorServiceLJI.execute(new Runnable() { // from class: X.13ZE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                c13z62.LIZIZ();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIIL(C20082213b7 vpfi, VideoInfo videoInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(vpfi, "vpfi");
        C20090313cQ c20090313cQ = new C20090313cQ(0);
        c20090313cQ.LIZ.getClass();
        final C20075613a3 c20075613a3 = c20090313cQ.LIZ;
        c20075613a3.LIZ = vpfi;
        if (C13ZA.LIZ() && C20059413Tx.LJI() == null) {
            throw new RuntimeException("SimContext.getSpecifiedExecutor() is null !");
        }
        if (PlayerSettingCenter.INSTANCE.getEnableHandleTrackingUsingThreadOnce()) {
            c20075613a3.LIZ();
            return;
        }
        ExecutorService executorServiceLJI = C20059413Tx.LJI();
        if (executorServiceLJI == null) {
            return;
        }
        executorServiceLJI.execute(new Runnable() { // from class: X.13c9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                c20075613a3.LIZ();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIIIZ(int i, VideoInfo videoInfo, C20099813dx vri) throws JSONException {
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        Intrinsics.checkNotNullParameter(vri, "vri");
        C20090713cU c20090713cU = new C20090713cU(0);
        UpdateCallback updateCallback = this.LIZ;
        C20075013Zx c20075013Zx = c20090713cU.LIZ;
        c20075013Zx.LIZIZ = updateCallback;
        c20075013Zx.LIZ = i;
        c20075013Zx.LIZJ = videoInfo;
        final C20075013Zx c20075013Zx2 = c20090713cU.LIZ;
        c20075013Zx2.LIZLLL = vri;
        if (C13ZA.LIZ() && C20059413Tx.LJI() == null) {
            throw new RuntimeException("SimContext.getSpecifiedExecutor() is null !");
        }
        if (PlayerSettingCenter.INSTANCE.getEnableHandleTrackingUsingThreadOnce()) {
            c20075013Zx2.LIZIZ();
            return;
        }
        ExecutorService executorServiceLJI = C20059413Tx.LJI();
        if (executorServiceLJI == null) {
            return;
        }
        executorServiceLJI.execute(new Runnable() { // from class: X.13cD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                c20075013Zx2.LIZIZ();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIIJ(String str, VideoInfo vi, C13ZX vpsi) throws JSONException {
        int i;
        String str2;
        Intrinsics.checkNotNullParameter(vi, "vi");
        Intrinsics.checkNotNullParameter(vpsi, "vpsi");
        if (vpsi.LIZ == 0) {
            SimRadar.analyzer().getClass();
            C13XM.LIZIZ("SF-Unsorted");
            if (str == null) {
                str2 = "id-null";
            } else {
                str2 = str;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(':');
            sb.append(vpsi);
            SimRadar.warnScan("BytedancePlayerReportImpl", "reportVideoStop", new StartFailed(StringBuilderCache.release(sb)));
        }
        SimRadar.analyzer().getClass();
        C13Y1 c13y1LIZ = C13XM.LIZ(str);
        if (c13y1LIZ != null) {
            c13y1LIZ.LIZJ();
        }
        SimRadar.analyzer().getClass();
        C13Y1 c13y1LIZ2 = C13XM.LIZ(str);
        if (c13y1LIZ2 != null) {
            i = c13y1LIZ2.LIZJ;
        } else {
            i = -1;
        }
        vpsi.LIZ(Integer.valueOf(i), "sim_error_type");
        C20090513cS c20090513cS = new C20090513cS(0);
        c20090513cS.LIZ.LIZ = vi;
        final C13ZY c13zy = c20090513cS.LIZ;
        c13zy.LIZIZ = vpsi;
        if (C13ZA.LIZ() && C20059413Tx.LJI() == null) {
            throw new RuntimeException("SimContext.getSpecifiedExecutor() is null !");
        }
        if (PlayerSettingCenter.INSTANCE.getEnableHandleTrackingUsingThreadOnce()) {
            c13zy.LIZIZ();
            return;
        }
        ExecutorService executorServiceLJI = C20059413Tx.LJI();
        if (executorServiceLJI == null) {
            return;
        }
        executorServiceLJI.execute(new Runnable() { // from class: X.13cB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                c13zy.LIZIZ();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIILL(VideoInfo vi, C20074313Zq vbi, long j, String endType, boolean z) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(vi, "vi");
        Intrinsics.checkNotNullParameter(vbi, "vbi");
        Intrinsics.checkNotNullParameter(endType, "endType");
        if (z) {
            str = "B-Net";
        } else {
            str = "B-Normal";
        }
        C13XM c13xmAnalyzer = SimRadar.analyzer();
        vi.getAid();
        c13xmAnalyzer.getClass();
        C13XM.LIZIZ(str);
        SimRadar.warnScan("BytedancePlayerReportImpl", "reportBlock", vbi.toString());
        C20090113cO c20090113cO = new C20090113cO(0);
        C20073513Zi c20073513Zi = c20090113cO.LIZ;
        c20073513Zi.LIZIZ = endType;
        c20073513Zi.LIZ = j;
        c20073513Zi.LIZJ = z;
        c20073513Zi.LJ = vi;
        c20073513Zi.LIZLLL = this.LIZ;
        final C20073513Zi c20073513Zi2 = c20090113cO.LIZ;
        c20073513Zi2.LJFF = vbi;
        if (C13ZA.LIZ() && C20059413Tx.LJI() == null) {
            throw new RuntimeException("SimContext.getSpecifiedExecutor() is null !");
        }
        if (PlayerSettingCenter.INSTANCE.getEnableHandleTrackingUsingThreadOnce()) {
            c20073513Zi2.LIZ();
            return;
        }
        ExecutorService executorServiceLJI = C20059413Tx.LJI();
        if (executorServiceLJI == null) {
            return;
        }
        executorServiceLJI.execute(new Runnable() { // from class: X.13c7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                c20073513Zi2.LIZ();
            }
        });
    }
}
