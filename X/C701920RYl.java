package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.ToolsRecordRatioChangeSurfaceSize;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701920RYl {
    public static void LIZJ(ShortVideoContext shortVideoContext) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator<TimeSpeedModelExtension> it = shortVideoContext.LIZLLL().iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            if (next.getBubbleTexts() != null) {
                linkedHashSet.addAll(next.getBubbleTexts());
            }
            if (next.getARTexts() != null) {
                linkedHashSet2.addAll(next.getARTexts());
                if (linkedHashSet.size() == 0) {
                    linkedHashSet.addAll(next.getARTexts());
                }
            }
        }
        shortVideoContext.C4.clear();
        shortVideoContext.x4.clear();
        shortVideoContext.C4.addAll(linkedHashSet);
        shortVideoContext.x4.addAll(linkedHashSet2);
    }

    public static List LIZIZ(ShortVideoContext shortVideoContext, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (AVChallenge aVChallenge : shortVideoContext.LJIJI()) {
            if (aVChallenge != null) {
                linkedHashSet.add(aVChallenge);
            }
        }
        AVChallenge aVChallenge2 = C701580RXd.LIZ;
        if (aVChallenge2 != null) {
            linkedHashSet.add(aVChallenge2);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension timeSpeedModelExtension = (TimeSpeedModelExtension) it.next();
            if (!C676810QZw.LIZ(timeSpeedModelExtension.getHashtag())) {
                for (AVChallenge aVChallenge3 : timeSpeedModelExtension.getHashtag()) {
                    if (TextUtils.isEmpty(aVChallenge3.cid)) {
                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("try to add challenge, but cid is null ,name:");
                        sb.append(aVChallenge3.challengeName);
                        sb.append(",stickerId:");
                        sb.append(aVChallenge3.stickerId);
                        C1G59.LJI(c1776250wDM, StringBuilderCache.release(sb));
                    }
                    linkedHashSet.add(aVChallenge3);
                }
            }
        }
        linkedHashSet.removeAll(Collections.singleton(null));
        if (shortVideoContext.u1) {
            linkedHashSet.remove(shortVideoContext.LJIJ());
        }
        return new ArrayList(linkedHashSet);
    }

    public static EditPreviewInfo LIZ(ShortVideoContext shortVideoContext, MultiEditVideoStatusRecordData multiEditVideoStatusRecordData, String str, String str2, Float f) {
        int i;
        int i2;
        String str3;
        VideoFileInfo videoFileInfo;
        int width;
        int height;
        Float f2;
        int i3;
        DuetContext duetContext;
        if (multiEditVideoStatusRecordData != null) {
            int i4 = shortVideoContext.b.d;
            if (shortVideoContext.LJLLLL() && (duetContext = shortVideoContext.b.s) != null && Intrinsics.areEqual(duetContext.o, "horizontal")) {
                i = shortVideoContext.b.e / 2;
            } else {
                i = shortVideoContext.b.e;
            }
            if (!shortVideoContext.LJLLLL() && ((i3 = shortVideoContext.N6) == 90 || i3 == 270)) {
                i2 = i;
            } else {
                i2 = i4;
                i4 = i;
            }
            C701940RYn c701940RYn = new C701940RYn(i2, i4, f);
            MultiEditVideoRecordData data = multiEditVideoStatusRecordData.curMultiEditVideoRecordData;
            Intrinsics.checkNotNullParameter(data, "data");
            C701980RYr c701980RYr = new C701980RYr(i2, i4, 0L, 0L);
            List<MultiEditVideoSegmentRecordData> segmentDataList = data.segmentDataList;
            Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(segmentDataList, 10));
            for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : segmentDataList) {
                if ((C0RD4.LIZ() || (ToolsRecordRatioChangeSurfaceSize.LIZ() && (f2 = c701940RYn.LIZJ) != null && !Intrinsics.areEqual(f2, 0.5625f))) && (str3 = multiEditVideoSegmentRecordData.videoPath) != null && str3.length() != 0) {
                    VideoFileInfo videoFileInfoLJIIL = EditPageModelExtension.LJIIL(multiEditVideoSegmentRecordData.videoPath);
                    if (videoFileInfoLJIIL.getWidth() != 0) {
                        width = videoFileInfoLJIIL.getWidth();
                    } else {
                        width = c701940RYn.LIZ;
                    }
                    if (videoFileInfoLJIIL.getHeight() != 0) {
                        height = videoFileInfoLJIIL.getHeight();
                    } else {
                        height = c701940RYn.LIZIZ;
                    }
                    videoFileInfo = new VideoFileInfo(width, height, multiEditVideoSegmentRecordData.videoLength / 1000, -100, 0, -1, -1, -1, -100, false, 0, 0);
                } else {
                    videoFileInfo = new VideoFileInfo(c701940RYn.LIZ, c701940RYn.LIZIZ, multiEditVideoSegmentRecordData.videoLength / 1000, -100, 0, -1, -1, -1, -100, false, 0, 0);
                }
                String videoPath = multiEditVideoSegmentRecordData.videoPath;
                Intrinsics.checkNotNullExpressionValue(videoPath, "videoPath");
                EditVideoSegment editVideoSegment = new EditVideoSegment(videoPath, multiEditVideoSegmentRecordData.audioPath, videoFileInfo);
                editVideoSegment.setVideoCutInfo(new VideoCutInfo(0L, multiEditVideoSegmentRecordData.videoLength / 1000, multiEditVideoSegmentRecordData.videoSpeed, 0));
                arrayList.add(editVideoSegment);
            }
            EditPreviewInfo editPreviewInfoLIZ = c701980RYr.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[MultiRecordPreviewFactory] previewSize: ");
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
        return new C701970RYq(0, 0, 15).LIZ(new EditVideoSegment(str, str2, EditPageModelExtension.LJIIL(str)));
    }
}
