package X;

import Y.ACallableS392S0100000_4;
import android.os.Handler;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.108N, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C108N {
    public static void LIZJ(int i) {
        User curUser = AccountProxyService.userService().getCurUser();
        curUser.setAwemeCount(Math.max(curUser.getAwemeCount() + i, 0));
        AccountProxyService.userService().updateCurUser(curUser, "profile_edit");
    }

    public static void LIZLLL(int i) {
        User curUser = AccountProxyService.userService().getCurUser();
        int dongtaiCount = curUser.getDongtaiCount() + i;
        if (dongtaiCount < 0) {
            dongtaiCount = 0;
        }
        curUser.setDongtaiCount(dongtaiCount);
        AccountProxyService.userService().updateCurUser(curUser, "profile_edit");
    }

    public static void LJ(int i) {
        User curUser = AccountProxyService.userService().getCurUser();
        curUser.setNewFriendCount(i);
        AccountProxyService.userService().updateCurUser(curUser, "profile_edit");
    }

    public static void LJFF(long j) {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && curUser.getRepinedCountStrategy() == 1) {
            curUser.setTotalFavorited(Math.max(curUser.getTotalFavorited() + j, 0L));
            AccountProxyService.userService().updateCurUser(curUser, "profile_edit");
        }
    }

    public static void LIZIZ(User user) {
        User curUser = AccountProxyService.userService().getCurUser();
        curUser.setAvatarAuditing(user.isAvatarAuditing());
        curUser.setAvatarLarger(user.getAvatarLarger());
        curUser.setAvatarMedium(user.getAvatarMedium());
        curUser.setAvatarThumb(user.getAvatarThumb());
        curUser.avatar300x300 = user.avatar300x300;
        curUser.avatar168x168 = user.avatar168x168;
        curUser.userVirtualCharacter = user.userVirtualCharacter;
        EventBusWrapper.post(new C541720L6h(true));
        AccountProxyService.userService().updateCurUser(curUser, "profile_edit");
    }

    public static void LJI(Handler handler, Map map, int i) {
        C1008460cEz.LIZIZ().LIZ(handler, new ACallableS392S0100000_4(map, 27), i);
    }

    public static void LIZ(WeakHandler weakHandler, String str, String str2, int i, int i2) {
        HashMap map = new HashMap();
        map.put("page_from", String.valueOf(i));
        map.put(str, str2);
        LJI(weakHandler, map, i2);
    }
}
