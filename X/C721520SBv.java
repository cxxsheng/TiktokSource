package X;

import Y.AComparatorS70S0000000_17;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721520SBv {
    public static final long LJJ(long j) {
        return TimeUnit.MILLISECONDS.toMicros(j);
    }

    public static final boolean LJIILJJIL(NLETrackSlot nLETrackSlot) {
        if (nLETrackSlot == null || NLESegmentEffect.LIZLLL(nLETrackSlot.LJJLIIIJILLIZJL()) == null) {
            return false;
        }
        return true;
    }

    public static final boolean LJIJI(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        return Intrinsics.areEqual(LJIIIZ(nLETrack), "sticker");
    }

    public static final float LIZ(NLESegmentVideo nLESegmentVideo) {
        Intrinsics.checkNotNullParameter(nLESegmentVideo, "<this>");
        if (nLESegmentVideo.getCurveAveSpeed() == 1.0d) {
            return nLESegmentVideo.getAbsSpeed();
        }
        return (float) nLESegmentVideo.getCurveAveSpeed();
    }

    public static final String LJIIIZ(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        String extra = nLETrack.getExtra("track_type");
        Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
        return extra;
    }

    public static final float LJIIJ(NLESegment nLESegment) {
        Intrinsics.checkNotNullParameter(nLESegment, "<this>");
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegment);
        if (nLESegmentVideoDynamicCast != null) {
            return nLESegmentVideoDynamicCast.getVolume();
        }
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLESegment);
        if (nLESegmentAudioDynamicCast != null) {
            return nLESegmentAudioDynamicCast.getVolume();
        }
        return 1.0f;
    }

    public static final boolean LJIIJJI(NLETrack nLETrack) {
        if (nLETrack == null) {
            return false;
        }
        NLETrackType nLETrackTypeLJJLJ = nLETrack.LJJLJ();
        NLETrackType nLETrackType = NLETrackType.AUDIO;
        if (nLETrackTypeLJJLJ != nLETrackType && nLETrack.LJJJZ() != nLETrackType) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIL(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        if (C722920SHf.LJIILJJIL(nLETrack) == NLETrackType.AUDIO && Intrinsics.areEqual(nLETrack.getExtra("AudioTrackType"), "BGM")) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILIIL(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        if (C722920SHf.LJIILJJIL(nLETrack) == NLETrackType.AUDIO && Intrinsics.areEqual(nLETrack.getExtra("AudioTrackType"), "EDITOR_MUSIC")) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILLIIL(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        if (C722920SHf.LJIILJJIL(nLETrack) == NLETrackType.AUDIO && Intrinsics.areEqual(nLETrack.getExtra("AudioTrackType"), "ORIGIN")) {
            return true;
        }
        return false;
    }

    public static final boolean LJIJ(NLETrackSlot nLETrackSlot) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        if (NLESegmentTextSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL()) != null) {
            return true;
        }
        return false;
    }

    public static final boolean LJIJJ(NLETrack nLETrack) {
        if (nLETrack == null) {
            return false;
        }
        NLETrackType nLETrackTypeLJJLJ = nLETrack.LJJLJ();
        NLETrackType nLETrackType = NLETrackType.VIDEO;
        if (nLETrackTypeLJJLJ != nLETrackType && nLETrack.LJJJZ() != nLETrackType) {
            return false;
        }
        return true;
    }

    public static final List<NLETrack> LJII(NLEModel nLEModel) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        List<NLETrack> listLJFF = LJFF(nLEModel);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJFF) {
            if (((NLETrack) obj).LJJLIIIJLLLLLLLZ().size() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final boolean LJIILL(NLETrackSlot nLETrackSlot) {
        NLEResType nLEResTypeLJIIIIZZ;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
        if (nLESegmentVideoDynamicCast == null) {
            return false;
        }
        NLEResourceAV aVFile = nLESegmentVideoDynamicCast.getAVFile();
        if (aVFile != null) {
            nLEResTypeLJIIIIZZ = aVFile.LJIIIIZZ();
        } else {
            nLEResTypeLJIIIIZZ = null;
        }
        if (nLEResTypeLJIIIIZZ != NLEResType.IMAGE) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIZILJ(NLETrackSlot nLETrackSlot) {
        NLEResType nLEResTypeLJIIIIZZ;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
        if (nLESegmentAudioDynamicCast == null) {
            return false;
        }
        NLEResourceNode resource = nLESegmentAudioDynamicCast.getResource();
        if (resource != null) {
            nLEResTypeLJIIIIZZ = resource.LJIIIIZZ();
        } else {
            nLEResTypeLJIIIIZZ = null;
        }
        if (nLEResTypeLJIIIIZZ != NLEResType.SOUND) {
            return false;
        }
        return true;
    }

    public static final int LJJI(NLEModel nLEModel) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        if (TextUtils.isEmpty(nLEModel.getExtra("track_layer"))) {
            return 0;
        }
        String extra = nLEModel.getExtra("track_layer");
        Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
        return Integer.parseInt(extra);
    }

    public static final List<NLETrack> LJFF(NLEModel nLEModel) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        if (nLEModel.LJJLIIIJL() == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            if (nLETrack.getEnable()) {
                Intrinsics.checkNotNull(nLETrack);
                NLETrackType nLETrackTypeLJIILJJIL = C722920SHf.LJIILJJIL(nLETrack);
                NLETrackType nLETrackType = NLETrackType.AUDIO;
                if (nLETrackTypeLJIILJJIL == nLETrackType && !LJIILLIIL(nLETrack) && (C722920SHf.LJIILJJIL(nLETrack) != nLETrackType || !Intrinsics.areEqual(nLETrack.getExtra("AudioTrackType"), "TEXT_SPEAK"))) {
                    if (C722920SHf.LJIILJJIL(nLETrack) != nLETrackType || !Intrinsics.areEqual(nLETrack.getExtra("AudioTrackType"), "REVERSE_AUDIO")) {
                        arrayList.add(next);
                    }
                }
            }
        }
        return arrayList;
    }

    public static final NLESegmentTextSticker LJI(NLEEditorContext nLEEditorContext) {
        NLETrackSlot selectedTrackSlot;
        NLETrackSlot nLETrackSlotLJIJ;
        Intrinsics.checkNotNullParameter(nLEEditorContext, "<this>");
        if (nLEEditorContext.isCoverMode()) {
            NLETrack nLETrackLJIIZILJ = C722920SHf.LJIIZILJ(nLEEditorContext);
            if (nLETrackLJIIZILJ == null || (nLETrackSlotLJIJ = C722920SHf.LJIJ(nLEEditorContext)) == null || !LJIJI(nLETrackLJIIZILJ)) {
                return null;
            }
            return NLESegmentTextSticker.LJIIIZ(nLETrackSlotLJIJ.LJJLIIIJILLIZJL());
        }
        NLETrack selectedTrack = nLEEditorContext.getSelectedTrack();
        if (selectedTrack == null || (selectedTrackSlot = nLEEditorContext.getSelectedTrackSlot()) == null || !LJIJI(selectedTrack)) {
            return null;
        }
        return NLESegmentTextSticker.LJIIIZ(selectedTrackSlot.LJJLIIIJILLIZJL());
    }

    public static final void LJIJJLI(NLETrack nLETrack, String trackType) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        Intrinsics.checkNotNullParameter(trackType, "trackType");
        nLETrack.setExtra("track_type", trackType);
    }

    public static final C0LYG LIZIZ(FragmentActivity context, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        return C0MCY.LIZ.LIZLLL(context, path);
    }

    public static final void LJIL(NLESegment nLESegment, float f) {
        Intrinsics.checkNotNullParameter(nLESegment, "<this>");
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegment);
        if (nLESegmentVideoDynamicCast != null) {
            nLESegmentVideoDynamicCast.setVolume(f);
        }
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLESegment);
        if (nLESegmentAudioDynamicCast != null) {
            nLESegmentAudioDynamicCast.setVolume(f);
        }
    }

    public static NLETrackSlot LJIIIIZZ(NLEModel nLEModel, String slotId) {
        NLETrack next;
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LJJJJZ(slotId) != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack = next;
        if (nLETrack == null) {
            return null;
        }
        return nLETrack.LJJJJZ(slotId);
    }

    public static final int LIZLLL(long j, NLEModel nLEModel) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            if (!nLETrack.LJJLIIIJ()) {
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(LJIIIZ(nLETrack), "audio")) {
                    arrayList.add(next);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it2.next();
            if (linkedHashMap.get(Integer.valueOf(nLETrack2.LIZJ())) == null) {
                linkedHashMap.put(Integer.valueOf(nLETrack2.LIZJ()), new ArrayList());
            }
            List list = (List) linkedHashMap.get(Integer.valueOf(nLETrack2.LIZJ()));
            if (list != null) {
                ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack2.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                list.addAll(arrayListLJJLIIJ);
            }
        }
        Iterator it3 = MapsKt__MapsJVMKt.toSortedMap(linkedHashMap, new Comparator() { // from class: X.02Cn
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Integer num = (Integer) obj2;
                int iIntValue = ((Integer) obj).intValue();
                Intrinsics.checkNotNull(num);
                return iIntValue - num.intValue();
            }
        }).entrySet().iterator();
        int i = 0;
        while (it3.hasNext()) {
            Object value = ((Map.Entry) it3.next()).getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            boolean z = true;
            for (NLETimeSpaceNode nLETimeSpaceNode : (Iterable) value) {
                if (nLETimeSpaceNode.LJIIJJI() >= j || nLETimeSpaceNode.LIZIZ() > j) {
                    z = false;
                }
            }
            if (z) {
                break;
            }
            i++;
        }
        return Math.max(0, i);
    }

    public static final int LJ(NLEModel nLEModel, String trackType) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        Intrinsics.checkNotNullParameter(trackType, "trackType");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            if (!nLETrack.LJJLIIIJ()) {
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(LJIIIZ(nLETrack), trackType)) {
                    arrayList.add(next);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        int iLIZJ = -1;
        while (it2.hasNext()) {
            NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) it2.next();
            if (nLETimeSpaceNode.LIZJ() > iLIZJ) {
                iLIZJ = nLETimeSpaceNode.LIZJ();
            }
        }
        int i = iLIZJ + 1;
        ArrayList<NLETrack> arrayListLJJLIIIJL2 = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it3 = arrayListLJJLIIIJL2.iterator();
        while (it3.hasNext()) {
            NLETrack next2 = it3.next();
            NLETrack nLETrack2 = next2;
            if (!nLETrack2.LJJLIIIJ()) {
                Intrinsics.checkNotNull(nLETrack2);
                if (Intrinsics.areEqual(LJIIIZ(nLETrack2), trackType)) {
                    arrayList2.add(next2);
                }
            }
        }
        for (NLETrack nLETrack3 : CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS70S0000000_17(50))) {
            if (nLETrack3.LJJLIIIJLLLLLLLZ().size() == 0) {
                nLEModel.LJJLIIIJLLLLLLLZ(nLETrack3);
                return nLETrack3.LIZJ();
            }
        }
        return i;
    }

    public static final C0LYG LIZJ(String path, NLEResType nleType, FragmentActivity context) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(nleType, "nleType");
        Intrinsics.checkNotNullParameter(context, "context");
        int[] iArr = C712710Rqk.LIZ;
        nleType.ordinal();
        return LIZIZ(context, path);
    }
}
