package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745870T7m {
    public static boolean LIZ(CreationData creationData, InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(infiniPackData, "infiniPackData");
        if (CreationReviewerExtKt.LLLJ(creationData)) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path:");
        sb.append(infiniPackData.getSyntheticData().getVideoUploadData().getOutputPath());
        sb.append(", exist:");
        sb.append(FileUtils.LIZJ(infiniPackData.getSyntheticData().getVideoUploadData().getOutputPath()));
        boolean z = false;
        UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("path:");
        sb2.append(infiniPackData.getSyntheticData().getParallelUploadOutputFile());
        sb2.append(", exist:");
        sb2.append(FileUtils.LIZJ(infiniPackData.getSyntheticData().getParallelUploadOutputFile()));
        UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb2), false);
        if (!FileUtils.LIZJ(infiniPackData.getSyntheticData().getVideoUploadData().getOutputPath()) && !FileUtils.LIZJ(infiniPackData.getSyntheticData().getParallelUploadOutputFile())) {
            z = true;
        }
        return !z;
    }
}
