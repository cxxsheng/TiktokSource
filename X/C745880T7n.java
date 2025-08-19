package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745880T7n {
    public static boolean LIZ(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        if (editModel.isImageEditMode()) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path:");
        sb.append(editModel.getOutputFile());
        sb.append(", exist:");
        sb.append(FileUtils.LIZJ(editModel.getOutputFile()));
        UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("path:");
        sb2.append(editModel.mParallelUploadOutputFile);
        sb2.append(", exist:");
        sb2.append(FileUtils.LIZJ(editModel.mParallelUploadOutputFile));
        UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb2), false);
        if (FileUtils.LIZJ(editModel.getOutputFile()) || FileUtils.LIZJ(editModel.mParallelUploadOutputFile)) {
            return true;
        }
        return false;
    }
}
