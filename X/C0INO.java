package X;

import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.List;

/* renamed from: X.0INO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0INO {
    public static Resolution LIZ(IVideoModel iVideoModel, Resolution resolution) {
        int iAbs;
        if (iVideoModel != null && resolution != null) {
            int length = Resolution.getAllResolutions().length;
            Resolution[] supportResolutions = iVideoModel.getSupportResolutions();
            if (supportResolutions != null && supportResolutions.length != 0) {
                Resolution resolution2 = resolution;
                for (Resolution resolution3 : supportResolutions) {
                    if (resolution3 != null && (iAbs = Math.abs(resolution3.ordinal() - resolution.ordinal())) < length) {
                        resolution2 = resolution3;
                        if (iAbs == 0) {
                            break;
                        }
                        length = iAbs;
                    }
                }
                return resolution2;
            }
            return resolution;
        }
        return Resolution.Standard;
    }

    public static Resolution LIZJ(IVideoModel iVideoModel, Resolution resolution) {
        if (iVideoModel != null && resolution != null) {
            Resolution[] supportResolutions = iVideoModel.getSupportResolutions();
            if (supportResolutions != null && supportResolutions.length != 0) {
                long j = 0;
                for (Resolution resolution2 : supportResolutions) {
                    long cacheFileSize = TTVideoEngine.getCacheFileSize(iVideoModel, resolution2);
                    if (cacheFileSize > j) {
                        resolution = resolution2;
                        j = cacheFileSize;
                    }
                }
            }
            return resolution;
        }
        return Resolution.Standard;
    }

    public static Resolution LIZLLL(IVideoModel iVideoModel, Resolution resolution) {
        if (iVideoModel != null && resolution != null) {
            Resolution[] supportResolutions = iVideoModel.getSupportResolutions();
            if (supportResolutions != null && supportResolutions.length != 0) {
                for (Resolution resolution2 : supportResolutions) {
                    if (TTVideoEngine.getCacheFileSize(iVideoModel, resolution2) > 0 && resolution2.ordinal() > resolution.ordinal()) {
                        resolution = resolution2;
                    }
                }
            }
            return resolution;
        }
        return Resolution.Standard;
    }

    public static VideoInfo LIZIZ(IVideoModel iVideoModel, int i) {
        boolean z;
        VideoInfo videoInfo = null;
        if (iVideoModel == null) {
            return null;
        }
        if (i != VideoRef.TYPE_VIDEO && i != VideoRef.TYPE_AUDIO) {
            z = false;
        } else {
            z = true;
        }
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (videoInfoList != null && !videoInfoList.isEmpty()) {
            long j = 0;
            for (VideoInfo videoInfo2 : videoInfoList) {
                if (!z || videoInfo2.getMediatype() == i) {
                    int i2 = DataLoaderHelper.LJJLIL;
                    long jLJJJI = C0IQ1.LIZ.LJJJI(videoInfo2.getValueStr(15));
                    if (jLJJJI > j) {
                        videoInfo = videoInfo2;
                        j = jLJJJI;
                    }
                }
            }
        }
        return videoInfo;
    }
}
