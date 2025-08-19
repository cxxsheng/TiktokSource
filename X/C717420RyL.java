package X;

import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VERecordData;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717420RyL {
    public static final VERecordData LIZ(MultiEditVideoRecordData multiEditVideoRecordData) {
        ROTATE_DEGREE rotate_degree;
        Intrinsics.checkNotNullParameter(multiEditVideoRecordData, "<this>");
        ArrayList arrayList = new ArrayList();
        for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : multiEditVideoRecordData.segmentDataList) {
            Intrinsics.checkNotNull(multiEditVideoSegmentRecordData);
            boolean z = multiEditVideoRecordData.fromCut;
            Intrinsics.checkNotNullParameter(multiEditVideoSegmentRecordData, "<this>");
            String strLIZIZ = LIZIZ(multiEditVideoSegmentRecordData.videoPath, multiEditVideoSegmentRecordData.draftVideoPath);
            String strLIZIZ2 = LIZIZ(multiEditVideoSegmentRecordData.audioPath, multiEditVideoSegmentRecordData.draftAudioPath);
            if (!z) {
                float f = multiEditVideoSegmentRecordData.videoSpeed;
                if (f != 1.0f) {
                    multiEditVideoSegmentRecordData.audioSpeed = f;
                    multiEditVideoSegmentRecordData.videoSpeed = 1.0f;
                }
            }
            long j = 1000;
            VERecordData.VERecordSegmentData vERecordSegmentData = new VERecordData.VERecordSegmentData(strLIZIZ, multiEditVideoSegmentRecordData.videoLength, strLIZIZ2, multiEditVideoSegmentRecordData.audioLength, multiEditVideoSegmentRecordData.audioSpeed, multiEditVideoSegmentRecordData.startTime * j, multiEditVideoSegmentRecordData.endTime * j, true);
            int i = multiEditVideoSegmentRecordData.rotate;
            if (i != 90) {
                if (i != 180) {
                    if (i != 270) {
                        rotate_degree = ROTATE_DEGREE.ROTATE_NONE;
                    } else {
                        rotate_degree = ROTATE_DEGREE.ROTATE_270;
                    }
                } else {
                    rotate_degree = ROTATE_DEGREE.ROTATE_180;
                }
            } else {
                rotate_degree = ROTATE_DEGREE.ROTATE_90;
            }
            vERecordSegmentData.mRotate = rotate_degree;
            vERecordSegmentData.mVideoSpeed = multiEditVideoSegmentRecordData.videoSpeed;
            arrayList.add(vERecordSegmentData);
        }
        VERecordData vERecordData = new VERecordData(arrayList, multiEditVideoRecordData.useMusic);
        vERecordData.concatVideo = multiEditVideoRecordData.concatVideo;
        vERecordData.concatAudio = multiEditVideoRecordData.concatAudio;
        return vERecordData;
    }

    public static final String LIZIZ(String str, String str2) {
        if (!FileUtils.LIZ(str2)) {
            return str;
        }
        if (new File(str).length() < new File(str2).length()) {
            return str2;
        }
        return str;
    }
}
