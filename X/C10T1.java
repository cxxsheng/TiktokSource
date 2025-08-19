package X;

import android.content.Context;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.commerce.ProfileEditButton;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.profile.model.EnterpriseTab;
import com.ss.android.ugc.aweme.profile.model.TabSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.ProfileEnterpriseDefaultImpl;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10T1, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10T1 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZJ(User user) {
        TabSetting tabSetting;
        EnterpriseTab enterpriseTab;
        if (user != null && (tabSetting = user.getTabSetting()) != null && (enterpriseTab = tabSetting.getEnterpriseTab()) != null) {
            return Integer.valueOf(enterpriseTab.getTabType()).toString();
        }
        return null;
    }

    @JvmStatic
    public static final boolean LJ(User user) {
        TabSetting tabSetting;
        if (ProfileEnterpriseDefaultImpl.LJFF().LJ(user, "EHomepageTabManagement") && user != null && (tabSetting = user.getTabSetting()) != null && tabSetting.getEnterpriseTab() != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final String LIZ(User user) throws Resources.NotFoundException {
        TabSetting tabSetting;
        EnterpriseTab enterpriseTab;
        String title;
        if (LJ(user)) {
            if (user == null || (tabSetting = user.getTabSetting()) == null || (enterpriseTab = tabSetting.getEnterpriseTab()) == null || (title = enterpriseTab.getTitle()) == null) {
                return "";
            }
            return title;
        }
        String string = C817760Vvn.LJ().getString(R.string.__res_0x7f112bb9);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    public static final String LIZIZ(User user) {
        EnterpriseUserInfo enterpriseUserInfo;
        ProfileEditButton profileEditButton;
        ProfileEditButton.CertShow certShow;
        if (user != null && (enterpriseUserInfo = user.getEnterpriseUserInfo()) != null && (profileEditButton = enterpriseUserInfo.getProfileEditButton()) != null && (certShow = profileEditButton.getCertShow()) != null && certShow.getShow()) {
            return user.getUid();
        }
        return null;
    }

    @JvmStatic
    public static final void LIZLLL(Context context, String str) {
        if (str != null && str.length() != 0 && !AdOpenUtilsService.LIZ().openAdOpenUrl(context, str, true)) {
            HashMap map = new HashMap();
            if (C19293910Tm.LIZJ() == 1) {
                map.put("isAds", "true");
            } else {
                map.put("isAds", "false");
            }
            map.put("call_scene", String.valueOf(C19293910Tm.LIZ()));
            AdOpenUtilsService.LIZ().LJJIJ(context, str, null, map);
        }
    }
}
