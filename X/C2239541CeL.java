package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.AtFriendLogPbManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239541CeL {
    public static final Map<String, Set<String>> LIZ = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(User user, int i, String keyword, int i2, HashMap map) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (user.getUid() == null) {
            return;
        }
        String imprId = "";
        if (i != 0) {
            if (i == 1) {
                Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
                AtFriendLogPbManager atFriendLogPbManagerLIZ = C14SW.LIZ();
                String uid = user.getUid();
                if (uid != null) {
                    imprId = uid;
                }
                imprId = atFriendLogPbManagerLIZ.LIZ(imprId, keyword);
            }
        } else {
            Lazy<AtFriendLogPbManager> lazy2 = AtFriendLogPbManager.LIZIZ;
            AtFriendLogPbManager atFriendLogPbManagerLIZ2 = C14SW.LIZ();
            String uid2 = user.getUid();
            if (uid2 == null) {
                uid2 = "";
            }
            imprId = atFriendLogPbManagerLIZ2.LIZ(uid2, "");
        }
        String uid3 = user.getUid();
        if (uid3 != null) {
            Map<String, Set<String>> map2 = LIZ;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
            Set set = (Set) linkedHashMap.get(keyword);
            if (set == null || !set.contains(uid3)) {
                Intrinsics.checkNotNullParameter(imprId, "imprId");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("search_keyword", keyword);
                eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
                eventMapBuilderNewBuilder.appendParam("impr_id", imprId);
                eventMapBuilderNewBuilder.appendParam("impr_position", i2);
                eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("video_at_show", C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()), "com.ss.android.ugc.aweme.friends.adapter.AtFriendViewMobHelper", "com.ss.android.ugc.aweme.friends.adapter.AtFriendViewMobHelper", "mobExposedList", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;ILjava/util/HashMap;)V", "0");
                Object linkedHashSet = linkedHashMap.get(keyword);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                map2.put(keyword, linkedHashSet);
                Set set2 = (Set) ((LinkedHashMap) map2).get(keyword);
                if (set2 != null) {
                    set2.add(uid3);
                }
            }
        }
    }
}
