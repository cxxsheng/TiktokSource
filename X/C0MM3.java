package X;

import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.service.experiment.ImTakeSameStyleAddBtnSetting;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MM3, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MM3 {
    public static final VideoParam LIZ(MediaModel mediaModel, boolean z) {
        Intrinsics.checkNotNullParameter(mediaModel, "<this>");
        VideoParam videoParam = new VideoParam();
        videoParam.setRelativePath(mediaModel.getRelativePath());
        videoParam.setWidth(mediaModel.getWidth());
        videoParam.setHeight(mediaModel.getHeight());
        videoParam.setVideoPath(mediaModel.getFilePath());
        videoParam.setCheckTexts(mediaModel.getCheckTexts());
        videoParam.setThumbnailPath(mediaModel.getThumbnail());
        videoParam.setSrcVideoMD5(C0IF4.LIZIZ(mediaModel.getFilePath()));
        if (z && ImTakeSameStyleAddBtnSetting.LIZ()) {
            videoParam.setStickerId(null);
        } else if (videoParam.getStickerId() == null) {
            videoParam.setStickerId(mediaModel.getEffectId());
        }
        videoParam.setCreationData(mediaModel.getCompileData());
        return videoParam;
    }
}
