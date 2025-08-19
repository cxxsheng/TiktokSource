package X;

import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0Q3R, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q3R {
    public static final int LIZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c53) - UtilityKotlinExtentionsKt.LJIIJ(21);
    public static final int LIZIZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c55) - UtilityKotlinExtentionsKt.LJIIJ(21);
    public static final int LIZJ = (C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070df4) + C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070df1)) + C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070e1b);
    public static final int LIZLLL = UtilityKotlinExtentionsKt.LJIIJ(140);
    public static final int LJ = UtilityKotlinExtentionsKt.LJIIJ(400);

    public static final int LIZIZ() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        int iIntValue;
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        int iLIZ = 0;
        if (c1593530rSeLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1593530rSeLIZ.f.LIZ(c1593530rSeLIZ, C1593530rSe.B[4])) != null && (iIntValue = ((Number) interfaceC1162304Zu.getValue()).intValue()) > 0) {
            return iIntValue;
        }
        int iLIZJ = (int) (C1621630sBy.LIZJ(140.0f) + (((C1621630sBy.LJJI() * 8.0f) / 27.0f) * 3) + (C1621630sBy.LIZJ(2.0f) * 2));
        if (FoldScreenUtils.LJFF() && FoldScreenUtils.LIZ() == 0 && C1503405np.LIZJ() && !C1503405np.LIZJ) {
            iLIZ = C1503405np.LIZ(C1621630sBy.LJI());
        }
        return iLIZJ + iLIZ;
    }

    public static final int LIZ(boolean z) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        if (z) {
            C1593530rSe.A.getClass();
            C1593530rSe c1593530rSeLIZ = C061G.LIZ();
            if (c1593530rSeLIZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c1593530rSeLIZ.c.LIZ(c1593530rSeLIZ, C1593530rSe.B[1])) != null) {
                return ((Number) interfaceC1162304Zu2.getValue()).intValue();
            }
            return LIZIZ;
        }
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
        if (c1593530rSeLIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1593530rSeLIZ2.b.LIZ(c1593530rSeLIZ2, C1593530rSe.B[0])) != null) {
            return ((Number) interfaceC1162304Zu.getValue()).intValue();
        }
        return LIZ;
    }
}
