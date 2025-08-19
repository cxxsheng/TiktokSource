package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.experiment.MixOneKeyAddOnPanelExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eO2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090950eO2 {
    @JvmStatic
    public static final int LIZ(Aweme aweme, String enterFrom, boolean z) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (MixOneKeyAddOnPanelExperiment.LIZ()) {
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null && (numValueOf = Integer.valueOf(curUser.getMixCount())) != null && numValueOf.intValue() > 0) {
                if (z) {
                    C20840716aA.LJI(enterFrom, MapsKt__MapsKt.emptyMap(), false);
                }
                if (aweme.getMixInfo() == null) {
                    return R.string.__res_0x7f11199b;
                }
                return R.string.__res_0x7f111b1e;
            }
            if (z) {
                C20840716aA.LJI(enterFrom, MapsKt__MapsKt.emptyMap(), true);
                return R.string.__res_0x7f111a25;
            }
            return R.string.__res_0x7f111a25;
        }
        if (z) {
            C20840716aA.LJI(enterFrom, MapsKt__MapsKt.emptyMap(), true);
            return R.string.__res_0x7f111a25;
        }
        return R.string.__res_0x7f111a25;
    }
}
