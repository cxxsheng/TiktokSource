package X;

import android.animation.ValueAnimator;
import androidx.core.view.MotionEventCompat;
import com.lynx.smartrefresh.layout.constant.RefreshState;

/* renamed from: X.1EZC, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EZC {
    public final /* synthetic */ C1EZB LIZ;

    public C1EZC(C1EZB c1ezb) {
        this.LIZ = c1ezb;
    }

    public final ValueAnimator LIZ(int i) {
        C1EZB c1ezb = this.LIZ;
        return c1ezb.LJII(i, 0, c1ezb.f, c1ezb.y);
    }

    public final void LIZJ(RefreshState refreshState) {
        switch (C1EZK.LIZ[refreshState.ordinal()]) {
            case 1:
                C1EZB c1ezb = this.LIZ;
                RefreshState refreshState2 = c1ezb.C2;
                RefreshState refreshState3 = RefreshState.None;
                if (refreshState2 != refreshState3 && c1ezb.b == 0) {
                    c1ezb.LJIILJJIL(refreshState3);
                    break;
                } else if (c1ezb.b != 0) {
                    LIZ(0);
                    break;
                }
                break;
            case 2:
                C1EZB c1ezb2 = this.LIZ;
                if (!c1ezb2.C2.isOpening && c1ezb2.LJIIJJI(c1ezb2.A)) {
                    this.LIZ.LJIILJJIL(RefreshState.PullDownToRefresh);
                    break;
                } else {
                    this.LIZ.setViceState(RefreshState.PullDownToRefresh);
                    break;
                }
                break;
            case 3:
                C1EZB c1ezb3 = this.LIZ;
                if (c1ezb3.LJIIJJI(c1ezb3.B)) {
                    C1EZB c1ezb4 = this.LIZ;
                    RefreshState refreshState4 = c1ezb4.C2;
                    if (!refreshState4.isOpening && !refreshState4.isFinishing && (!c1ezb4.S || !c1ezb4.G || !c1ezb4.T)) {
                        c1ezb4.LJIILJJIL(RefreshState.PullUpToLoad);
                        break;
                    }
                }
                this.LIZ.setViceState(RefreshState.PullUpToLoad);
                break;
            case 4:
                C1EZB c1ezb5 = this.LIZ;
                if (!c1ezb5.C2.isOpening && c1ezb5.LJIIJJI(c1ezb5.A)) {
                    this.LIZ.LJIILJJIL(RefreshState.PullDownCanceled);
                    LIZJ(RefreshState.None);
                    break;
                } else {
                    this.LIZ.setViceState(RefreshState.PullDownCanceled);
                    break;
                }
                break;
            case 5:
                C1EZB c1ezb6 = this.LIZ;
                if (c1ezb6.LJIIJJI(c1ezb6.B)) {
                    C1EZB c1ezb7 = this.LIZ;
                    if (!c1ezb7.C2.isOpening && (!c1ezb7.S || !c1ezb7.G || !c1ezb7.T)) {
                        c1ezb7.LJIILJJIL(RefreshState.PullUpCanceled);
                        LIZJ(RefreshState.None);
                        break;
                    }
                }
                this.LIZ.setViceState(RefreshState.PullUpCanceled);
                break;
            case 6:
                C1EZB c1ezb8 = this.LIZ;
                if (!c1ezb8.C2.isOpening && c1ezb8.LJIIJJI(c1ezb8.A)) {
                    this.LIZ.LJIILJJIL(RefreshState.ReleaseToRefresh);
                    break;
                } else {
                    this.LIZ.setViceState(RefreshState.ReleaseToRefresh);
                    break;
                }
                break;
            case 7:
                C1EZB c1ezb9 = this.LIZ;
                if (c1ezb9.LJIIJJI(c1ezb9.B)) {
                    C1EZB c1ezb10 = this.LIZ;
                    RefreshState refreshState5 = c1ezb10.C2;
                    if (!refreshState5.isOpening && !refreshState5.isFinishing && (!c1ezb10.S || !c1ezb10.G || !c1ezb10.T)) {
                        c1ezb10.LJIILJJIL(RefreshState.ReleaseToLoad);
                        break;
                    }
                }
                this.LIZ.setViceState(RefreshState.ReleaseToLoad);
                break;
            case 8:
                C1EZB c1ezb11 = this.LIZ;
                if (!c1ezb11.C2.isOpening && c1ezb11.LJIIJJI(c1ezb11.A)) {
                    this.LIZ.LJIILJJIL(RefreshState.ReleaseToTwoLevel);
                    break;
                } else {
                    this.LIZ.setViceState(RefreshState.ReleaseToTwoLevel);
                    break;
                }
            case 9:
                C1EZB c1ezb12 = this.LIZ;
                if (!c1ezb12.C2.isOpening && c1ezb12.LJIIJJI(c1ezb12.A)) {
                    this.LIZ.LJIILJJIL(RefreshState.RefreshReleased);
                    break;
                } else {
                    this.LIZ.setViceState(RefreshState.RefreshReleased);
                    break;
                }
                break;
            case 10:
                C1EZB c1ezb13 = this.LIZ;
                if (!c1ezb13.C2.isOpening && c1ezb13.LJIIJJI(c1ezb13.B)) {
                    this.LIZ.LJIILJJIL(RefreshState.LoadReleased);
                    break;
                } else {
                    this.LIZ.setViceState(RefreshState.LoadReleased);
                    break;
                }
            case 11:
                this.LIZ.setStateRefreshing(true);
                break;
            case 12:
                this.LIZ.setStateLoading(true);
                break;
            case 13:
                C1EZB c1ezb14 = this.LIZ;
                if (c1ezb14.C2 == RefreshState.Refreshing) {
                    c1ezb14.LJIILJJIL(RefreshState.RefreshFinish);
                    break;
                }
                break;
            case 14:
                C1EZB c1ezb15 = this.LIZ;
                if (c1ezb15.C2 == RefreshState.Loading) {
                    c1ezb15.LJIILJJIL(RefreshState.LoadFinish);
                    break;
                }
                break;
            case 15:
                this.LIZ.LJIILJJIL(RefreshState.TwoLevelReleased);
                break;
            case 16:
                this.LIZ.LJIILJJIL(RefreshState.TwoLevelFinish);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                this.LIZ.LJIILJJIL(RefreshState.TwoLevel);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071 A[PHI: r5
      0x0071: PHI (r5v32 int) = (r5v31 int), (r5v33 int), (r5v34 int) binds: [B:177:0x030c, B:176:0x0309, B:38:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00de A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1EZC LIZIZ(int r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EZC.LIZIZ(int, boolean):X.1EZC");
    }
}
