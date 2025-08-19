package X;

import com.ss.android.ugc.aweme.R;
import kotlin.Pair;

/* renamed from: X.0yG6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854830yG6 extends AbstractC1854900yGD {
    public static final C1854830yG6 LIZ = new C1854830yG6();

    @Override // X.InterfaceC1854850yG8
    public final String LIZ() {
        return "actived";
    }

    @Override // X.InterfaceC1854850yG8
    public final String getText() {
        return null;
    }

    @Override // X.InterfaceC1854850yG8
    public final Pair<String, Integer> LIZIZ() {
        String strLIZJ;
        C1854690yFs uIConfig = C1855070yGU.LIZIZ.LJI().getUIConfig();
        if (uIConfig != null) {
            strLIZJ = uIConfig.LIZJ();
        } else {
            strLIZJ = null;
        }
        return new Pair<>(strLIZJ, Integer.valueOf(R.drawable.im_ic_incentive_group_chat_name_side_active));
    }

    @Override // X.InterfaceC1854850yG8
    public final Pair<String, Integer> LIZJ() {
        String strLIZLLL;
        C1854690yFs uIConfig = C1855070yGU.LIZIZ.LJI().getUIConfig();
        if (uIConfig != null) {
            strLIZLLL = uIConfig.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        return new Pair<>(strLIZLLL, Integer.valueOf(R.drawable.im_ic_incentive_group_chat_share_panel_active));
    }
}
