package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uk5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785020Uk5 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (AccountProxyService.userService().isLogin()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AccountProxyService.userService().getCurUserId());
            sb.append('_');
            sb.append(System.currentTimeMillis());
            return StringBuilderCache.release(sb);
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static Map LIZIZ(User user) {
        String str;
        String str2;
        if (user == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("share_time", String.valueOf(System.currentTimeMillis() / 1000));
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        linkedHashMap.put("author_id", uid);
        if (AccountProxyService.userService().isLogin()) {
            if (AccountProxyService.userService().isMe(user.getUid())) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_self_id", str);
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            linkedHashMap.put("user_id", curUserId);
            if (user.isBusinessAccount()) {
                str2 = "B";
            } else {
                str2 = "C";
            }
            linkedHashMap.put("id_type", str2);
        }
        return linkedHashMap;
    }

    public static Map LIZJ(Aweme aweme, List blackIdList) {
        String str;
        Intrinsics.checkNotNullParameter(blackIdList, "blackIdList");
        if (aweme == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String authorUid = aweme.getAuthorUid();
        String str2 = "";
        if (authorUid == null) {
            authorUid = "";
        }
        linkedHashMap.put("author_id", authorUid);
        String aid = aweme.getAid();
        if (aid != null) {
            str2 = aid;
        }
        linkedHashMap.put("group_id", str2);
        linkedHashMap.put("share_time", String.valueOf(System.currentTimeMillis() / 1000));
        if (AccountProxyService.userService().isLogin()) {
            if (AccountProxyService.userService().isMe(aweme.getAuthorUid())) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_self_video", str);
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            linkedHashMap.put("user_id", curUserId);
        }
        Iterator it = blackIdList.iterator();
        while (it.hasNext()) {
            linkedHashMap.remove(it.next());
        }
        return linkedHashMap;
    }
}
