package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dyk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075270dyk {
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("mention_feed");
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"personal_homepage", "trends", "collection_video", "privacy_album", "message", "push", "close_friends_moment", "system_message"});
    public static final List<Integer> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{32000, 35000});

    public static boolean LIZ() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || curUser.getFansCount() <= 1000) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (!LIZ()) {
            return true;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bullet_screen_switch_");
        sb.append(curUserId);
        return Keva.getRepo(StringBuilderCache.release(sb)).getBoolean("open", true);
    }

    public static boolean LIZJ(Integer num, String str, Aweme aweme, Integer num2, boolean z) {
        if (num == null || num.intValue() != 2 || (ABManager.getInstance().getIntValue(true, "barrage_extend_compat_moment", 31744, 1) != 1 ? !(num2 == null || num2.intValue() != 32000) : CollectionsKt___CollectionsKt.contains(LIZJ, num2)) || ((z && (!C21629519e6.LJJJJLL(aweme) || aweme == null || MusicCardExtKt.LIZIZ(aweme) || C21629519e6.LJJIJL(aweme) || (C19452010wl.LIZIZ.LJFF().LJ(aweme) && !C21629519e6.LJIJI(aweme)))) || str == null || LIZ.contains(str) || (!LIZIZ.contains(str) && !C1301950jsM.LIZ.LJII(str)))) {
            return false;
        }
        return true;
    }
}
