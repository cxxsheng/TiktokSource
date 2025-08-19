package X;

import com.airbnb.lottie.LottieTask;
import com.ss.android.ugc.aweme.experiment.LottieAsyncDrawSizeOpt;
import com.ss.android.ugc.aweme.experiment.LottieFixAnr;
import com.ss.android.ugc.aweme.experiment.LottieFixAssetAndGC;
import com.ss.android.ugc.aweme.experiment.LottieFixAsyncDrawCrash;
import com.ss.android.ugc.aweme.experiment.LottieInfoReportSwitch;
import com.ss.android.ugc.aweme.legoImp.task.InitLottieOptTask;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;

/* renamed from: X.1HgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2368321HgZ implements InterfaceC2368611Hh2 {
    public static final C2368321HgZ LIZ = new C2368321HgZ();

    @Override // X.InterfaceC2368611Hh2
    public final void LIZ() {
        int i;
        boolean z = false;
        C2368421Hgj.LIZ = false;
        C2368341Hgb.LIZ = InitLottieOptTask.b;
        if (LottieInfoReportSwitch.LIZ() > 0.0d) {
            C19912412op c19912412op = InitLottieOptTask.c;
            if (c19912412op != null) {
                z = true;
            }
            C2367691HfY.LJI = z;
            C2368341Hgb.LIZLLL = c19912412op;
        }
        C2368341Hgb.LIZIZ = InitLottieOptTask.d;
        boolean z2 = C2368401Hgh.LIZ;
        if (z2) {
            C2368521Hgt c2368521Hgt = new C2368521Hgt();
            C2368311HgY c2368311HgY = c2368521Hgt.LIZ;
            c2368311HgY.LIZ = z2;
            c2368311HgY.LIZIZ = C2368401Hgh.LIZIZ;
            c2368311HgY.LIZJ = C2368401Hgh.LIZJ;
            c2368311HgY.LIZLLL = C2368401Hgh.LIZLLL;
            c2368311HgY.LJ = C2368401Hgh.LJ;
            c2368311HgY.LJIIIZ = C2368401Hgh.LJFF;
            boolean z3 = C2368401Hgh.LJI;
            c2368311HgY.LJFF = z3;
            c2368311HgY.LJI = C2368401Hgh.LJII;
            c2368311HgY.LJII = C2368401Hgh.LJIIIIZZ;
            c2368311HgY.LJIIIIZZ = C2368401Hgh.LJIIIZ;
            c2368311HgY.LJIIJJI = C2368401Hgh.LJIIJ;
            c2368521Hgt.LIZ.LJIJ = ((Number) LottieAsyncDrawSizeOpt.LIZ.getValue()).intValue();
            boolean zBooleanValue = ((Boolean) LottieFixAnr.LIZ.getValue()).booleanValue();
            C2368311HgY c2368311HgY2 = c2368521Hgt.LIZ;
            c2368311HgY2.LJIILIIL = zBooleanValue;
            c2368311HgY2.LJIILJJIL = C195200iJ.LIZ;
            c2368521Hgt.LIZ.LJIILL = ((Boolean) LottieFixAsyncDrawCrash.LIZ.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) LottieFixAssetAndGC.LIZ.getValue()).booleanValue();
            C2368311HgY c2368311HgY3 = c2368521Hgt.LIZ;
            c2368311HgY3.LJIIL = zBooleanValue2;
            if (z3) {
                LottieTask.EXECUTOR = ThreadPoolHelper.getIOExecutor();
            }
            C2368311HgY c2368311HgY4 = C2368421Hgj.LIZJ;
            if (!c2368311HgY3.LIZ) {
                c2368311HgY3 = C2368421Hgj.LIZIZ;
            }
            c2368311HgY4.LIZ = c2368311HgY3.LIZ;
            c2368311HgY4.LIZIZ = c2368311HgY3.LIZIZ;
            c2368311HgY4.LIZJ = c2368311HgY3.LIZJ;
            c2368311HgY4.LIZLLL = c2368311HgY3.LIZLLL;
            c2368311HgY4.LJ = c2368311HgY3.LJ;
            c2368311HgY4.LJFF = c2368311HgY3.LJFF;
            c2368311HgY4.LJI = c2368311HgY3.LJI;
            c2368311HgY4.LJII = c2368311HgY3.LJII;
            c2368311HgY4.LJIIIIZZ = c2368311HgY3.LJIIIIZZ;
            c2368311HgY4.LJIIIZ = c2368311HgY3.LJIIIZ;
            c2368311HgY4.LJIIJ = c2368311HgY3.LJIIJ;
            c2368311HgY4.LJIIJJI = c2368311HgY3.LJIIJJI;
            c2368311HgY4.LJIIL = c2368311HgY3.LJIIL;
            c2368311HgY4.LJIILIIL = c2368311HgY3.LJIILIIL;
            c2368311HgY4.LJIILJJIL = c2368311HgY3.LJIILJJIL;
            c2368311HgY4.LJIILL = c2368311HgY3.LJIILL;
            boolean z4 = c2368311HgY3.LJIILLIIL;
            c2368311HgY4.LJIILLIIL = z4;
            int i2 = c2368311HgY3.LJIIZILJ;
            c2368311HgY4.LJIIZILJ = i2;
            c2368311HgY4.LJIJ = c2368311HgY3.LJIJ;
            C2367691HfY.LIZ = z4;
            C2367691HfY.LIZIZ = Math.max(i2, 1);
            int i3 = c2368311HgY4.LJIJ;
            C2367691HfY.LIZJ = i3;
            if (i3 > 0) {
                i = (int) (i3 / 1.5d);
            } else {
                i = -1;
            }
            C2367691HfY.LIZLLL = i;
            C2368341Hgb.LIZJ = InitLottieOptTask.e;
        }
    }
}
