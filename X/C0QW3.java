package X;

import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QW3, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QW3 {
    @JvmStatic
    public static MyMediaModel LIZ(MediaModel model) {
        LivePhotoMode livePhotoMode;
        Intrinsics.checkNotNullParameter(model, "model");
        MyMediaModel myMediaModel = new MyMediaModel(model.getId());
        String fileLocalUriPath = model.getFileLocalUriPath();
        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
        myMediaModel.setFileLocalUriPath(fileLocalUriPath);
        myMediaModel.setRelativePath(model.getRelativePath());
        myMediaModel.setFileName(model.getFileName());
        myMediaModel.setDate(model.getDate());
        myMediaModel.setType(model.getType());
        myMediaModel.setDuration(model.getDuration());
        myMediaModel.setFileSize(model.getFileSize());
        myMediaModel.setMimeType(model.getMimeType());
        myMediaModel.setThumbnail(model.getThumbnail());
        myMediaModel.setWidth(model.getWidth());
        myMediaModel.setHeight(model.getHeight());
        myMediaModel.setLatitude(model.getLatitude());
        myMediaModel.setLongitude(model.getLongitude());
        myMediaModel.setModify(model.getModify());
        myMediaModel.setOrientation(model.getOrientation());
        myMediaModel.setDateToken(model.getDateToken());
        myMediaModel.setSubtype(model.getSubtype());
        myMediaModel.setFps(model.getFps());
        myMediaModel.setCodec(model.getCodec());
        if (model.isLivePhotoType()) {
            livePhotoMode = LivePhotoMode.LIVE;
        } else {
            livePhotoMode = LivePhotoMode.UNKNOWN;
        }
        myMediaModel.LIZLLL(livePhotoMode);
        return myMediaModel;
    }
}
