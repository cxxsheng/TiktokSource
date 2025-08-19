package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RmF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709920RmF {
    public static final NLETrack LIZ(NLEModel nLEModel, NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        Intrinsics.checkNotNullParameter(slot, "slot");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (next.LJJLJ() == NLETrackType.VIDEO) {
                ArrayList<NLETrackSlot> arrayListLJJLJLI = next.LJJLJLI();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLJLI, "getVideoEffects(...)");
                Iterator<NLETrackSlot> it2 = arrayListLJJLJLI.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(it2.next().getName(), slot.getName())) {
                        return next;
                    }
                }
            } else if (next.LJJLJ() == NLETrackType.EFFECT) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it3.hasNext()) {
                    if (Intrinsics.areEqual(it3.next().getName(), slot.getName())) {
                        return next;
                    }
                }
            } else {
                continue;
            }
        }
        return null;
    }
}
