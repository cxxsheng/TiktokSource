package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RnA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C710490RnA {
    public static final List<NLETrack> LIZ(NLEModel nLEModel) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            if (nLETrack.getEnable()) {
                Intrinsics.checkNotNull(nLETrack);
                if (C710500RnB.LIZ(nLETrack) == NLETrackType.AUDIO && !Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "ORIGIN") && !Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "TEXT_SPEAK") && !Intrinsics.areEqual(C712030Rpe.LIZ(nLETrack), "REVERSE_AUDIO")) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }
}
