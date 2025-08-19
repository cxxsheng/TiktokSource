package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.event.CoverInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749710TMg {
    @JvmStatic
    public static CoverInfo LIZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        int videoCoverStartTimeInMilliseconds = (int) model.getVideoCoverStartTimeInMilliseconds();
        if (model.isMvThemeVideoType()) {
            return new CoverInfo(videoCoverStartTimeInMilliseconds, model.mvCreateVideoData.videoCoverImgPath, model.getCoverPublishModel());
        }
        if (model.isMultiVideoEditWithPhoto()) {
            return new CoverInfo(videoCoverStartTimeInMilliseconds, model.multiEditVideoRecordData.coverImagePath, model.getCoverPublishModel());
        }
        if (model.isVideoImageMixFastImport()) {
            return new CoverInfo(videoCoverStartTimeInMilliseconds, model.getVideoImageMixFastImportData().getCoverPath(), model.getCoverPublishModel());
        }
        return new CoverInfo(videoCoverStartTimeInMilliseconds, model.getPublishModel().getCoverImagePath(), model.getCoverPublishModel());
    }
}
