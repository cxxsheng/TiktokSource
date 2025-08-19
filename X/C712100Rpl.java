package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rpl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712100Rpl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(NLEModel nLEModel) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        if (nLEModel != null && (arrayListLJJLIIIJL = nLEModel.LJJLIIIJL()) != null) {
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                Intrinsics.checkNotNull(next);
                if (Intrinsics.areEqual(C712030Rpe.LIZJ(next), "cutsame")) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it2.hasNext()) {
                        NLETrackSlot next2 = it2.next();
                        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL());
                        if (nLESegmentVideoDynamicCast != null) {
                            if (nLESegmentVideoDynamicCast.getVolume() == 0.0f) {
                                Intrinsics.checkNotNull(next2);
                                C712030Rpe.LJJ("CUTSAME_MUTE", next2);
                            }
                            if (Intrinsics.areEqual(nLESegmentVideoDynamicCast.getExtra("is_mutable"), "true")) {
                                nLESegmentVideoDynamicCast.setVolume(0.0f);
                                Intrinsics.checkNotNull(next2);
                                C712030Rpe.LJJ("CUTSAME_USER", next2);
                            }
                        }
                    }
                }
            }
        }
    }

    public static void LIZIZ(NLEModel nleModel, float f) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            Intrinsics.checkNotNull(next);
            if (Intrinsics.areEqual(C712030Rpe.LIZJ(next), "cutsame")) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it2.hasNext()) {
                    NLETrackSlot next2 = it2.next();
                    NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL());
                    if (nLESegmentAudioDynamicCast != null) {
                        nLESegmentAudioDynamicCast.setVolume(f);
                    }
                    NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL());
                    if (nLESegmentVideoDynamicCast != null && Intrinsics.areEqual(nLESegmentVideoDynamicCast.getExtra("is_mutable"), "true")) {
                        nLESegmentVideoDynamicCast.setVolume(0.0f);
                        Intrinsics.checkNotNull(next2);
                        C712030Rpe.LJJ("CUTSAME_USER", next2);
                    }
                }
            }
        }
    }
}
