package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10W6, reason: invalid class name */
/* loaded from: classes33.dex */
public class C10W6 {
    public static User LIZ;
    public static boolean LIZIZ;

    public static boolean LJIILJJIL(int i) {
        return i == 1 || i == 2;
    }

    public static User LIZJ() {
        return AccountProxyService.userService().getCurUser();
    }

    public static boolean LJIIIZ() {
        return AccountProxyService.userService().isChildrenMode();
    }

    public static UrlModel LIZ(User user) {
        UrlModel avatarLarger;
        if (user != null && (avatarLarger = user.getAvatarLarger()) != null) {
            return avatarLarger;
        }
        return LJ(user);
    }

    public static String LIZIZ(User user) {
        if (user == null) {
            return "";
        }
        return user.getNickname();
    }

    public static String LJFF(User user) {
        if (user == null) {
            return "";
        }
        return user.getNickname();
    }

    public static String LJI(User user) {
        if (user == null) {
            return "";
        }
        return user.getSignature();
    }

    public static String LJII(User user) {
        if (user == null) {
            return "";
        }
        return user.getUid();
    }

    public static boolean LJIIJ(User user) {
        if (user == null || user.getFollowStatus() != 2) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJJI(User user) {
        return EnterpriseServiceImpl.LJJJJLL().isEnterpriseVerified(user);
    }

    public static boolean LJIILIIL(User user) {
        int followStatus;
        if (user == null || (followStatus = user.getFollowStatus()) == 0 || followStatus == 4) {
            return false;
        }
        return true;
    }

    public static boolean LJIILL(User user) {
        if (user == null) {
            return false;
        }
        return LJIILJJIL(user.getFollowStatus());
    }

    public static boolean LJIJJLI(User user) {
        if (user != null && user.isSecret()) {
            return true;
        }
        return false;
    }

    public static boolean LJJ(String str) {
        return TextUtils.equals(AccountProxyService.userService().getCurUserId(), str);
    }

    public static String LIZLLL(User user) {
        if (user == null) {
            return "";
        }
        if (TextUtils.isEmpty(user.getUniqueId())) {
            return user.getShortId();
        }
        return user.getUniqueId();
    }

    public static UrlModel LJ(User user) {
        if (user == null) {
            return null;
        }
        UrlModel avatarLarger = user.getAvatarLarger();
        if (avatarLarger == null) {
            UrlModel avatarMedium = user.getAvatarMedium();
            if (avatarMedium == null) {
                return user.getAvatarThumb();
            }
            return avatarMedium;
        }
        return avatarLarger;
    }

    public static boolean LJIIL(Aweme aweme) {
        int followStatus;
        if (aweme == null || aweme.getAuthor() == null || (followStatus = aweme.getAuthor().getFollowStatus()) == 0 || followStatus == 4) {
            return false;
        }
        return true;
    }

    public static boolean LJIIZILJ(User user) {
        if (user != null && user.getLongVideoStruct() != null && user.getLongVideoStruct().account_type == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJIJ(User user) {
        if (user != null && user.getGeneralPermission() != null) {
            return user.getGeneralPermission().getIsHitActiveFansGrayed();
        }
        return false;
    }

    public static boolean LJIJJ(User user) {
        if (user != null && !LJIL(user) && user.getFollowStatus() != 1 && user.getFollowStatus() != 2 && user.isSecret()) {
            return true;
        }
        return false;
    }

    public static boolean LJIL(User user) {
        if (user == null) {
            return false;
        }
        if (user == LIZ) {
            return LIZIZ;
        }
        boolean zEquals = TextUtils.equals(AccountProxyService.userService().getCurUserId(), user.getUid());
        LIZIZ = zEquals;
        LIZ = user;
        return zEquals;
    }

    public static boolean LJJI(User user) {
        if (user != null && user.getVsPersonal() != null && user.getVsPersonal().account_type == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJJIFFI(User user) {
        if (user != null && user.getVsPersonal() != null && user.getVsPersonal().account_type == 2) {
            return true;
        }
        return false;
    }

    public static boolean LJJIII(User user) {
        if (user != null && user.getLongVideoStruct() != null && user.getLongVideoStruct().showVV) {
            return true;
        }
        return false;
    }

    public static boolean LJJIIJ(User user) {
        if (user != null && TextUtils.equals("unique_id", user.getNameField())) {
            return true;
        }
        return false;
    }

    public static String[] LJIIIIZZ(UrlModel urlModel) {
        if (urlModel != null && !C619602Nb.LIZ(urlModel.getUrlList())) {
            return (String[]) urlModel.getUrlList().toArray(new String[urlModel.getUrlList().size()]);
        }
        return null;
    }

    public static boolean LJIILLIIL(User user) {
        if (user == null || user.getGeneralPermission() == null || TextUtils.equals(user.getUid(), AccountProxyService.userService().getCurUserId())) {
            return false;
        }
        int followingFollowerListToast = user.getGeneralPermission().getFollowingFollowerListToast();
        if (followingFollowerListToast != 1 && (followingFollowerListToast != 2 || user.getFollowStatus() == 2)) {
            return false;
        }
        return true;
    }

    public static boolean LJIJI(User user) {
        if (user == null || user.getGeneralPermission() == null || (!TextUtils.equals(user.getUid(), AccountProxyService.userService().getCurUserId()) && user.getGeneralPermission().getFansPageToast() == 1)) {
            return false;
        }
        return true;
    }

    public static void LJJII(View view, boolean z) {
        if (view == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11314c));
        } else {
            sb.append(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112c77));
        }
        sb.append(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115666));
        final String string = sb.toString();
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.05Ag
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setClassName(ImageView.class.getName());
                if (!TextUtils.isEmpty(string)) {
                    view2.setContentDescription(string);
                }
            }
        });
    }
}
