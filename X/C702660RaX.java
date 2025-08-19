package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RaX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702660RaX {
    public static final String LIZ(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "" : "16-9" : "1-1" : "9-16";
    }

    public static final String LIZIZ(int i, VideoPublishEditModel model) {
        List<MultiEditVideoSegmentRecordData> list;
        MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData;
        Intrinsics.checkNotNullParameter(model, "model");
        MultiEditVideoRecordData curMultiEditVideoRecordData = model.getCurMultiEditVideoRecordData();
        int i2 = 0;
        if (curMultiEditVideoRecordData != null && (list = curMultiEditVideoRecordData.segmentDataList) != null && (multiEditVideoSegmentRecordData = list.get(0)) != null) {
            i2 = multiEditVideoSegmentRecordData.rotate;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "";
                }
                if (numValueOf == null) {
                    return "16-9";
                }
                if (numValueOf.intValue() != 90 && numValueOf.intValue() != 270) {
                    return "16-9";
                }
                return "9-16";
            }
            return "1-1";
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 90 || numValueOf.intValue() == 270) {
                return "16-9";
            }
            return "9-16";
        }
        return "9-16";
    }
}
