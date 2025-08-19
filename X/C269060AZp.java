package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0AZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269060AZp {
    public static final Pair<String, String> LIZ(User user) {
        String str;
        List<String> urlList;
        if (user == null) {
            return null;
        }
        UrlModel avatarMedium = user.getAvatarMedium();
        if (avatarMedium != null && (urlList = avatarMedium.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
        } else {
            str = null;
        }
        String uid = user.getUid();
        if (uid == null || StringsKt__StringsKt.isBlank(uid) || str == null || StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uid=");
        sb.append(uid);
        sb.append(", nickname=");
        sb.append(user.getNickname());
        return new Pair<>(str, StringBuilderCache.release(sb));
    }
}
