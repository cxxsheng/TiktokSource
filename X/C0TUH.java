package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TUH, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TUH {
    @JvmStatic
    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompileProbe + ");
        sb.append(msg);
        C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static boolean LIZ(VideoPublishEditModel videoModel) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSingleSegmentVideo: ");
        sb.append(videoModel.getEditImportModel().isMultiVideoUpload());
        sb.append(' ');
        sb.append(videoModel.getEditImportModel().getFromCut());
        sb.append(' ');
        sb.append(videoModel.mVideoSegmentsDesc);
        LIZIZ(StringBuilderCache.release(sb), false);
        if (videoModel.getEditImportModel().isMultiVideoUpload()) {
            return false;
        }
        if (videoModel.getEditImportModel().getFromCut()) {
            return true;
        }
        String str = videoModel.mVideoSegmentsDesc;
        if (str == null || str.length() == 0 || ShortVideoContext.LJLLL(videoModel.mVideoSegmentsDesc).size() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static void LIZIZ(String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CompileProbe + ");
            sb.append(msg);
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        }
    }
}
