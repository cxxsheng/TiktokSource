package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0TEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747750TEs {
    public final Keva LIZ = Keva.getRepo("publish_video_sync_v2");

    public static String LIZ() {
        String uid;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || (uid = curUser.getUid()) == null) {
            return "";
        }
        return uid;
    }
}
