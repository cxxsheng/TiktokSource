package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Set;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0hn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1221810hn6 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String str) {
        Set<String> set;
        if (!TextUtils.isEmpty(str) && (set = C1221800hn5.LIZ) != null && !set.isEmpty()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "at_user");
            eventMapBuilderNewBuilder.appendParam("search_id", str);
            eventMapBuilderNewBuilder.appendParam("token_type", "person");
            eventMapBuilderNewBuilder.appendParam("user_list", set);
            TrackerAttributionWrapper.LJ("search_result_show", "com.ss.android.ugc.aweme.friends.adapter.PublishAtFriendMobHelper", "com.ss.android.ugc.aweme.friends.adapter.PublishAtFriendMobHelper", "mobSearchResultShow", "(Ljava/lang/String;)V", ProfileManager.VERSION, C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()));
        }
        C1221800hn5.LIZ.clear();
    }
}
