package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rl9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709240Rl9 {
    public static void LIZ(boolean z, NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            Intrinsics.checkNotNullParameter(nLETrack, "<this>");
            if (Intrinsics.areEqual(nLETrack.getExtra("__Algorithm__"), "__Algorithm__")) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((NLENode) it2.next()).setEnable(z);
        }
    }
}
