package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.108K, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C108K implements InterfaceC19392010n5 {
    public static final C108K LIZ = new C108K();
    public static final C430601fB LIZIZ = C430601fB.LIZ;
    public static final C108L LIZJ = C108L.LIZ;

    @Override // X.InterfaceC19392010n5
    public final boolean LIZ() {
        int followerCount;
        User user = AccountProxyService.userService().getCurUser();
        C430601fB c430601fB = LIZIZ;
        Intrinsics.checkNotNull(user);
        c430601fB.getClass();
        Intrinsics.checkNotNullParameter(user, "user");
        int i = C430601fB.LIZ().getInt("current_user_max_fans_count", 0);
        if (C192241102q.LIZJ(user)) {
            followerCount = user.getFansCount();
        } else {
            followerCount = user.getFollowerCount();
        }
        C430601fB.LIZ().storeInt("current_user_max_fans_count", Math.max(i, followerCount));
        int i2 = C430601fB.LIZ().getInt("current_user_max_fans_count", 0);
        LIZJ.getClass();
        if (i2 > SettingsManager.getInstance().getIntValue("fans_notice_mix_find_friends_count", 5000) || user.isGovMediaVip()) {
            return false;
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if ((curUser != null && (!TextUtils.isEmpty(curUser.getCustomVerify()) || !TextUtils.isEmpty(curUser.getWeiboVerify()) || curUser.getVerificationType() == 2 || curUser.getVerificationType() == 3 || curUser.isEffectArtist() || curUser.getVerificationType() == 6)) || EnterpriseServiceImpl.LJJJJLL().isEnterpriseVerified(user)) {
            return false;
        }
        return true;
    }
}
