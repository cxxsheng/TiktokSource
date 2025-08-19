package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079740e5x {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity activity, User user, Aweme aweme, String rightStr, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(rightStr, "rightStr");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IMUser iMUserFromUser = IMUser.Companion.fromUser(user);
        UrlModel displayAvatar = iMUserFromUser.getDisplayAvatar();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(iMUserFromUser.getDisplayName());
        sb.append(' ');
        C1848030y58 c1848030y58 = new C1848030y58(aweme, StringBuilderCache.release(sb), displayAvatar, "感谢", rightStr);
        c1848030y58.LIZJ.LIZJ = 3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", enterFrom);
        c1848030y58.LJFF = linkedHashMap;
        IMProxy.get().getShareService().LJJLIIIJILLIZJL(activity, c1848030y58, iMUserFromUser, null);
    }
}
