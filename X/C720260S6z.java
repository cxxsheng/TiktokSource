package X;

import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VETimelineParams;
import com.ss.android.vesdk.VEUtils;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720260S6z {
    public static final VEUtils.VEVideoFileInfo LIZIZ(String strInVideo) {
        Intrinsics.checkNotNullParameter(strInVideo, "strInVideo");
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(strInVideo);
        if (videoFileInfo != null && videoFileInfo.rotation % 180 != 0) {
            int i = videoFileInfo.height;
            videoFileInfo.height = videoFileInfo.width;
            videoFileInfo.width = i;
        }
        return videoFileInfo;
    }

    public static final void LIZLLL(VETimelineParams vETimelineParams, List<? extends VideoSegment> list) {
        Intrinsics.checkNotNullParameter(vETimelineParams, "<this>");
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                VideoSegment videoSegment = (VideoSegment) obj;
                vETimelineParams.vTrimIn[i] = (int) videoSegment.LJIIIIZZ();
                vETimelineParams.vTrimOut[i] = (int) videoSegment.LJ();
                vETimelineParams.rotate[i] = C1ANI.LIZJ(videoSegment.k);
                vETimelineParams.speed[i] = videoSegment.LJII();
                vETimelineParams.enable[i] = !videoSegment.j;
                i = i2;
            }
        }
    }

    public static final void LIZ(VETimelineParams vETimelineParams, List<? extends VideoSegment> list) {
        Intrinsics.checkNotNullParameter(vETimelineParams, "<this>");
        if (list != null && !list.isEmpty()) {
            int length = vETimelineParams.vTrimIn.length;
            int size = list.size() + length;
            vETimelineParams.vTrimIn = Arrays.copyOf(vETimelineParams.vTrimIn, size);
            vETimelineParams.vTrimOut = Arrays.copyOf(vETimelineParams.vTrimOut, size);
            vETimelineParams.speed = Arrays.copyOf(vETimelineParams.speed, size);
            vETimelineParams.enable = Arrays.copyOf(vETimelineParams.enable, size);
            vETimelineParams.rotate = (ROTATE_DEGREE[]) Arrays.copyOf(vETimelineParams.rotate, size);
            vETimelineParams.videoFilePaths = (String[]) Arrays.copyOf(vETimelineParams.videoFilePaths, size);
            vETimelineParams.videoFileIndex = Arrays.copyOf(vETimelineParams.videoFileIndex, size);
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                VideoSegment videoSegment = (VideoSegment) obj;
                int i3 = i + length;
                vETimelineParams.vTrimIn[i3] = (int) videoSegment.LJIIIIZZ();
                vETimelineParams.vTrimOut[i3] = (int) videoSegment.LJ();
                vETimelineParams.speed[i3] = RecordingSpeed.NORMAL.value();
                vETimelineParams.enable[i3] = true;
                vETimelineParams.rotate[i3] = ROTATE_DEGREE.ROTATE_NONE;
                vETimelineParams.videoFilePaths[i3] = videoSegment.LJI(false);
                vETimelineParams.videoFileIndex[i3] = videoSegment.a;
                i = i2;
            }
        }
    }

    public static final void LIZJ(VETimelineParams vETimelineParams, int i, VideoSegment segment) {
        boolean z;
        Intrinsics.checkNotNullParameter(vETimelineParams, "<this>");
        Intrinsics.checkNotNullParameter(segment, "segment");
        boolean[] enable = vETimelineParams.enable;
        Intrinsics.checkNotNullExpressionValue(enable, "enable");
        int length = enable.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i3 + 1;
            boolean[] zArr = vETimelineParams.enable;
            if (i == i3) {
                z = true;
            } else {
                z = false;
            }
            zArr[i3] = z;
            i2++;
            i3 = i4;
        }
        vETimelineParams.speed[i] = segment.LJII();
        vETimelineParams.vTrimIn[i] = 0;
        vETimelineParams.vTrimOut[i] = (int) segment.c;
        vETimelineParams.rotate[i] = C1ANI.LIZJ(segment.k);
    }

    public static final void LJ(VETimelineParams vETimelineParams, List<? extends VideoSegment> list, int[] vTrimInArray, int[] vTrimOutArray, float[] speedArray, int[] rotateArray) {
        Intrinsics.checkNotNullParameter(vETimelineParams, "<this>");
        Intrinsics.checkNotNullParameter(vTrimInArray, "vTrimInArray");
        Intrinsics.checkNotNullParameter(vTrimOutArray, "vTrimOutArray");
        Intrinsics.checkNotNullParameter(speedArray, "speedArray");
        Intrinsics.checkNotNullParameter(rotateArray, "rotateArray");
        if (list != null && (!list.isEmpty())) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                vETimelineParams.enable[i] = !((VideoSegment) obj).j;
                vETimelineParams.vTrimIn[i] = vTrimInArray[i];
                vETimelineParams.vTrimOut[i] = vTrimOutArray[i];
                vETimelineParams.speed[i] = speedArray[i];
                vETimelineParams.rotate[i] = C1ANI.LIZJ(rotateArray[i]);
                i = i2;
            }
        }
    }
}
