package X;

import android.animation.ValueAnimator;
import androidx.core.view.MotionEventCompat;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;

/* renamed from: X.1EZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2287631EZi implements InterfaceC617980O5p {
    public final /* synthetic */ SmartRefreshLayout LIZ;

    public C2287631EZi(SmartRefreshLayout smartRefreshLayout) {
        this.LIZ = smartRefreshLayout;
    }

    public final ValueAnimator LIZ(int i) {
        SmartRefreshLayout smartRefreshLayout = this.LIZ;
        return smartRefreshLayout.LJIIIZ(i, 0, smartRefreshLayout.f, smartRefreshLayout.y);
    }

    public final void LIZJ(RefreshState refreshState) {
        switch (C2287731EZs.LIZ[refreshState.ordinal()]) {
            case 1:
                SmartRefreshLayout smartRefreshLayout = this.LIZ;
                RefreshState refreshState2 = smartRefreshLayout.C2;
                RefreshState refreshState3 = RefreshState.None;
                if (refreshState2 != refreshState3 && smartRefreshLayout.b == 0) {
                    smartRefreshLayout.LJIJJ(refreshState3);
                    break;
                } else if (smartRefreshLayout.b != 0) {
                    LIZ(0);
                    break;
                }
                break;
            case 2:
                SmartRefreshLayout smartRefreshLayout2 = this.LIZ;
                if (!smartRefreshLayout2.C2.isOpening && smartRefreshLayout2.LJIIZILJ(smartRefreshLayout2.A)) {
                    this.LIZ.LJIJJ(RefreshState.PullDownToRefresh);
                    break;
                } else {
                    this.LIZ.setViceState(RefreshState.PullDownToRefresh);
                    break;
                }
                break;
            case 3:
                SmartRefreshLayout smartRefreshLayout3 = this.LIZ;
                if (smartRefreshLayout3.LJIIZILJ(smartRefreshLayout3.B)) {
                    SmartRefreshLayout smartRefreshLayout4 = this.LIZ;
                    RefreshState refreshState4 = smartRefreshLayout4.C2;
                    if (!refreshState4.isOpening && !refreshState4.isFinishing && (!smartRefreshLayout4.S || !smartRefreshLayout4.G || !smartRefreshLayout4.T)) {
                        smartRefreshLayout4.LJIJJ(RefreshState.PullUpToLoad);
                        break;
                    }
                }
                this.LIZ.setViceState(RefreshState.PullUpToLoad);
                break;
            case 4:
                SmartRefreshLayout smartRefreshLayout5 = this.LIZ;
                if (!smartRefreshLayout5.C2.isOpening && smartRefreshLayout5.LJIIZILJ(smartRefreshLayout5.A)) {
                    this.LIZ.LJIJJ(RefreshState.PullDownCanceled);
                    LIZJ(RefreshState.None);
                    break;
                } else {
                    this.LIZ.setViceState(RefreshState.PullDownCanceled);
                    break;
                }
                break;
            case 5:
                SmartRefreshLayout smartRefreshLayout6 = this.LIZ;
                if (smartRefreshLayout6.LJIIZILJ(smartRefreshLayout6.B)) {
                    SmartRefreshLayout smartRefreshLayout7 = this.LIZ;
                    if (!smartRefreshLayout7.C2.isOpening && (!smartRefreshLayout7.S || !smartRefreshLayout7.G || !smartRefreshLayout7.T)) {
                        smartRefreshLayout7.LJIJJ(RefreshState.PullUpCanceled);
                        LIZJ(RefreshState.None);
                        break;
                    }
                }
                this.LIZ.setViceState(RefreshState.PullUpCanceled);
                break;
            case 6:
                SmartRefreshLayout smartRefreshLayout8 = this.LIZ;
                if (!smartRefreshLayout8.C2.isOpening && smartRefreshLayout8.LJIIZILJ(smartRefreshLayout8.A)) {
                    this.LIZ.LJIJJ(RefreshState.ReleaseToRefresh);
                    break;
                } else {
                    this.LIZ.setViceState(RefreshState.ReleaseToRefresh);
                    break;
                }
                break;
            case 7:
                SmartRefreshLayout smartRefreshLayout9 = this.LIZ;
                if (smartRefreshLayout9.LJIIZILJ(smartRefreshLayout9.B)) {
                    SmartRefreshLayout smartRefreshLayout10 = this.LIZ;
                    RefreshState refreshState5 = smartRefreshLayout10.C2;
                    if (!refreshState5.isOpening && !refreshState5.isFinishing && (!smartRefreshLayout10.S || !smartRefreshLayout10.G || !smartRefreshLayout10.T)) {
                        smartRefreshLayout10.LJIJJ(RefreshState.ReleaseToLoad);
                        break;
                    }
                }
                this.LIZ.setViceState(RefreshState.ReleaseToLoad);
                break;
            case 8:
                SmartRefreshLayout smartRefreshLayout11 = this.LIZ;
                if (!smartRefreshLayout11.C2.isOpening && smartRefreshLayout11.LJIIZILJ(smartRefreshLayout11.A)) {
                    this.LIZ.LJIJJ(RefreshState.ReleaseToTwoLevel);
                    break;
                } else {
                    this.LIZ.setViceState(RefreshState.ReleaseToTwoLevel);
                    break;
                }
            case 9:
                SmartRefreshLayout smartRefreshLayout12 = this.LIZ;
                if (!smartRefreshLayout12.C2.isOpening && smartRefreshLayout12.LJIIZILJ(smartRefreshLayout12.A)) {
                    this.LIZ.LJIJJ(RefreshState.RefreshReleased);
                    break;
                } else {
                    this.LIZ.setViceState(RefreshState.RefreshReleased);
                    break;
                }
                break;
            case 10:
                SmartRefreshLayout smartRefreshLayout13 = this.LIZ;
                if (!smartRefreshLayout13.C2.isOpening && smartRefreshLayout13.LJIIZILJ(smartRefreshLayout13.B)) {
                    this.LIZ.LJIJJ(RefreshState.LoadReleased);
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
                SmartRefreshLayout smartRefreshLayout14 = this.LIZ;
                if (smartRefreshLayout14.C2 == RefreshState.Refreshing) {
                    smartRefreshLayout14.LJIJJ(RefreshState.RefreshFinish);
                    break;
                }
                break;
            case 14:
                SmartRefreshLayout smartRefreshLayout15 = this.LIZ;
                if (smartRefreshLayout15.C2 == RefreshState.Loading) {
                    smartRefreshLayout15.LJIJJ(RefreshState.LoadFinish);
                    break;
                }
                break;
            case 15:
                this.LIZ.LJIJJ(RefreshState.TwoLevelReleased);
                break;
            case 16:
                this.LIZ.LJIJJ(RefreshState.TwoLevelFinish);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                this.LIZ.LJIJJ(RefreshState.TwoLevel);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075 A[PHI: r6
      0x0075: PHI (r6v13 int) = (r6v12 int), (r6v14 int), (r6v15 int) binds: [B:177:0x031e, B:176:0x031b, B:38:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e2 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2287631EZi LIZIZ(int r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2287631EZi.LIZIZ(int, boolean):X.1EZi");
    }
}
