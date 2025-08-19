package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Roh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711440Roh {
    public static final void LIZJ(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        nLETrack.setExtra("__DEFAULT__", "__DEFAULT__");
    }

    public static final NLETrackSlot LIZ(NLEModel workingModel, String uuid) {
        Intrinsics.checkNotNullParameter(workingModel, "workingModel");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        ArrayList<NLETrack> arrayListLJJLIIIJL = workingModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "workingModel.tracks");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it.next().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "track.slots");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it2.hasNext()) {
                NLETrackSlot next = it2.next();
                if (Intrinsics.areEqual(next.getUUID(), uuid)) {
                    return next;
                }
            }
        }
        return null;
    }

    public static final Pair<NLETrack, NLETrackSlot> LIZIZ(NLEModel workingModel, String uuid) {
        Intrinsics.checkNotNullParameter(workingModel, "workingModel");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        ArrayList<NLETrack> arrayListLJJLIIIJL = workingModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "workingModel.tracks");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "track.slots");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it2.hasNext()) {
                NLETrackSlot next2 = it2.next();
                if (Intrinsics.areEqual(next2.getUUID(), uuid)) {
                    return new Pair<>(next, next2);
                }
            }
        }
        return null;
    }
}
