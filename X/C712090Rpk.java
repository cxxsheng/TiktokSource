package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentMV;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackMV;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.0Rpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712090Rpk extends AbstractC712450RqK {
    public final C712680Rqh LIZIZ;

    public C712090Rpk(C712680Rqh params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC712450RqK
    public final void LIZJ(NLEEditor nleEditor) {
        float f;
        float fFloatValue;
        NLETrack next;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        C712680Rqh c712680Rqh = this.LIZIZ;
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next2 = it.next();
            NLETrack nLETrack = next2;
            if (!nLETrack.LJJLIIIJ()) {
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "ORIGIN") || Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "REVERSE_AUDIO")) {
                }
            }
            arrayList.add(next2);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayListLJJLIIIJLLLLLLLZ);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next3 = it3.next();
            if (NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) next3).LJJLIIIJILLIZJL()) != null) {
                arrayList3.add(next3);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.find slots ");
        sb.append(arrayList3.size());
        sb.append(' ');
        LJFF(StringBuilderCache.release(sb));
        ArrayList<NLETrack> arrayListLJJLIIIJL2 = nleEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
        ArrayList arrayList4 = new ArrayList();
        Iterator<NLETrack> it4 = arrayListLJJLIIIJL2.iterator();
        while (it4.hasNext()) {
            NLETrack next4 = it4.next();
            NLETrack nLETrack2 = next4;
            Intrinsics.checkNotNull(nLETrack2);
            if (Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack2), "ORIGIN_VOICE_CONVERSION")) {
                arrayList4.add(next4);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = ((NLETrack) it5.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList5, arrayListLJJLIIIJLLLLLLLZ2);
        }
        if (!arrayList5.isEmpty()) {
            LJFF(" 1.1.find ORIGIN_VOICE_CONVERSION slots, so return");
        } else {
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                NLETrackSlot nLETrackSlot = (NLETrackSlot) it6.next();
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast != null) {
                    if (nLETrackSlot.hasExtra("multi_original_voice_rate")) {
                        String extra = nLETrackSlot.getExtra("multi_original_voice_rate");
                        Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                        Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(extra);
                        if (floatOrNull != null) {
                            fFloatValue = floatOrNull.floatValue();
                        } else {
                            fFloatValue = 1.0f;
                        }
                        f = c712680Rqh.LIZ * fFloatValue;
                    } else {
                        f = c712680Rqh.LIZ;
                    }
                    nLESegmentAudioDynamicCast.setVolume(f);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" 2.updateslot  ");
                    sb2.append(nLETrackSlot.getUUID());
                    sb2.append(" slot");
                    LJFF(StringBuilderCache.release(sb2));
                }
            }
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL3 = nleEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL3, "getTracks(...)");
        ArrayList arrayList6 = new ArrayList();
        Iterator<NLETrack> it7 = arrayListLJJLIIIJL3.iterator();
        while (it7.hasNext()) {
            NLETrack next5 = it7.next();
            NLETrack nLETrack3 = next5;
            Intrinsics.checkNotNull(nLETrack3);
            if (Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack3), "KTV_VOICE")) {
                arrayList6.add(next5);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator it8 = arrayList6.iterator();
        while (it8.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ3 = ((NLETrack) it8.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ3, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList7, arrayListLJJLIIIJLLLLLLLZ3);
        }
        ArrayList arrayList8 = new ArrayList();
        Iterator it9 = arrayList7.iterator();
        while (it9.hasNext()) {
            NLESegmentAudio nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) it9.next()).LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast2 != null) {
                arrayList8.add(nLESegmentAudioDynamicCast2);
            }
        }
        Iterator it10 = arrayList8.iterator();
        while (it10.hasNext()) {
            ((NLESegmentAudio) it10.next()).setVolume(this.LIZIZ.LIZ);
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL4 = nleEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL4, "getTracks(...)");
        Iterator<NLETrack> it11 = arrayListLJJLIIIJL4.iterator();
        while (true) {
            if (it11.hasNext()) {
                next = it11.next();
                if (NLETrackMV.LJLJJLL(next) != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack4 = next;
        if (nLETrack4 != null && (arrayListLJJLIIJ = nLETrack4.LJJLIIJ()) != null) {
            ArrayList arrayList9 = new ArrayList();
            Iterator<NLETrackSlot> it12 = arrayListLJJLIIJ.iterator();
            while (it12.hasNext()) {
                NLESegmentMV nLESegmentMVLIZ = NLESegmentMV.LIZ(it12.next().LJJLIIIJILLIZJL());
                if (nLESegmentMVLIZ != null) {
                    arrayList9.add(nLESegmentMVLIZ);
                }
            }
            Iterator it13 = arrayList9.iterator();
            while (it13.hasNext()) {
                NLESegmentMV nLESegmentMV = (NLESegmentMV) it13.next();
                nLESegmentMV.setVolume(this.LIZIZ.LIZ);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" 2 update mv ");
                sb3.append(nLESegmentMV.getUUID());
                LJFF(StringBuilderCache.release(sb3));
            }
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL5 = nleEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL5, "getTracks(...)");
        ArrayList arrayList10 = new ArrayList();
        Iterator<NLETrack> it14 = arrayListLJJLIIIJL5.iterator();
        while (it14.hasNext()) {
            NLETrack next6 = it14.next();
            NLETrack nLETrack5 = next6;
            Intrinsics.checkNotNull(nLETrack5);
            if (Intrinsics.areEqual(C712030Rpe.LIZJ(nLETrack5), "cutsame")) {
                arrayList10.add(next6);
            }
        }
        ArrayList arrayList11 = new ArrayList();
        Iterator it15 = arrayList10.iterator();
        while (it15.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ4 = ((NLETrack) it15.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ4, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList11, arrayListLJJLIIIJLLLLLLLZ4);
        }
        ArrayList arrayList12 = new ArrayList();
        Iterator it16 = arrayList11.iterator();
        while (it16.hasNext()) {
            Object next7 = it16.next();
            if (NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) next7).LJJLIIIJILLIZJL()) != null) {
                arrayList12.add(next7);
            }
        }
        Iterator it17 = arrayList12.iterator();
        while (it17.hasNext()) {
            NLETrackSlot nLETrackSlot2 = (NLETrackSlot) it17.next();
            NLESegmentAudio nLESegmentAudioDynamicCast3 = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot2.LJJLIIIJILLIZJL());
            Intrinsics.checkNotNull(nLETrackSlot2);
            if (!Intrinsics.areEqual(C712030Rpe.LIZIZ(nLETrackSlot2), "CUTSAME_USER") && !Intrinsics.areEqual(C712030Rpe.LIZIZ(nLETrackSlot2), "CUTSAME_MUTE")) {
                nLESegmentAudioDynamicCast3.setVolume(this.LIZIZ.LIZ);
            } else {
                nLESegmentAudioDynamicCast3.setVolume(0.0f);
            }
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL6 = nleEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL6, "getTracks(...)");
        ArrayList arrayList13 = new ArrayList();
        Iterator<NLETrack> it18 = arrayListLJJLIIIJL6.iterator();
        while (it18.hasNext()) {
            NLETrack next8 = it18.next();
            NLETrack nLETrack6 = next8;
            Intrinsics.checkNotNull(nLETrack6);
            if (Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack6), "VOICE_PUBLISH")) {
                arrayList13.add(next8);
            }
        }
        ArrayList arrayList14 = new ArrayList();
        Iterator it19 = arrayList13.iterator();
        while (it19.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ5 = ((NLETrack) it19.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ5, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList14, arrayListLJJLIIIJLLLLLLLZ5);
        }
        ArrayList arrayList15 = new ArrayList();
        Iterator it20 = arrayList14.iterator();
        while (it20.hasNext()) {
            NLESegmentAudio nLESegmentAudioDynamicCast4 = NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) it20.next()).LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast4 != null) {
                arrayList15.add(nLESegmentAudioDynamicCast4);
            }
        }
        Iterator it21 = arrayList15.iterator();
        while (it21.hasNext()) {
            ((NLESegmentAudio) it21.next()).setVolume(this.LIZIZ.LIZ);
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL7 = nleEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL7, "getTracks(...)");
        ArrayList arrayList16 = new ArrayList();
        Iterator<NLETrack> it22 = arrayListLJJLIIIJL7.iterator();
        while (it22.hasNext()) {
            NLETrack next9 = it22.next();
            NLETrack nLETrack7 = next9;
            Intrinsics.checkNotNull(nLETrack7);
            if (Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack7), "ORIGIN_VOICE_CONVERSION")) {
                arrayList16.add(next9);
            }
        }
        ArrayList arrayList17 = new ArrayList();
        Iterator it23 = arrayList16.iterator();
        while (it23.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ6 = ((NLETrack) it23.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ6, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList17, arrayListLJJLIIIJLLLLLLLZ6);
        }
        ArrayList arrayList18 = new ArrayList();
        Iterator it24 = arrayList17.iterator();
        while (it24.hasNext()) {
            NLESegmentAudio nLESegmentAudioDynamicCast5 = NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) it24.next()).LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast5 != null) {
                arrayList18.add(nLESegmentAudioDynamicCast5);
            }
        }
        Iterator it25 = arrayList18.iterator();
        while (it25.hasNext()) {
            ((NLESegmentAudio) it25.next()).setVolume(this.LIZIZ.LIZ);
        }
    }
}
