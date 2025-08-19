package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendLogPbManager;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS4S2101000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m0S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383850m0S {
    public static final Map<String, Set<String>> LIZ = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(int i, int i2, User user, String keyword) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (user.getUid() == null) {
            return;
        }
        String imprId = "";
        if (i != 0) {
            if (i == 1) {
                Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
                AtFriendLogPbManager atFriendLogPbManagerLIZ = C1383860m0T.LIZ();
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                imprId = atFriendLogPbManagerLIZ.LIZIZ(uid, "");
            }
        } else {
            Lazy<AtFriendLogPbManager> lazy2 = AtFriendLogPbManager.LIZIZ;
            AtFriendLogPbManager atFriendLogPbManagerLIZ2 = C1383860m0T.LIZ();
            String uid2 = user.getUid();
            if (uid2 != null) {
                imprId = uid2;
            }
            imprId = atFriendLogPbManagerLIZ2.LIZIZ(imprId, keyword);
        }
        String uid3 = user.getUid();
        if (uid3 != null) {
            Map<String, Set<String>> map = LIZ;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Set set = (Set) linkedHashMap.get(keyword);
            if (set == null || !set.contains(uid3)) {
                Intrinsics.checkNotNullParameter(imprId, "imprId");
                CreativeMonitorExperiment.LJII("video_at_show", new ALambdaS4S2101000_9(keyword, user, imprId, i2, 3));
                Object linkedHashSet = linkedHashMap.get(keyword);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                map.put(keyword, linkedHashSet);
                Set set2 = (Set) ((LinkedHashMap) map).get(keyword);
                if (set2 != null) {
                    set2.add(uid3);
                }
            }
        }
    }
}
