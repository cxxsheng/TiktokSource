package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarColorOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09CG, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09CG {
    public static final Integer LIZ(List<? extends ChapterInfo> list) {
        int size;
        ChapterInfo chapterInfo = (ChapterInfo) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        if (chapterInfo != null) {
            String str = chapterInfo.desc;
            if (str != null && str.length() != 0) {
                size = list.size();
            } else {
                size = list.size() - 1;
            }
            return Integer.valueOf(size);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.app.event.EventMapBuilder] */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public static void LIZIZ(String enterFrom, Aweme aweme, String str, Integer num, boolean z, boolean z2, boolean z3, HashMap map, int i) {
        String str2;
        int iIntValue = 0;
        ?? r8 = z;
        if ((i & 16) != 0) {
            r8 = 0;
        }
        ?? r9 = z2;
        if ((i & 32) != 0) {
            r9 = 0;
        }
        ?? r10 = z3;
        if ((i & 64) != 0) {
            r10 = 0;
        }
        String groupId = null;
        if ((i & 128) != 0) {
            map = null;
        }
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ?? eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", enterFrom);
        if (aweme != null) {
            groupId = aweme.getGroupId();
        }
        eventMapBuilder.appendParam("group_id", groupId);
        eventMapBuilder.appendParam("author_id", str);
        if (num != null) {
            iIntValue = num.intValue();
        }
        eventMapBuilder.appendParam("chapter_cnt", iIntValue);
        eventMapBuilder.appendParam("is_landscape_status", r8);
        eventMapBuilder.appendParam("chapter_showtype", r9);
        C19UD.LIZ.getClass();
        if (C19UD.LJI(aweme)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilder.appendParam("is_auto_chapter", str2);
        eventMapBuilder.appendParam(map);
        if (ChapterSeekBarColorOptExperiment.INSTANCE.getEnable()) {
            eventMapBuilder.appendParam("is_color_filled", r10);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_chapter_progress_bar", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.seekbar.util.SeekBarEventExtKt", "com.ss.android.ugc.aweme.feed.ui.seekbar.util.SeekBarEventExtKt", "showChapterProgressBarEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/Integer;ZZZLjava/util/HashMap;)V", ProfileManager.VERSION);
    }
}
