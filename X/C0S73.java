package X;

import Y.AComparatorS67S0000000_13;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S73, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S73 {
    public static final EditVideoSegment LIZIZ(NLETrackSlot nLETrackSlot) {
        long timeClipEnd;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
        NLEResourceAV nLEResourceAVLJIJJ = NLEResourceAV.LJIJJ(nLESegmentVideoDynamicCast.getResource());
        String strLJ = nLEResourceAVLJIJJ.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
        int iLJIIIZ = (int) nLEResourceAVLJIJJ.LJIIIZ();
        int iLIZJ = (int) nLEResourceAVLJIJJ.LIZJ();
        Intrinsics.checkNotNull(nLEResourceAVLJIJJ);
        long j = 1000;
        if (nLEResourceAVLJIJJ.getDuration() / j > 0) {
            timeClipEnd = nLEResourceAVLJIJJ.getDuration() / j;
        } else {
            Intrinsics.checkNotNull(nLESegmentVideoDynamicCast);
            timeClipEnd = (nLESegmentVideoDynamicCast.getTimeClipEnd() / j) - (nLESegmentVideoDynamicCast.getTimeClipStart() / j);
        }
        EditVideoSegment editVideoSegment = new EditVideoSegment(strLJ, null, new VideoFileInfo(iLJIIIZ, iLIZJ, timeClipEnd, -100, 0, -1, -1, -1, -100, false, 0, 0));
        Intrinsics.checkNotNull(nLESegmentVideoDynamicCast);
        editVideoSegment.setVideoCutInfo(new VideoCutInfo(nLESegmentVideoDynamicCast.getTimeClipStart() / j, nLESegmentVideoDynamicCast.getTimeClipEnd() / j, nLESegmentVideoDynamicCast.getSpeed(), (int) (-nLETrackSlot.LJIIIZ())));
        return editVideoSegment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final MultiEditVideoRecordData LIZ(List<? extends MultiEditVideoSegmentRecordData> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        MultiEditVideoRecordData multiEditVideoRecordData = new MultiEditVideoRecordData();
        long j = 0;
        multiEditVideoRecordData.startTime = 0L;
        multiEditVideoRecordData.segmentDataList = list;
        multiEditVideoRecordData.setFromAdvancedEdit(true);
        for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : list) {
            long j2 = multiEditVideoSegmentRecordData.endTime - multiEditVideoSegmentRecordData.startTime;
            if (z) {
                j += j2;
            } else {
                j += (long) (j2 / multiEditVideoSegmentRecordData.videoSpeed);
            }
        }
        multiEditVideoRecordData.endTime = j;
        List<MultiEditVideoSegmentRecordData> list2 = multiEditVideoRecordData.segmentDataList;
        boolean z2 = false;
        if (list2 != null) {
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData2 = (MultiEditVideoSegmentRecordData) obj;
                multiEditVideoSegmentRecordData2.videoKey = i;
                if (z) {
                    float f = (multiEditVideoSegmentRecordData2.endTime - multiEditVideoSegmentRecordData2.startTime) * 1000;
                    multiEditVideoSegmentRecordData2.videoLength = (long) (f / multiEditVideoSegmentRecordData2.videoSpeed);
                    multiEditVideoSegmentRecordData2.audioLength = (long) (f / multiEditVideoSegmentRecordData2.audioSpeed);
                }
                i = i2;
            }
        }
        if (((ArrayList) list).size() == 1) {
            z2 = true;
        }
        multiEditVideoRecordData.isSingleVideo = z2;
        multiEditVideoRecordData.notSwapAudioAndVideoSpeed = true;
        return multiEditVideoRecordData;
    }

    public static final List<MultiEditVideoSegmentRecordData> LIZJ(NLETrack nLETrack, NLEModel nleModel) {
        boolean z;
        long j;
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList arrayList = new ArrayList();
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        for (NLETrackSlot nLETrackSlot : CollectionsKt___CollectionsKt.sortedWith(arrayListLJJLIIIJLLLLLLLZ, new AComparatorS67S0000000_13(31))) {
            Intrinsics.checkNotNull(nLETrackSlot);
            Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
            NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
            NLEResourceAV nLEResourceAVLJIJJ = NLEResourceAV.LJIJJ(nLESegmentVideoDynamicCast.getResource());
            MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = new MultiEditVideoSegmentRecordData();
            multiEditVideoSegmentRecordData.draftVideoPath = nLEResourceAVLJIJJ.LJ();
            multiEditVideoSegmentRecordData.setHasAudio(Boolean.valueOf(nLEResourceAVLJIJJ.LJJ()));
            multiEditVideoSegmentRecordData.width = (int) nLEResourceAVLJIJJ.LJIIIZ();
            multiEditVideoSegmentRecordData.height = (int) nLEResourceAVLJIJJ.LIZJ();
            long duration = nLEResourceAVLJIJJ.getDuration();
            multiEditVideoSegmentRecordData.videoLength = duration;
            multiEditVideoSegmentRecordData.audioLength = duration;
            Intrinsics.checkNotNull(nLESegmentVideoDynamicCast);
            long j2 = 1000;
            multiEditVideoSegmentRecordData.startTime = nLESegmentVideoDynamicCast.getTimeClipStart() / j2;
            multiEditVideoSegmentRecordData.endTime = nLESegmentVideoDynamicCast.getTimeClipEnd() / j2;
            multiEditVideoSegmentRecordData.videoSpeed = Math.abs(nLESegmentVideoDynamicCast.getSpeed());
            multiEditVideoSegmentRecordData.audioSpeed = Math.abs(nLESegmentVideoDynamicCast.getSpeed());
            multiEditVideoSegmentRecordData.rotate = (int) (-nLETrackSlot.LJIIIZ());
            multiEditVideoSegmentRecordData.videoPath = nLEResourceAVLJIJJ.LJ();
            if (nLESegmentVideoDynamicCast.getVolume() == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            multiEditVideoSegmentRecordData.setMute(z);
            NLETrackSlot nLETrackSlotLIZJ = C0SB1.LIZJ(nleModel, nLETrackSlot);
            if (!multiEditVideoSegmentRecordData.isMute()) {
                if (nLETrackSlotLIZJ != null) {
                    NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlotLIZJ.LJJLIIIJILLIZJL());
                    if (nLESegmentAudioDynamicCast != null) {
                        if (nLESegmentAudioDynamicCast.getRewind()) {
                            multiEditVideoSegmentRecordData.audioPath = nLESegmentAudioDynamicCast.getReversedAVFile().LJ();
                        } else {
                            multiEditVideoSegmentRecordData.audioPath = nLESegmentAudioDynamicCast.getResource().LJ();
                        }
                    }
                } else if (nLESegmentVideoDynamicCast.getRewind()) {
                    multiEditVideoSegmentRecordData.audioPath = nLESegmentVideoDynamicCast.getReversedAVFile().LJ();
                } else {
                    multiEditVideoSegmentRecordData.audioPath = nLESegmentVideoDynamicCast.getResource().LJ();
                }
            } else {
                multiEditVideoSegmentRecordData.audioPath = "";
            }
            if (nLESegmentVideoDynamicCast.getSpeed() != 1.0f) {
                multiEditVideoSegmentRecordData.withNoSpeedBoth = true;
            }
            if (nLETrackSlot.hasExtra("extra_key_video_timestamp")) {
                String extra = nLETrackSlot.getExtra("extra_key_video_timestamp");
                if (extra != null) {
                    j = Long.parseLong(extra);
                } else {
                    j = 0;
                }
                multiEditVideoSegmentRecordData.videoTimestamp = j;
            } else {
                multiEditVideoSegmentRecordData.videoTimestamp = System.currentTimeMillis();
            }
            arrayList.add(multiEditVideoSegmentRecordData);
        }
        return arrayList;
    }
}
