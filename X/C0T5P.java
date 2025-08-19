package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.shortvideo.edit.MemoriesMobModel;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T5P, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T5P {
    public static final Map<String, String> LIZ(MemoriesMobModel memoriesMobModel) {
        Object obj;
        Intrinsics.checkNotNullParameter(memoriesMobModel, "<this>");
        HashMap map = new HashMap();
        Integer awemeMementoCount = memoriesMobModel.getAwemeMementoCount();
        String str = "0";
        if (awemeMementoCount != null) {
            if (awemeMementoCount.intValue() <= 0) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("has_aweme_content", obj);
        }
        List<String> selectEntranceTitle = memoriesMobModel.getSelectEntranceTitle();
        if (selectEntranceTitle != null) {
            map.put(MiPushMessage.KEY_TITLE, CollectionsKt___CollectionsKt.joinToString$default(selectEntranceTitle, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        String enterMethod = memoriesMobModel.getEnterMethod();
        if (enterMethod != null) {
            map.put("memories_enter_method", enterMethod);
        }
        String activityTitle = memoriesMobModel.getActivityTitle();
        if (activityTitle != null) {
            map.put("activity_title", activityTitle);
        }
        String topicId = memoriesMobModel.getTopicId();
        if (topicId != null) {
            map.put("past_memory_topic_id", topicId);
        }
        String theme = memoriesMobModel.getTheme();
        if (theme != null) {
            map.put("theme", theme);
        }
        if (Intrinsics.areEqual(memoriesMobModel.isMemoriesRecall(), Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        }
        map.put("is_memories_recall", str);
        map.put("today_in_past", ProfileManager.VERSION);
        List<String> selectStoryCategory = memoriesMobModel.getSelectStoryCategory();
        if (selectStoryCategory != null) {
            map.put("story_category", CollectionsKt___CollectionsKt.joinToString$default(selectStoryCategory, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        Integer awemeMementoCount2 = memoriesMobModel.getAwemeMementoCount();
        if (awemeMementoCount2 != null) {
            map.put("aweme_content_count", String.valueOf(awemeMementoCount2.intValue()));
        }
        Integer localMementoCount = memoriesMobModel.getLocalMementoCount();
        if (localMementoCount != null) {
            map.put("local_content_count", String.valueOf(localMementoCount.intValue()));
        }
        String memoriesScene = memoriesMobModel.getMemoriesScene();
        if (memoriesScene != null) {
            map.put("entrance_title", memoriesScene);
        }
        String entranceStoryCategory = memoriesMobModel.getEntranceStoryCategory();
        if (entranceStoryCategory != null) {
            map.put("entrance_theme", entranceStoryCategory);
        }
        return map;
    }
}
