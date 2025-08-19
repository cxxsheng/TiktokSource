package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.repetition.data.db.VideoRecordDatabaseHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D9U, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D9U {
    public final synchronized VideoRecordDatabaseHelper LIZ(String currentUid) {
        VideoRecordDatabaseHelper videoRecordDatabaseHelper;
        VideoRecordDatabaseHelper videoRecordDatabaseHelper2;
        Intrinsics.checkNotNullParameter(currentUid, "currentUid");
        if (VideoRecordDatabaseHelper.d == null || !Intrinsics.areEqual(VideoRecordDatabaseHelper.c, currentUid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("generate new instance for ");
            sb.append(currentUid);
            CrashlyticsWrapper.log("VideoRecordDB", StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(VideoRecordDatabaseHelper.c, currentUid) && (videoRecordDatabaseHelper = VideoRecordDatabaseHelper.d) != null) {
                videoRecordDatabaseHelper.close();
            }
            VideoRecordDatabaseHelper.c = currentUid;
            VideoRecordDatabaseHelper.d = new VideoRecordDatabaseHelper();
        }
        videoRecordDatabaseHelper2 = VideoRecordDatabaseHelper.d;
        if (videoRecordDatabaseHelper2 == null) {
            videoRecordDatabaseHelper2 = new VideoRecordDatabaseHelper();
        }
        return videoRecordDatabaseHelper2;
    }
}
