package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1655720t4x {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String str, String enterFrom, String previousPage) {
        String authorUid;
        StoryGroupStruct storyGroup;
        String folderId;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        HashMap map = new HashMap();
        String str2 = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        map.put("author_id", authorUid);
        if (aweme != null && (storyGroup = aweme.getStoryGroup()) != null && (folderId = storyGroup.getFolderId()) != null) {
            str2 = folderId;
        }
        map.put("folder_id", str2);
        if (str == null) {
            str = "0";
        }
        map.put("content_cnt", str);
        map.put("enter_from", enterFrom);
        map.put("previous_page", previousPage);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("diary_folder_show", map, "com.ss.android.ugc.aweme.common.statistics.FamiliarFeedStatistics", "com.ss.android.ugc.aweme.common.statistics.FamiliarFeedStatistics", "mobDiaryFolderShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
