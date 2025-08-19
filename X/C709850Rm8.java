package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rm8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709850Rm8 {
    public static final /* synthetic */ int LIZ = 0;

    public static NLEModel LIZ(NLEModel originNLEModel, String str) {
        Intrinsics.checkNotNullParameter(originNLEModel, "originNLEModel");
        if (!Intrinsics.areEqual(str, (Object) null)) {
            return originNLEModel;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = originNLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            if (!nLETrack.hasExtra("business") && nLETrack.LJJLJ() != NLETrackType.MV) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            originNLEModel.LJJLIIIJLLLLLLLZ((NLETrack) it2.next());
        }
        return originNLEModel;
    }
}
