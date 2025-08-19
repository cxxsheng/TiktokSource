package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.ugc.aweme.AdmireAuth;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0dob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068980dob {
    public static final boolean LIZIZ(Aweme aweme) {
        AdmireAuth admireAuth;
        if (aweme != null && (admireAuth = aweme.admireAuth) != null && admireAuth.isShowAdmireButton == 1 && !aweme.isStory() && !PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
            return true;
        }
        return false;
    }

    public static final void LIZJ(View view) {
        int iDp2px = UnitUtils.dp2px(C3249017s.LIZ);
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iDp2px;
            }
            view.requestLayout();
        }
    }

    public static final Pair<String, String> LIZ(int i, List<? extends User> list) {
        String strLIZIZ;
        User user;
        String str = "";
        if (i <= 0) {
            return new Pair<>("", "");
        }
        if (list == null || (user = list.get(0)) == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = UserNameUtils.LIZIZ(user, "");
            if (strLIZIZ != null) {
            }
            return new Pair<>(str, AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116c2d, Integer.valueOf(i)));
        }
        str = strLIZIZ;
        return new Pair<>(str, AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116c2d, Integer.valueOf(i)));
    }
}
