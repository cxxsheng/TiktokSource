package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IPJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IPJ {
    public final VideoModel LIZ;
    public final Map<String, Object> LIZIZ;

    public C0IPJ(VideoModel videoModel, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        this.LIZ = videoModel;
        this.LIZIZ = map;
        videoModel.getVideoRefStr(2);
    }

    public final String LIZIZ(long j, List<String> definitions) {
        float networkSpeedFromPredictor;
        Intrinsics.checkNotNullParameter(definitions, "definitions");
        if (j <= 0 || definitions.isEmpty()) {
            return null;
        }
        if (TTVideoEngine.getNetworkSpeedFromPredictor() > 0.0f) {
            networkSpeedFromPredictor = TTVideoEngine.getNetworkSpeedFromPredictor();
        } else {
            C0IT3.LIZ().getClass();
            if (C0IT3.LIZJ > 0.0d) {
                C0IT3.LIZ().getClass();
                float f = 1000;
                networkSpeedFromPredictor = ((float) C0IT3.LIZJ) * f * f;
            }
            return null;
        }
        if (networkSpeedFromPredictor > 0.0f) {
            return LIZ((int) ((networkSpeedFromPredictor * j) / 1000), definitions);
        }
        return null;
    }

    public final String LIZ(int i, List<String> definitions) {
        List<VideoInfo> videoInfoList;
        VideoInfo videoInfo;
        Map<String, Object> mediaInfo;
        Resolution resolution;
        Object next;
        Intrinsics.checkNotNullParameter(definitions, "definitions");
        if (i <= 0 || definitions.isEmpty() || (videoInfoList = this.LIZ.getVideoInfoList()) == null || videoInfoList.isEmpty()) {
            return null;
        }
        Iterator<T> it = definitions.iterator();
        while (true) {
            if (it.hasNext()) {
                Object next2 = it.next();
                Intrinsics.checkNotNullExpressionValue(videoInfoList, "videoInfoList");
                Iterator<T> it2 = videoInfoList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        VideoInfo videoInfo2 = (VideoInfo) next;
                        if (Intrinsics.areEqual(videoInfo2.mDefinition, next2) || Intrinsics.areEqual(videoInfo2.getResolution().toString(), next2)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                videoInfo = (VideoInfo) next;
                if (videoInfo != null && videoInfo.mBitrate <= i) {
                    break;
                }
            } else {
                videoInfo = null;
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findBestResolutionByMaxBitrate: bestVideoInfo=");
        if (videoInfo != null) {
            mediaInfo = videoInfo.toMediaInfo();
        } else {
            mediaInfo = null;
        }
        sb.append(mediaInfo);
        StringBuilderCache.release(sb);
        if (videoInfo == null || (resolution = videoInfo.getResolution()) == null) {
            return null;
        }
        return resolution.toString();
    }
}
