package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719500S4b {
    public static final float LIZIZ() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
    }

    public static final int LIZ(int i) {
        return (int) ((i * LIZIZ()) + 0.5f);
    }

    public static final Pair<NLETrack, NLETrackSlot> LIZJ(NLEModel nLEModel, String id) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrackSlot nLETrackSlotLJJJJZ = next.LJJJJZ(id);
            if (nLETrackSlotLJJJJZ != null) {
                return new Pair<>(next, nLETrackSlotLJJJJZ);
            }
        }
        return null;
    }
}
