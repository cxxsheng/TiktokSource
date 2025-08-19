package X;

import com.bytedance.ies.ugc.aweme.classroom.api.HistoryRecord;
import com.bytedance.ies.ugc.aweme.classroom.api.HistoryRequestParams;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wwq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843890Wwq {
    public static final HashMap<String, Long> LIZ = new HashMap<>();

    public static void LIZ(HistoryRequestParams reportHistoryRequestParams) {
        Intrinsics.checkNotNullParameter(reportHistoryRequestParams, "reportHistoryRequestParams");
        HistoryRecord historyRecordHistoryRecord$aweme_classroom_release = reportHistoryRequestParams.historyRecord$aweme_classroom_release();
        String str = historyRecordHistoryRecord$aweme_classroom_release.getLessonId() + historyRecordHistoryRecord$aweme_classroom_release.getVid();
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        long playEndSec = historyRecordHistoryRecord$aweme_classroom_release.getPlayEndSec() * 1000;
        LIZ.put(str, Long.valueOf(playEndSec));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("保存本地播放记录 lessonId ");
        sb.append(historyRecordHistoryRecord$aweme_classroom_release.getLessonId());
        sb.append(" vid ");
        sb.append(historyRecordHistoryRecord$aweme_classroom_release.getVid());
        sb.append(", time ");
        sb.append(playEndSec);
        sb.append(' ');
        C844080Wx9.LIZ("classroom_duration", StringBuilderCache.release(sb));
    }
}
