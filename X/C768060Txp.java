package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Txp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768060Txp {
    public static NLETrackSlot LIZ(NLEModel nleModel) {
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJJI = nleModel.LJJJJI("brush_track_key", "brush_track_tag");
        if (nLETrackLJJJJI != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJJI.LJJLIIIJLLLLLLLZ()) != null) {
            return (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJLLLLLLLZ, 0);
        }
        return null;
    }
}
