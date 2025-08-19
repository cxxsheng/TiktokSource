package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rpp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712140Rpp {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJIIL(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (nleModel.hasExtra("model_extra_is_audio_deleted") && Boolean.parseBoolean(nleModel.getExtra("model_extra_is_audio_deleted"))) {
            return true;
        }
        return false;
    }

    public static boolean LJIILJJIL(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (nleModel.hasExtra("model_extra_is_audio_edit_location") && Boolean.parseBoolean(nleModel.getExtra("model_extra_is_audio_edit_location"))) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (nleModel.LJJJLL().hasExtra("track_extra_is_import_from_album") && Boolean.parseBoolean(nleModel.LJJJLL().getExtra("track_extra_is_import_from_album"))) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIIZZ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        List<NLETrack> listLJFF = C721520SBv.LJFF(nleModel);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJFF) {
            NLENode nLENode = (NLENode) obj;
            if (nLENode.hasExtra("track_extra_is_fade") && Boolean.parseBoolean(nLENode.getExtra("track_extra_is_fade"))) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    public static boolean LJIIIZ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (nleModel.LJJJLL().hasExtra("track_extra_is_adjust_range") && Boolean.parseBoolean(nleModel.LJJJLL().getExtra("track_extra_is_adjust_range"))) {
            return true;
        }
        return false;
    }

    public static boolean LJIIJJI(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        List<NLETrack> listLJFF = C721520SBv.LJFF(nleModel);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJFF) {
            NLENode nLENode = (NLENode) obj;
            if (nLENode.hasExtra("track_extra_is_audio_adjust_duration") && Boolean.parseBoolean(nLENode.getExtra("track_extra_is_audio_adjust_duration"))) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    public static boolean LJIILIIL(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        List<NLETrack> listLJFF = C721520SBv.LJFF(nleModel);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJFF) {
            NLENode nLENode = (NLENode) obj;
            if (nLENode.hasExtra("track_extra_is_audio_divided") && Boolean.parseBoolean(nLENode.getExtra("track_extra_is_audio_divided"))) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    public static boolean LJIILL(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        List<NLETrack> listLJFF = C721520SBv.LJFF(nleModel);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJFF) {
            NLENode nLENode = (NLENode) obj;
            if (nLENode.hasExtra("track_extra_is_audio_edit_speed") && Boolean.parseBoolean(nLENode.getExtra("track_extra_is_audio_edit_speed"))) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    public static boolean LJIILLIIL(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        List<NLETrack> listLJFF = C721520SBv.LJFF(nleModel);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJFF) {
            NLENode nLENode = (NLENode) obj;
            if (nLENode.hasExtra("track_extra_is_audio_edit_volume") && Boolean.parseBoolean(nLENode.getExtra("track_extra_is_audio_edit_volume"))) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    public static boolean LJIJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (nleModel.LJJJLL().hasExtra("track_extra_is_rotated") && Boolean.parseBoolean(nleModel.LJJJLL().getExtra("track_extra_is_rotated"))) {
            return true;
        }
        return false;
    }

    public static boolean LJIJI(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (nleModel.LJJJLL().hasExtra("track_extra_is_video_adjust_duration") && Boolean.parseBoolean(nleModel.LJJJLL().getExtra("track_extra_is_video_adjust_duration"))) {
            return true;
        }
        return false;
    }

    public static boolean LJIJJLI(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (nleModel.LJJJLL().hasExtra("model_extra_is_video_deleted") && Boolean.parseBoolean(nleModel.LJJJLL().getExtra("model_extra_is_video_deleted"))) {
            return true;
        }
        return false;
    }

    public static boolean LJIL(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (nleModel.LJJJLL().hasExtra("track_extra_is_video_divided") && Boolean.parseBoolean(nleModel.LJJJLL().getExtra("track_extra_is_video_divided"))) {
            return true;
        }
        return false;
    }

    public static boolean LJJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (nleModel.LJJJLL().hasExtra("track_extra_is_video_edit_location") && Boolean.parseBoolean(nleModel.LJJJLL().getExtra("track_extra_is_video_edit_location"))) {
            return true;
        }
        return false;
    }

    public static boolean LJJI(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (nleModel.LJJJLL().hasExtra("track_extra_is_video_edit_speed") && Boolean.parseBoolean(nleModel.LJJJLL().getExtra("track_extra_is_video_edit_speed"))) {
            return true;
        }
        return false;
    }

    public static boolean LJJIFFI(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (nleModel.LJJJLL().hasExtra("track_extra_is_video_edit_volume") && Boolean.parseBoolean(nleModel.LJJJLL().getExtra("track_extra_is_video_edit_volume"))) {
            return true;
        }
        return false;
    }

    public static String LIZJ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        switch (string.hashCode()) {
            case -1351083873:
                if (!string.equals("volume_panel")) {
                    return "general";
                }
                return "volume_panel";
            case -1276722084:
                if (!string.equals("audio_desalination")) {
                    return "general";
                }
                return "fade_panel";
            case -1070482478:
                if (!string.equals("adjust_range_panel")) {
                    return "general";
                }
                return "range_panel";
            case -461965916:
                if (!string.equals("speed_normal_panel")) {
                    return "general";
                }
                return "speed_panel";
            case 1487905689:
                if (!string.equals("video_transition")) {
                    return "general";
                }
                return "transfer_panel";
            default:
                return "general";
        }
    }

    public static Pair LJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        int size = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ().size();
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            NLETrackSlot nLETrackSlot = next;
            Intrinsics.checkNotNull(nLETrackSlot);
            if (C721520SBv.LJIILL(nLETrackSlot)) {
                arrayList.add(next);
            }
        }
        int size2 = arrayList.size();
        return new Pair(Integer.valueOf(size - size2), Integer.valueOf(size2));
    }

    public static boolean LJI(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList arrayList = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (C721520SBv.LJIILIIL(nLETrack)) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it3.hasNext()) {
                NLETrackSlot next2 = it3.next();
                if (next2.hasExtra("slot_extra_music_id")) {
                    String extra = next2.getExtra("slot_extra_music_id");
                    Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                    arrayList.add(extra);
                }
            }
        }
        return !arrayList.isEmpty();
    }

    public static boolean LJII(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            NLETrackSlot nLETrackSlot = next;
            if (nLETrackSlot.hasExtra("slot_extra_transition_effect_id")) {
                String extra = nLETrackSlot.getExtra("slot_extra_transition_effect_id");
                Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                if (extra.length() > 0) {
                    arrayList.add(next);
                }
            }
        }
        return !arrayList.isEmpty();
    }

    public static boolean LJIIJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (!LJIIIZ(nleModel) && !LJIL(nleModel) && !LJIILIIL(nleModel) && !LJJI(nleModel) && !LJIILL(nleModel) && !LJJIFFI(nleModel) && !LJIILLIIL(nleModel) && !LJIJ(nleModel) && !LJIIZILJ(nleModel) && !LJIJJLI(nleModel) && !LJIIL(nleModel) && !LJIIIIZZ(nleModel) && !LJIJI(nleModel) && !LJIIJJI(nleModel) && !LJJ(nleModel) && !LJIILJJIL(nleModel) && !LJFF(nleModel) && !LJII(nleModel) && !LJI(nleModel)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIZILJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIIJLLLLLLLZ, 10));
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            arrayList.add(NLESegmentVideo.dynamicCast((NLENode) it.next().LJJLIIIJILLIZJL()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((NLESegmentAudio) next).getRewind()) {
                arrayList2.add(next);
            }
        }
        return !arrayList2.isEmpty();
    }

    public static boolean LJIJJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (!LJFF(nleModel) && !LJII(nleModel) && !LJIIIZ(nleModel) && !LJIIZILJ(nleModel) && !LJIJI(nleModel) && !LJIJJLI(nleModel) && !LJIL(nleModel) && !LJJ(nleModel) && !LJJI(nleModel) && !LJJIFFI(nleModel)) {
            return false;
        }
        return true;
    }

    public static Map LIZIZ(NLEModel nleModel) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18;
        Object obj19;
        Object obj20;
        Object obj21;
        Object obj22;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        NLESegmentEffect nLESegmentEffectLIZLLL;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Pair pairLJ = LJ(nleModel);
        int iIntValue = ((Number) pairLJ.getFirst()).intValue();
        int iIntValue2 = ((Number) pairLJ.getSecond()).intValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zLJIIIZ = LJIIIZ(nleModel);
        String str = ProfileManager.VERSION;
        if (!zLJIIIZ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_adjust_range", obj);
        if (!LJIL(nleModel)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_video_divided", obj2);
        if (!LJIILIIL(nleModel)) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_audio_divided", obj3);
        if (!LJJI(nleModel)) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_video_edit_speed", obj4);
        if (!LJIILL(nleModel)) {
            obj5 = "0";
        } else {
            obj5 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_audio_edit_speed", obj5);
        if (!LJJIFFI(nleModel)) {
            obj6 = "0";
        } else {
            obj6 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_video_edit_volume", obj6);
        if (!LJIILLIIL(nleModel)) {
            obj7 = "0";
        } else {
            obj7 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_audio_edit_volume", obj7);
        if (!LJIJ(nleModel)) {
            obj8 = "0";
        } else {
            obj8 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_rotated", obj8);
        if (!LJIIZILJ(nleModel)) {
            obj9 = "0";
        } else {
            obj9 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_played_backwards", obj9);
        if (!LJIJJLI(nleModel)) {
            obj10 = "0";
        } else {
            obj10 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_video_deleted", obj10);
        if (!LJIIL(nleModel)) {
            obj11 = "0";
        } else {
            obj11 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_audio_deleted", obj11);
        if (!LJIIIIZZ(nleModel)) {
            obj12 = "0";
        } else {
            obj12 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_fade", obj12);
        if (!LJIJI(nleModel)) {
            obj13 = "0";
        } else {
            obj13 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_video_adjust_duration", obj13);
        if (!LJIIJJI(nleModel)) {
            obj14 = "0";
        } else {
            obj14 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_audio_adjust_duration", obj14);
        if (!LJJ(nleModel)) {
            obj15 = "0";
        } else {
            obj15 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_video_edit_location", obj15);
        if (!LJIILJJIL(nleModel)) {
            obj16 = "0";
        } else {
            obj16 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_audio_edit_location", obj16);
        if (!LJFF(nleModel)) {
            obj17 = "0";
        } else {
            obj17 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_add_material", obj17);
        if (!LJII(nleModel)) {
            obj18 = "0";
        } else {
            obj18 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_add_transfer", obj18);
        if (!LJI(nleModel)) {
            obj19 = "0";
        } else {
            obj19 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_add_music", obj19);
        if (!LJIIJ(nleModel)) {
            obj20 = "0";
        } else {
            obj20 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit", obj20);
        if (!LJIJJ(nleModel)) {
            obj21 = "0";
        } else {
            obj21 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_video_advanced_edit", obj21);
        if (!LJIILJJIL(nleModel) && !LJI(nleModel) && !LJIIJJI(nleModel) && !LJIIL(nleModel) && !LJIILIIL(nleModel) && !LJIILL(nleModel) && !LJIILLIIL(nleModel)) {
            obj22 = "0";
        } else {
            obj22 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_audio_advanced_edit", obj22);
        if (!LJIJJ(nleModel)) {
            str = "0";
        }
        linkedHashMap.put("is_use_trim", str);
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        int duration = 0;
        while (it.hasNext()) {
            NLETrackSlot slot = it.next();
            Intrinsics.checkNotNull(slot);
            Intrinsics.checkNotNullParameter(slot, "slot");
            duration += (int) (slot.getDuration() / 1000);
        }
        linkedHashMap.put("material_duration", String.valueOf(duration));
        linkedHashMap.put("video_cnt", String.valueOf(iIntValue));
        linkedHashMap.put("pic_cnt", String.valueOf(iIntValue2));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it2 = arrayListLJJLIIIJL.iterator();
        while (it2.hasNext()) {
            NLETrack next = it2.next();
            NLETrack nLETrack = next;
            if (nLETrack.LJJJZ() == NLETrackType.EFFECT) {
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(C712030Rpe.LJIIL(nLETrack), "NORMAL_ADV")) {
                    arrayList.add(next);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = ((NLETrack) it3.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
            NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ2);
            if (nLETrackSlot != null && (nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL()) != null && (nLESegmentEffectLIZLLL = NLESegmentEffect.LIZLLL(nLESegmentLJJLIIIJILLIZJL)) != null) {
                arrayList2.add(nLESegmentEffectLIZLLL);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            arrayList3.add(((NLESegmentEffect) it4.next()).LJII());
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            arrayList4.add(C712030Rpe.LJII((NLESegmentEffect) it5.next()));
        }
        linkedHashMap2.put("advanced_effect_list", CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        linkedHashMap2.put("advanced_effect_id_list", CollectionsKt___CollectionsKt.joinToString$default(arrayList4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        linkedHashMap.putAll(linkedHashMap2);
        return linkedHashMap;
    }

    public static int LIZ(NLEModel nleModel, NLETrackType materialType) {
        Intrinsics.checkNotNullParameter(materialType, "materialType");
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        int i = C713040RrH.LIZIZ[materialType.ordinal()];
        if (i != 1) {
            int size = 0;
            if (i != 2) {
                return 0;
            }
            Iterator<T> it = C721520SBv.LJFF(nleModel).iterator();
            while (it.hasNext()) {
                size += ((NLETrack) it.next()).LJJLIIJ().size();
            }
            return size;
        }
        return nleModel.LJJJLL().LJJLIIJ().size();
    }

    public static String LIZLLL(NLEModel nleModel, NLETrackSlot slot) {
        NLEResType nLEResTypeLJIIIIZZ;
        NLEResourceNode resource;
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLESegment nLESegmentLJJLIIIJILLIZJL = slot.LJJLIIIJILLIZJL();
        if (nLESegmentLJJLIIIJILLIZJL == null || (resource = nLESegmentLJJLIIIJILLIZJL.getResource()) == null || (nLEResTypeLJIIIIZZ = resource.LJIIIIZZ()) == null) {
            nLEResTypeLJIIIIZZ = NLEResType.NONE;
        }
        int i = C713040RrH.LIZJ[nLEResTypeLJIIIIZZ.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        TrackPanelSlotType trackPanelSlotTypeLIZIZ = ADVEditorExtKt.LIZIZ(nleModel, slot);
                        if (trackPanelSlotTypeLIZIZ != null) {
                            switch (C713040RrH.LIZ[trackPanelSlotTypeLIZIZ.ordinal()]) {
                                case -1:
                                case 1:
                                    return "unknown";
                                case 0:
                                default:
                                    throw new NoWhenBranchMatchedException();
                                case 2:
                                    return "prop";
                                case 3:
                                    return "text";
                                case 4:
                                case 6:
                                    return "subtitle";
                                case 5:
                                    return "effect";
                            }
                        }
                        return "unknown";
                    }
                    return UGCMonitor.TYPE_PHOTO;
                }
                return "sound_effect";
            }
            return "audio";
        }
        return UGCMonitor.TYPE_VIDEO;
    }
}
