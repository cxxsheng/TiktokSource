package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0LPM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LPM {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Aweme aweme) {
        String storyWrappedAwemeId;
        if (aweme != null) {
            storyWrappedAwemeId = aweme.getStoryWrappedAwemeId();
        } else {
            storyWrappedAwemeId = null;
        }
        return !TextUtils.isEmpty(storyWrappedAwemeId);
    }

    public static boolean LIZJ(Aweme aweme) {
        StoryGroupStruct storyGroup;
        List<StoryStruct> storyList;
        if (aweme != null && (storyGroup = aweme.getStoryGroup()) != null && (storyList = storyGroup.getStoryList()) != null) {
            return !storyList.isEmpty();
        }
        return false;
    }

    public static List LIZ(Aweme aweme) {
        StoryGroupStruct storyGroup;
        List<StoryIdStruct> storyIdList;
        String storyId;
        if (!LIZJ(aweme)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (aweme != null && (storyGroup = aweme.getStoryGroup()) != null && (storyIdList = storyGroup.getStoryIdList()) != null) {
            ArrayList arrayList = new ArrayList();
            for (StoryIdStruct storyIdStruct : storyIdList) {
                if (storyIdStruct != null && (storyId = storyIdStruct.getStoryId()) != null) {
                    arrayList.add(storyId);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
