package X;

import com.bytedance.creationkit.jni.EffectSlotType;
import com.bytedance.creationkit.jni.NPNLEExtraKeyDefinition;
import com.bytedance.creationkit.jni.SlotChangeInfo;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.creationkit.jni.TrackChangeType;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DiffType;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sg0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731530Sg0 {
    public static final List<String> LIZIZ(ArrayList<TrackChangeInfo> arrayList) {
        if (!ExtensionKt.LJIIJ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<TrackChangeInfo> it = arrayList.iterator();
            while (it.hasNext()) {
                TrackChangeInfo next = it.next();
                if (next.getTrackType() == NLETrackType.VIDEO) {
                    arrayList3.add(next);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((TrackChangeInfo) it2.next()).getNewTrack().LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
                while (it3.hasNext()) {
                    String uuid = it3.next().getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                    arrayList2.add(uuid);
                }
            }
        }
        return arrayList2;
    }

    public static final List<String> LIZJ(ArrayList<TrackChangeInfo> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<TrackChangeInfo> it = arrayList.iterator();
            while (it.hasNext()) {
                TrackChangeInfo next = it.next();
                TrackChangeInfo trackChangeInfo = next;
                if (trackChangeInfo.getTrackType() == NLETrackType.VIDEO && trackChangeInfo.getChangeType() == TrackChangeType.ADD) {
                    arrayList3.add(next);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((TrackChangeInfo) it2.next()).getNewTrack().LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
                while (it3.hasNext()) {
                    String uuid = it3.next().getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                    arrayList2.add(uuid);
                }
            }
        }
        return arrayList2;
    }

    public static final Pair<List<String>, List<String>> LJ(ArrayList<TrackChangeInfo> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (arrayList != null) {
            ArrayList arrayList4 = new ArrayList();
            Iterator<TrackChangeInfo> it = arrayList.iterator();
            while (it.hasNext()) {
                TrackChangeInfo next = it.next();
                if (next.getTrackType() == NLETrackType.AUDIO) {
                    arrayList4.add(next);
                }
            }
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                TrackChangeInfo trackChangeInfo = (TrackChangeInfo) it2.next();
                ArrayList<NLETrackSlot> arrayListLJJLIIJ = trackChangeInfo.getNewTrack().LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
                while (it3.hasNext()) {
                    NLETrackSlot next2 = it3.next();
                    Intrinsics.checkNotNull(next2);
                    if (C712030Rpe.LJIJJ(next2) != null) {
                        String uuid = next2.getUUID();
                        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                        arrayList2.add(uuid);
                        String trackID = trackChangeInfo.getTrackID();
                        Intrinsics.checkNotNullExpressionValue(trackID, "getTrackID(...)");
                        arrayList3.add(trackID);
                    }
                }
            }
        }
        return TuplesKt.to(arrayList2, arrayList3);
    }

    public static final List<VeDiffInfo> LIZLLL(ArrayList<TrackChangeInfo> arrayList) {
        int i;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<TrackChangeInfo> it = arrayList.iterator();
            while (it.hasNext()) {
                TrackChangeInfo next = it.next();
                if (next.getTrackType() == NLETrackType.STICKER) {
                    arrayList3.add(next);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                ArrayList<SlotChangeInfo> slotChangeInfos = ((TrackChangeInfo) it2.next()).getSlotChangeInfos();
                Intrinsics.checkNotNullExpressionValue(slotChangeInfos, "getSlotChangeInfos(...)");
                Iterator<SlotChangeInfo> it3 = slotChangeInfos.iterator();
                while (it3.hasNext()) {
                    SlotChangeInfo next2 = it3.next();
                    C433200Grz c433200Grz = C433200Grz.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getDiffInfos effectSlotInfo type: ");
                    sb.append(next2.getEffectSlotInfo().getType());
                    C1G59.LIZJ(c433200Grz, StringBuilderCache.release(sb));
                    EffectSlotType type = next2.getEffectSlotInfo().getType();
                    if (type == null) {
                        i = -1;
                    } else {
                        i = C732010Sgm.LIZ[type.ordinal()];
                    }
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4 && C238300pG.LIZ) {
                                    String slotID = next2.getEffectSlotInfo().getSlotID();
                                    Intrinsics.checkNotNullExpressionValue(slotID, "getSlotID(...)");
                                    arrayList2.add(new VeDiffInfo("", slotID, DataBindingBizType.TYPE_NEW_TEXT_TEMPLATE, DiffType.ADD, null, null));
                                }
                            } else if (C240200pZ.LIZ) {
                                String slotID2 = next2.getEffectSlotInfo().getSlotID();
                                Intrinsics.checkNotNullExpressionValue(slotID2, "getSlotID(...)");
                                arrayList2.add(new VeDiffInfo("", slotID2, DataBindingBizType.TYPE_TEXT_TEMPLATE, DiffType.ADD, null, null));
                            }
                        } else {
                            String slotID3 = next2.getEffectSlotInfo().getSlotID();
                            Intrinsics.checkNotNullExpressionValue(slotID3, "getSlotID(...)");
                            arrayList2.add(new VeDiffInfo("", slotID3, DataBindingBizType.TYPE_TEXT_TEMPLATE, DiffType.ADD, null, null));
                        }
                    } else {
                        String slotID4 = next2.getEffectSlotInfo().getSlotID();
                        Intrinsics.checkNotNullExpressionValue(slotID4, "getSlotID(...)");
                        arrayList2.add(new VeDiffInfo("", slotID4, DataBindingBizType.TYPE_INFO_STICKER, DiffType.ADD, null, null));
                    }
                }
                arrayList4.add(Unit.INSTANCE);
            }
        }
        return arrayList2;
    }

    public static final void LIZ(NLEModel nleModel, ArrayList<TrackChangeInfo> arrayList) {
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        String uuid;
        String strLJIJJLI;
        String extra;
        String strLJIJJLI2;
        String uuid2;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (arrayList == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (next.LJJLJ() == NLETrackType.AUDIO) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((NLETrack) it2.next()).LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
            while (it3.hasNext()) {
                NLETrackSlot next2 = it3.next();
                Intrinsics.checkNotNull(next2);
                String strLJIJJ = C712030Rpe.LJIJJ(next2);
                if (strLJIJJ != null) {
                    linkedHashMap.put(strLJIJJ, next2);
                    C433200Grz c433200Grz = C433200Grz.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tts volume: ");
                    NLESegment nLESegmentLJJLIIIJILLIZJL2 = next2.LJJLIIIJILLIZJL();
                    Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL2, "getMainSegment(...)");
                    sb.append(C721520SBv.LJIIJ(nLESegmentLJJLIIIJILLIZJL2));
                    C1G59.LIZJ(c433200Grz, StringBuilderCache.release(sb));
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            C1G59.LIZJ(C433200Grz.LIZIZ, "no tts track return");
            return;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL2 = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
        ArrayList arrayList3 = new ArrayList();
        Iterator<NLETrack> it4 = arrayListLJJLIIIJL2.iterator();
        while (it4.hasNext()) {
            NLETrack next3 = it4.next();
            if (next3.LJJLJ() == NLETrackType.STICKER) {
                arrayList3.add(next3);
            }
        }
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it5.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it6 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it6.hasNext()) {
                NLETrackSlot next4 = it6.next();
                Set setKeySet = linkedHashMap.keySet();
                Intrinsics.checkNotNull(next4);
                boolean zContains = CollectionsKt___CollectionsKt.contains(setKeySet, C712030Rpe.LJIJJ(next4));
                C433200Grz c433200Grz2 = C433200Grz.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uuid:");
                sb2.append(next4.getUUID());
                sb2.append(" find bind tts: ");
                sb2.append(zContains);
                sb2.append("，bind id: ");
                sb2.append(C712030Rpe.LJIJJ(next4));
                C1G59.LIZJ(c433200Grz2, StringBuilderCache.release(sb2));
                if (zContains) {
                    NLETrackSlot nLETrackSlot = (NLETrackSlot) linkedHashMap.get(C712030Rpe.LJIJJ(next4));
                    String extra2 = null;
                    if (nLETrackSlot != null) {
                        nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
                    } else {
                        nLESegmentLJJLIIIJILLIZJL = null;
                    }
                    NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL);
                    if (nLESegmentAudioDynamicCast != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("uuid:");
                        sb3.append(next4.getUUID());
                        sb3.append(" readTextAudioSlotUUid:");
                        if (nLETrackSlot != null) {
                            uuid = nLETrackSlot.getUUID();
                        } else {
                            uuid = null;
                        }
                        sb3.append(uuid);
                        sb3.append(" duration:");
                        sb3.append(nLESegmentAudioDynamicCast.getDuration());
                        sb3.append(" speakId:");
                        if (nLETrackSlot != null) {
                            strLJIJJLI = C712030Rpe.LJIJJLI(nLETrackSlot);
                        } else {
                            strLJIJJLI = null;
                        }
                        sb3.append(strLJIJJLI);
                        sb3.append(" filePath:");
                        sb3.append(nLESegmentAudioDynamicCast.getResource().LJ());
                        sb3.append(" slot_id:");
                        if (nLETrackSlot != null) {
                            extra = nLETrackSlot.getExtra(NPNLEExtraKeyDefinition.ORIGINAL_PRESET_SLOT_ID());
                        } else {
                            extra = null;
                        }
                        sb3.append(extra);
                        C1G59.LIZJ(c433200Grz2, StringBuilderCache.release(sb3));
                        next4.setExtra("TEXT_TEMPLATE_BIZ_KEY_HAS_READ_TEXT_AUDIO", "true");
                        next4.setExtra("TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_DURATION", String.valueOf(nLESegmentAudioDynamicCast.getDuration() / 1000));
                        String str = "";
                        if (nLETrackSlot == null || (strLJIJJLI2 = C712030Rpe.LJIJJLI(nLETrackSlot)) == null) {
                            strLJIJJLI2 = "";
                        }
                        next4.setExtra("TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_SPEAKER_ID", strLJIJJLI2);
                        if (nLETrackSlot == null || (uuid2 = nLETrackSlot.getUUID()) == null) {
                            uuid2 = "";
                        }
                        next4.setExtra("TEXT_TEMPLATE_BIZ_KEY_READ_TEXT_AUDIO_TRACK_UUID", uuid2);
                        String strLJIJJ2 = C712030Rpe.LJIJJ(next4);
                        if (strLJIJJ2 == null) {
                            strLJIJJ2 = "";
                        }
                        next4.setExtra("TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_TTS_BIND_ID", strLJIJJ2);
                        if (nLETrackSlot != null) {
                            extra2 = nLETrackSlot.getExtra(NPNLEExtraKeyDefinition.ORIGINAL_PRESET_SLOT_ID());
                        }
                        next4.setExtra("TEXT_TEMPLATE_BIZ_KEY_TEMPLATE_SLOT_ID", extra2);
                        String strLJ = nLESegmentAudioDynamicCast.getResource().LJ();
                        if (strLJ != null) {
                            str = strLJ;
                        }
                        next4.setExtra("TEXT_TEMPLATE_BIZ_KEY_NLE_TRACK_AUDIO_FILE_PATH", str);
                    }
                }
            }
        }
    }
}
