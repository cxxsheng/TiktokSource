package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702040RYx {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final String[] LJ;
    public final String[] LJFF;

    public final EditPreviewInfo LIZ(MultiEditVideoRecordData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C701980RYr c701980RYr = new C701980RYr(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
        List<MultiEditVideoSegmentRecordData> segmentDataList = data.segmentDataList;
        Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : segmentDataList) {
            if (((MultiEditVideoSegmentRecordData) obj).enable) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = (MultiEditVideoSegmentRecordData) it.next();
            String videoPath = multiEditVideoSegmentRecordData.videoPath;
            Intrinsics.checkNotNullExpressionValue(videoPath, "videoPath");
            EditVideoSegment editVideoSegment = new EditVideoSegment(videoPath, multiEditVideoSegmentRecordData.audioPath, new VideoFileInfo(multiEditVideoSegmentRecordData.width, multiEditVideoSegmentRecordData.height, multiEditVideoSegmentRecordData.videoLength / 1000, -100, 0, -1, -1, -1, -100, false, 0, 0));
            editVideoSegment.setVideoCutInfo(new VideoCutInfo(multiEditVideoSegmentRecordData.startTime, multiEditVideoSegmentRecordData.endTime, multiEditVideoSegmentRecordData.videoSpeed, multiEditVideoSegmentRecordData.rotate));
            arrayList2.add(editVideoSegment);
        }
        EditPreviewInfo editPreviewInfoLIZ = c701980RYr.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
        editPreviewInfoLIZ.setReverseAudioArray(this.LJ);
        editPreviewInfoLIZ.setReverseVideoArray(this.LJFF);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MultiRecordPreviewFactory2] previewSize: ");
        sb.append(editPreviewInfoLIZ.getPreviewWidth());
        sb.append('x');
        sb.append(editPreviewInfoLIZ.getPreviewHeight());
        sb.append(", srcWidthArray: ");
        String string = Arrays.toString(editPreviewInfoLIZ.getTotalVideoWidth());
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        sb.append(", srcHeightArray: ");
        String string2 = Arrays.toString(editPreviewInfoLIZ.getTotalVideoHeight());
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        sb.append(string2);
        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
        return editPreviewInfoLIZ;
    }

    public C702040RYx(int i, int i2, String[] strArr, String[] strArr2, int i3) {
        i = (i3 & 1) != 0 ? 0 : i;
        i2 = (i3 & 2) != 0 ? 0 : i2;
        strArr = (i3 & 16) != 0 ? null : strArr;
        strArr2 = (i3 & 32) != 0 ? null : strArr2;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = strArr;
        this.LJFF = strArr2;
    }
}
