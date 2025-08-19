package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.0Rm9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709860Rm9 {
    public static void LIZ(NLEModel nleModel, InterfaceC744940T3x interfaceC744940T3x) {
        String extra;
        float f;
        float volume;
        float f2;
        float volume2;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (interfaceC744940T3x == null) {
            return;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            if (!nLETrack.LJJLIIIJ()) {
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "ORIGIN") || Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "REVERSE_AUDIO")) {
                }
            }
            arrayList.add(next);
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
            Object next2 = it3.next();
            if (NLESegmentAudio.dynamicCast((NLENode) ((NLETrackSlot) next2).LJJLIIIJILLIZJL()) != null) {
                arrayList3.add(next2);
            }
        }
        NLETrack nLETrackLJII = C722920SHf.LJII(nleModel);
        if (nLETrackLJII != null) {
            extra = nLETrackLJII.getExtra("is_maintrack_mute");
        } else {
            extra = null;
        }
        boolean z = Boolean.parseBoolean(extra);
        Iterator it4 = arrayList3.iterator();
        float f3 = 0.0f;
        while (it4.hasNext()) {
            NLETrackSlot nLETrackSlot = (NLETrackSlot) it4.next();
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast != null) {
                if (z) {
                    String extra2 = nLETrackSlot.getExtra("slot_mute_volume");
                    Intrinsics.checkNotNullExpressionValue(extra2, "getExtra(...)");
                    Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(extra2);
                    if (floatOrNull != null) {
                        volume2 = floatOrNull.floatValue();
                    } else {
                        volume2 = 0.0f;
                    }
                } else {
                    volume2 = nLESegmentAudioDynamicCast.getVolume();
                }
                if (volume2 > f3) {
                    f3 = volume2;
                }
            }
        }
        if (z) {
            f = 0.0f;
        } else {
            f = f3;
        }
        interfaceC744940T3x.LIZIZ(f);
        interfaceC744940T3x.LJJIFFI().setVoiceVolumeDisable(z);
        NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
        if (nLETrackLJJJLL != null) {
            nLETrackLJJJLL.setExtra("slot_mute_volume", String.valueOf(f3));
        }
        if (!EnableEditKitAudio.LIZ()) {
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                NLETrackSlot nLETrackSlot2 = (NLETrackSlot) it5.next();
                NLESegmentAudio nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot2.LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast2 != null) {
                    if (z) {
                        String extra3 = nLETrackSlot2.getExtra("slot_mute_volume");
                        Intrinsics.checkNotNullExpressionValue(extra3, "getExtra(...)");
                        Float floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(extra3);
                        if (floatOrNull2 != null) {
                            volume = floatOrNull2.floatValue();
                        } else {
                            volume = 0.0f;
                        }
                    } else {
                        volume = nLESegmentAudioDynamicCast2.getVolume();
                    }
                    if (f3 == 0.0f) {
                        f2 = 1.0f;
                    } else {
                        f2 = volume / f3;
                    }
                    nLETrackSlot2.setExtra("multi_original_voice_rate", String.valueOf(f2));
                }
            }
        }
    }
}
