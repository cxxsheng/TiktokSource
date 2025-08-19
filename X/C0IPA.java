package X;

import android.text.TextUtils;
import android.util.SparseArray;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;

/* renamed from: X.0IPA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IPA {
    public static Resolution LIZ(String str) {
        for (Resolution resolution : Resolution.values()) {
            if (TextUtils.equals(str, resolution.toString(VideoRef.TYPE_VIDEO))) {
                return resolution;
            }
        }
        return Resolution.Standard;
    }

    public static String LIZIZ(int i) {
        for (Resolution resolution : Resolution.values()) {
            if (i == resolution.getIndex()) {
                return resolution.toString(VideoRef.TYPE_VIDEO);
            }
        }
        return Resolution.Standard.toString(VideoRef.TYPE_VIDEO);
    }

    public static SparseArray<VideoInfo> LIZJ(VideoRef videoRef) {
        int index;
        SparseArray<VideoInfo> sparseArray = new SparseArray<>();
        if (videoRef != null && videoRef.getVideoInfoList() != null) {
            for (VideoInfo videoInfo : videoRef.getVideoInfoList()) {
                if (videoInfo == null) {
                    index = Resolution.Undefine.getIndex();
                } else {
                    String valueStr = videoInfo.getValueStr(7);
                    Resolution[] allResolutions = Resolution.getAllResolutions();
                    int length = allResolutions.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            Resolution resolution = allResolutions[i];
                            if (resolution.toString(VideoRef.TYPE_VIDEO).equals(valueStr)) {
                                index = resolution.getIndex();
                                break;
                            }
                            i++;
                        } else {
                            index = Resolution.Undefine.getIndex();
                            break;
                        }
                    }
                }
                if (index >= 0) {
                    sparseArray.put(index, videoInfo);
                }
            }
        }
        return sparseArray;
    }
}
