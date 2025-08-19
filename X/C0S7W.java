package X;

import android.os.Bundle;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.vesdk.VETimelineParams;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0S7W, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S7W {
    public static MultiEditVideoRecordData LIZ;
    public static NLEEditorContext LIZIZ;
    public static InterfaceC744940T3x LIZJ;
    public static MultiEditVideoRecordData LIZLLL;
    public static MultiEditVideoRecordData LJ;
    public static ArrayList<TimeSpeedModelExtension> LJFF;
    public static ArrayList<TimeSpeedModelExtension> LJI;
    public static ArrayList<TimeSpeedModelExtension> LJII;
    public static AVMusic LJIIIIZZ;
    public static int LJIIIZ;
    public static String LJIIJ;
    public static boolean LJIIJJI;

    public static void LJ(long j) {
        NLEEditor nLEEditorLJIIIZ;
        MultiEditVideoRecordData multiEditVideoRecordData = LIZ;
        if (multiEditVideoRecordData != null) {
            multiEditVideoRecordData.startTime = 0L;
            multiEditVideoRecordData.endTime = j;
        }
        String str = C0S7X.LIZ;
        MultiEditVideoRecordData multiEditVideoRecordDataLIZIZ = C0S7X.LIZIZ(LIZ, null);
        C0S71.LJI(multiEditVideoRecordDataLIZIZ, 0L, j);
        List<VideoSegment> listLJ = C0S71.LJ(multiEditVideoRecordDataLIZIZ);
        InterfaceC744940T3x interfaceC744940T3x = LIZJ;
        if (interfaceC744940T3x != null) {
            interfaceC744940T3x.Fn();
        }
        MultiEditVideoRecordData multiEditVideoRecordData2 = LIZ;
        if (multiEditVideoRecordData2 != null) {
            VETimelineParams vETimelineParamsLIZLLL = C0S71.LIZLLL(multiEditVideoRecordData2);
            C720260S6z.LIZLLL(vETimelineParamsLIZLLL, listLJ);
            NLEEditorContext nLEEditorContext = LIZIZ;
            if (nLEEditorContext != null && (nLEEditorLJIIIZ = C722920SHf.LJIIIZ(nLEEditorContext)) != null) {
                C717320RyB.LIZ(nLEEditorLJIIIZ, vETimelineParamsLIZLLL);
            }
        }
    }

    public static String LIZIZ(NLEModel nLEModel) {
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLETrackSlot nLETrackSlot;
        NLESegmentAudio nLESegmentAudioDynamicCast;
        NLEResourceNode resource;
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (C721520SBv.LJIIL(nLETrack)) {
                arrayList.add(next);
            }
        }
        NLETrack nLETrack2 = (NLETrack) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (nLETrack2 != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ()) != null && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ)) != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL())) != null && (resource = nLESegmentAudioDynamicCast.getResource()) != null) {
            return resource.LJ();
        }
        return null;
    }

    public static ArrayList LIZ(List list) {
        ArrayList arrayList = new ArrayList(((ArrayList) list).size());
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = (MultiEditVideoSegmentRecordData) obj;
            ArrayList<TimeSpeedModelExtension> arrayList2 = LJII;
            TimeSpeedModelExtension timeSpeedModelExtension = null;
            if (arrayList2 != null) {
                Iterator<TimeSpeedModelExtension> it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TimeSpeedModelExtension next = it.next();
                    if (next.getVideoTimeStamp() == multiEditVideoSegmentRecordData.videoTimestamp) {
                        timeSpeedModelExtension = next;
                        break;
                    }
                }
                TimeSpeedModelExtension timeSpeedModelExtension2 = timeSpeedModelExtension;
                if (timeSpeedModelExtension2 == null) {
                    timeSpeedModelExtension2 = new TimeSpeedModelExtension();
                    timeSpeedModelExtension2.setSpeed(1.0d);
                }
                long j = multiEditVideoSegmentRecordData.endTime - multiEditVideoSegmentRecordData.startTime;
                float f = multiEditVideoSegmentRecordData.videoSpeed;
                if (f != 0.0f) {
                    timeSpeedModelExtension2.setDuration(MathKt__MathJVMKt.roundToInt(j / f));
                }
                if (timeSpeedModelExtension2.getStickerInfo() == null) {
                    timeSpeedModelExtension2.setStickerInfo(new StickerInfo());
                }
                ArrayList<TimeSpeedModelExtension> arrayList3 = LJII;
                if (arrayList3 != null && i < arrayList3.size()) {
                    TimeSpeedModelExtension timeSpeedModelExtension3 = arrayList3.get(i);
                    Bundle bundle = new Bundle();
                    bundle.putAll(timeSpeedModelExtension3.recordExtras);
                    timeSpeedModelExtension2.recordExtras.clear();
                    timeSpeedModelExtension2.recordExtras.putAll(bundle);
                }
                arrayList.add(timeSpeedModelExtension2);
            }
            i = i2;
        }
        return arrayList;
    }

    public static void LIZLLL(InterfaceC744940T3x interfaceC744940T3x) {
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataJn;
        String shootWay;
        MultiEditVideoRecordData multiEditVideoRecordDataFo;
        List<MultiEditVideoSegmentRecordData> list;
        MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData;
        String str;
        EditReportModel editReportModel;
        NLEEditorContext nLEEditorContext = LIZIZ;
        if (nLEEditorContext != null) {
            List<MultiEditVideoSegmentRecordData> list2 = C0S73.LIZJ(nLEEditorContext.getMainTrack(), C722920SHf.LJIIJ(nLEEditorContext));
            Intrinsics.checkNotNullParameter(list2, "list");
            MultiEditVideoRecordData multiEditVideoRecordData = null;
            if (interfaceC744940T3x != null && (editReportModel = interfaceC744940T3x.getEditReportModel()) != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
            if (Intrinsics.areEqual(shootWay, "others_share")) {
                Iterator it = ((ArrayList) list2).iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData2 = (MultiEditVideoSegmentRecordData) next;
                    String videoPath = multiEditVideoSegmentRecordData2.videoPath;
                    Intrinsics.checkNotNullExpressionValue(videoPath, "videoPath");
                    if (StringsKt__StringsJVMKt.startsWith(videoPath, "http", true) && (multiEditVideoRecordDataFo = interfaceC744940T3x.fo()) != null && (list = multiEditVideoRecordDataFo.segmentDataList) != null && (multiEditVideoSegmentRecordData = (MultiEditVideoSegmentRecordData) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (str = multiEditVideoSegmentRecordData.videoPath) != null) {
                        multiEditVideoSegmentRecordData2.videoPath = str;
                    }
                    i = i2;
                }
            }
            MultiEditVideoRecordData multiEditVideoRecordDataLIZ = C0S73.LIZ(list2, false);
            if (multiEditVideoRecordDataLIZ != null) {
                LJFF(multiEditVideoRecordDataLIZ, nLEEditorContext);
                multiEditVideoRecordData = multiEditVideoRecordDataLIZ;
            }
            LIZ = multiEditVideoRecordData;
            LJII = LIZ(list2);
        }
        InterfaceC744940T3x interfaceC744940T3x2 = LIZJ;
        if (interfaceC744940T3x2 != null && (multiEditVideoStatusRecordDataJn = interfaceC744940T3x2.Jn()) != null) {
            multiEditVideoStatusRecordDataJn.setMultiEditRetake(false);
        }
    }

    public static void LIZJ(NLEEditorContext editorContext, InterfaceC744940T3x model) {
        List<MultiEditVideoSegmentRecordData> list;
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        Intrinsics.checkNotNullParameter(model, "model");
        LIZIZ = editorContext;
        LIZJ = model;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataJn = model.Jn();
        if (multiEditVideoStatusRecordDataJn != null && multiEditVideoStatusRecordDataJn.curMultiEditVideoRecordData != null && !C619602Nb.LIZ(multiEditVideoStatusRecordDataJn.curMultiEditVideoRecordData.segmentDataList)) {
            LIZ = multiEditVideoStatusRecordDataJn.curMultiEditVideoRecordData;
            ArrayList<TimeSpeedModelExtension> arrayList = multiEditVideoStatusRecordDataJn.originalSegments;
            if (arrayList != null) {
                LJFF = arrayList;
                ArrayList<TimeSpeedModelExtension> arrayList2 = multiEditVideoStatusRecordDataJn.editSegments;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(arrayList);
                }
                LJII = arrayList2;
                ArrayList<TimeSpeedModelExtension> arrayList3 = multiEditVideoStatusRecordDataJn.restoreSegments;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>(LJII);
                }
                LJI = arrayList3;
            }
            MultiEditVideoRecordData multiEditVideoRecordData = multiEditVideoStatusRecordDataJn.curMultiEditVideoRecordData;
            LIZ = multiEditVideoRecordData;
            LIZLLL = C0S7X.LIZIZ(multiEditVideoRecordData, null);
            LJ = C0S7X.LIZIZ(LIZ, null);
            LJIIIIZZ = multiEditVideoStatusRecordDataJn.recordMusic;
            LJIIIZ = multiEditVideoStatusRecordDataJn.originalMusicStart;
            LJIIJJI = true;
            MultiEditVideoRecordData multiEditVideoRecordData2 = LIZ;
            if (multiEditVideoRecordData2 != null && (list = multiEditVideoRecordData2.segmentDataList) != null) {
                ArrayList<NLETrackSlot> arrayListLJJLIIJ = editorContext.getMainTrack().LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addSlotExtraIfNeeded::editSegments.size=");
                sb.append(list.size());
                sb.append(", mainTrackSlots.size=");
                sb.append(arrayListLJJLIIJ.size());
                C721270SAw.LIZIZ("RecordDataSyncManger", StringBuilderCache.release(sb));
                if (list.size() == arrayListLJJLIIJ.size()) {
                    Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        NLETrackSlot next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        NLETrackSlot nLETrackSlot = next;
                        long j = list.get(i).videoTimestamp;
                        if (j > 0) {
                            nLETrackSlot.setExtra("extra_key_video_timestamp", String.valueOf(j));
                        }
                        i = i2;
                    }
                }
            }
        }
        C701690RXo.LJ();
    }

    public static void LJFF(MultiEditVideoRecordData multiEditVideoRecordData, NLEEditorContext nLEEditorContext) {
        String str;
        String str2;
        String curRecordingDir;
        boolean z;
        String str3;
        boolean z2;
        boolean z3;
        boolean z4;
        float f;
        float f2;
        int i;
        String strLIZIZ;
        MultiEditVideoRecordData multiEditVideoRecordData2 = LIZ;
        if (multiEditVideoRecordData2 != null) {
            str = multiEditVideoRecordData2.concatVideo;
        } else {
            str = null;
        }
        multiEditVideoRecordData.concatVideo = str;
        if (multiEditVideoRecordData2 != null) {
            str2 = multiEditVideoRecordData2.concatAudio;
        } else {
            str2 = null;
        }
        multiEditVideoRecordData.concatAudio = str2;
        if (multiEditVideoRecordData2 != null) {
            curRecordingDir = multiEditVideoRecordData2.getCurRecordingDir();
        } else {
            curRecordingDir = null;
        }
        multiEditVideoRecordData.setCurRecordingDir(curRecordingDir);
        MultiEditVideoRecordData multiEditVideoRecordData3 = LIZ;
        int iLIZIZ = 0;
        if (multiEditVideoRecordData3 != null) {
            z = multiEditVideoRecordData3.hasRetake;
        } else {
            z = false;
        }
        multiEditVideoRecordData.hasRetake = z;
        if (multiEditVideoRecordData3 != null) {
            str3 = multiEditVideoRecordData3.coverPath;
        } else {
            str3 = null;
        }
        multiEditVideoRecordData.coverPath = str3;
        if (multiEditVideoRecordData3 != null) {
            z2 = multiEditVideoRecordData3.isSoundLoop;
        } else {
            z2 = false;
        }
        multiEditVideoRecordData.isSoundLoop = z2;
        if (multiEditVideoRecordData3 != null) {
            z3 = multiEditVideoRecordData3.useMusic;
        } else {
            z3 = false;
        }
        multiEditVideoRecordData.useMusic = z3;
        multiEditVideoRecordData.musicPath = LIZIZ(C722920SHf.LJIIJ(nLEEditorContext));
        MultiEditVideoRecordData multiEditVideoRecordData4 = LIZ;
        if (multiEditVideoRecordData4 != null) {
            z4 = multiEditVideoRecordData4.micMuted;
        } else {
            z4 = false;
        }
        multiEditVideoRecordData.micMuted = z4;
        float f3 = 0.0f;
        if (multiEditVideoRecordData4 != null) {
            f = multiEditVideoRecordData4.leftSlideX;
        } else {
            f = 0.0f;
        }
        multiEditVideoRecordData.leftSlideX = f;
        if (multiEditVideoRecordData4 != null) {
            f3 = multiEditVideoRecordData4.rightSlideX;
        }
        multiEditVideoRecordData.rightSlideX = f3;
        float f4 = 1.0f;
        if (multiEditVideoRecordData4 != null) {
            f2 = multiEditVideoRecordData4.originVolume;
        } else {
            f2 = 1.0f;
        }
        multiEditVideoRecordData.originVolume = f2;
        if (multiEditVideoRecordData4 != null) {
            f4 = multiEditVideoRecordData4.musicVolume;
        }
        multiEditVideoRecordData.musicVolume = f4;
        if (multiEditVideoRecordData4 != null) {
            i = multiEditVideoRecordData4.preVideoDuration;
        } else {
            i = 0;
        }
        multiEditVideoRecordData.preVideoDuration = i;
        NLEModel nLEModelLJIIJ = C722920SHf.LJIIJ(nLEEditorContext);
        MultiEditVideoRecordData multiEditVideoRecordData5 = LIZ;
        if ((multiEditVideoRecordData5 == null || (iLIZIZ = multiEditVideoRecordData5.musicDuration) <= 0) && (strLIZIZ = LIZIZ(nLEModelLJIIJ)) != null) {
            iLIZIZ = C721060SAb.LIZIZ(strLIZIZ, null);
        }
        multiEditVideoRecordData.musicDuration = iLIZIZ;
    }
}
