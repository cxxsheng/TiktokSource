package X;

import android.content.Context;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.OriginalImageInfo;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import java.io.File;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0L9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542530L9k {
    public static final Pair<Integer, Integer> LIZ(String str) {
        C0QW5 c0qw5LIZLLL = FileMetaInfoQueryManager.LIZLLL(3, str, false);
        Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(c0qw5LIZLLL.LJFF), Integer.valueOf(c0qw5LIZLLL.LJI));
        if (pair.getFirst().intValue() != 0 && pair.getSecond().intValue() != 0) {
            int i = c0qw5LIZLLL.LJ;
            if (i != 90 && i != 270) {
                return pair;
            }
            return new Pair<>(Integer.valueOf(c0qw5LIZLLL.LJI), Integer.valueOf(c0qw5LIZLLL.LJFF));
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
        return new Pair<>(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }

    public static final String LIZJ(Context context, VideoPublishEditModel videoPublishEditModel) {
        List<CanvasSegment> sourceInfo;
        String fileLocalUriPath;
        List<CanvasSegment> sourceInfo2;
        CanvasSegment canvasSegment;
        List<ImageEditBean> imageAlbumItems;
        List<ImageEditBean> imageAlbumItems2;
        ImageEditBean imageEditBean;
        OriginalImageInfo originalImageInfo;
        String sourcePath = null;
        if (videoPublishEditModel.canvasVideoData == null && videoPublishEditModel.getImageAlbumData() != null) {
            ImageAlbumData imageAlbumData = videoPublishEditModel.getImageAlbumData();
            if (imageAlbumData != null) {
                imageAlbumItems = imageAlbumData.getImageAlbumItems();
            } else {
                imageAlbumItems = null;
            }
            if (!C410370FwG.LIZ(imageAlbumItems)) {
                ImageAlbumData imageAlbumData2 = videoPublishEditModel.getImageAlbumData();
                if (imageAlbumData2 != null && (imageAlbumItems2 = imageAlbumData2.getImageAlbumItems()) != null && (imageEditBean = imageAlbumItems2.get(0)) != null && (originalImageInfo = imageEditBean.getOriginalImageInfo()) != null) {
                    sourcePath = originalImageInfo.getOriginFilePath();
                }
                if (!CreativePermissionManager.LJFF(9, context)) {
                    C1G59.LJI(C1776250wDM.LIZIZ, "getSourcePath without storage permission !!");
                    if (sourcePath == null) {
                    }
                } else {
                    if (sourcePath != null && new File(sourcePath).isAbsolute()) {
                        return sourcePath;
                    }
                    MediaModel mediaModelLIZLLL = C703580Rc1.LIZLLL(context, sourcePath);
                    if (mediaModelLIZLLL == null || (fileLocalUriPath = mediaModelLIZLLL.getFileLocalUriPath()) == null) {
                        if (sourcePath == null) {
                            return "";
                        }
                    }
                    return fileLocalUriPath;
                }
                return sourcePath;
            }
            return "";
        }
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData != null) {
            sourceInfo = canvasVideoData.getSourceInfo();
        } else {
            sourceInfo = null;
        }
        if (!C410370FwG.LIZ(sourceInfo)) {
            CanvasVideoData canvasVideoData2 = videoPublishEditModel.canvasVideoData;
            if (canvasVideoData2 != null && (sourceInfo2 = canvasVideoData2.getSourceInfo()) != null && (canvasSegment = sourceInfo2.get(0)) != null) {
                sourcePath = canvasSegment.getSourcePath();
            }
            if (!CreativePermissionManager.LJFF(9, context)) {
                C1G59.LJI(C1776250wDM.LIZIZ, "getSourcePath without storage permission !!");
                if (sourcePath == null) {
                    return "";
                }
            } else if (sourcePath == null || !new File(sourcePath).isAbsolute()) {
                MediaModel mediaModelLIZLLL2 = C703580Rc1.LIZLLL(context, sourcePath);
                if (mediaModelLIZLLL2 == null || (fileLocalUriPath = mediaModelLIZLLL2.getFileLocalUriPath()) == null) {
                    if (sourcePath == null) {
                        return "";
                    }
                }
                return fileLocalUriPath;
            }
            return sourcePath;
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0130 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C501980Jfd LIZIZ(android.content.Context r10, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r11) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C542530L9k.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):X.0Jfd");
    }
}
