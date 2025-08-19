package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cjt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242981Cjt {
    public static boolean LIZIZ(User user) {
        String uid;
        if (user == null || user.getUid() == null || ((uid = user.getUid()) != null && uid.length() == 0)) {
            return false;
        }
        return C19315810an.LIZJ(user);
    }

    public static boolean LIZ(Aweme aweme, boolean z) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (aweme != null && aweme.getAid() != null) {
            if (aweme.isDelete()) {
                if (z) {
                    DmtToast.makeNeutralToast(applicationContext, R.string.__res_0x7f1163f6).show();
                }
                return true;
            }
            if (ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().isAwemeValidInIM(aweme) && (!PrivacyPermissionService.LIZIZ.LIZ(aweme) || Intrinsics.areEqual(AccountProxyService.userService().getCurUserId(), aweme.getAuthorUid()))) {
                return false;
            }
            if (z) {
                DmtToast.makeNeutralToast(applicationContext, R.string.__res_0x7f110b87).show();
            }
            return true;
        }
        if (z) {
            DmtToast.makeNeutralToast(applicationContext, R.string.__res_0x7f110b87).show();
        }
        return true;
    }

    public static void LIZJ(BaseNotice notice, Aweme aweme, Bundle bundle) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (aweme == null) {
            return;
        }
        if (C21629519e6.LJIL(aweme)) {
            bundle.putInt("ref_type", 8301);
        } else if (C21629519e6.LJIJI(aweme)) {
            bundle.putInt("ref_type", 8302);
        } else {
            bundle.putInt("ref_type", 8300);
        }
    }
}
