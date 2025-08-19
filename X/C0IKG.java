package X;

import android.text.TextUtils;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0IKG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IKG {
    public static boolean LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            TTVideoEngineLog.d("TTVideoEngine", "url null, may not use p2p");
            return false;
        }
        if (!str.contains("http://127.0.0.1") && !str.contains("mdl://")) {
            TTVideoEngineLog.d("TTVideoEngine", "url not 127 or mdl protocol, may not use p2p");
            return false;
        }
        if (!str.contains("cdn_type")) {
            TTVideoEngineLog.d("TTVideoEngine", "url not contain cdntype, may not use p2p");
            return false;
        }
        TTVideoEngineLog.d("TTVideoEngine", "url  may use p2p");
        return true;
    }

    public static Map LIZJ(VideoInfo videoInfo) {
        if (videoInfo == null || TextUtils.isEmpty(videoInfo.getValueStr(32))) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(32, videoInfo.getValueStr(32));
        return map;
    }

    public static VideoInfo LIZ(IVideoModel iVideoModel, long j) {
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (j > 0 && videoInfoList != null) {
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null && videoInfo.getMediatype() != VideoRef.TYPE_AUDIO && videoInfo.getResolution() != null && videoInfo.getValueInt(3) == j) {
                    return videoInfo;
                }
            }
            return null;
        }
        return null;
    }
}
