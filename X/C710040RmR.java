package X;

import Y.AComparatorS70S0000000_17;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C710040RmR {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(NLEModel nleModel) throws NumberFormatException {
        int i;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            if (nLETrack.getEnable()) {
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(C712030Rpe.LJIIL(nLETrack), "NORMAL")) {
                    arrayList.add(next);
                }
            }
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS70S0000000_17(26));
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listSortedWith.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayListLJJLIIIJLLLLLLLZ);
        }
        int i2 = -1;
        if (!arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            if (it3.hasNext()) {
                NLENode nLENode = (NLENode) it3.next();
                Intrinsics.checkNotNull(nLENode);
                String extra = nLENode.getExtra("original_effect_order");
                if (extra != null && extra.length() != 0) {
                    i2 = Integer.parseInt(extra);
                } else {
                    i2 = -1;
                }
                while (it3.hasNext()) {
                    NLENode nLENode2 = (NLENode) it3.next();
                    Intrinsics.checkNotNull(nLENode2);
                    String extra2 = nLENode2.getExtra("original_effect_order");
                    if (extra2 != null && extra2.length() != 0) {
                        i = Integer.parseInt(extra2);
                    } else {
                        i = -1;
                    }
                    if (i2 < i) {
                        i2 = i;
                    }
                }
            } else {
                throw new NoSuchElementException();
            }
        }
        return i2;
    }
}
