package X;

import Y.AComparatorS67S0000000_13;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rt7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714180Rt7 {
    public static List<Long> LIZ = new ArrayList();

    public static List LIZ(long j, NLEModel nLEModel, NLETrackSlot nLETrackSlot) {
        NLETrack nLETrackLJJLIIIJJI = nLEModel.LJJLIIIJJI(nLETrackSlot);
        ArrayList arrayList = new ArrayList();
        if (nLETrackLJJLIIIJJI != null) {
            NLETrackType nLETrackTypeLJIILJJIL = C722920SHf.LJIILJJIL(nLETrackLJJLIIIJJI);
            ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
            if (arrayListLJJLIIIJL != null) {
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    Intrinsics.checkNotNull(next);
                    if (C722920SHf.LJIILJJIL(next) == NLETrackType.VIDEO) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                        while (it2.hasNext()) {
                            NLETrackSlot next2 = it2.next();
                            if (!Intrinsics.areEqual(next2, nLETrackSlot)) {
                                arrayList2.add(next2);
                            }
                        }
                        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS67S0000000_13(27));
                        int i = 0;
                        for (Object obj : listSortedWith) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            NLETrackSlot nLETrackSlot2 = (NLETrackSlot) obj;
                            NLETrackSlot nLETrackSlot3 = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(listSortedWith, i - 1);
                            if (nLETrackSlot3 != null && nLETrackSlot3.LJJJLL() != null && nLETrackSlot3.LJJJLL().LIZJ()) {
                                arrayList.add(Long.valueOf((nLETrackSlot2.LJIIJJI() + (nLETrackSlot3.LJJJLL().LIZLLL() / 2)) / 1000));
                            } else {
                                arrayList.add(Long.valueOf(nLETrackSlot2.LJIIJJI() / 1000));
                            }
                            if (nLETrackSlot2.LJJJLL() != null && nLETrackSlot2.LJJJLL().LIZJ()) {
                                arrayList.add(Long.valueOf((nLETrackSlot2.LIZLLL() - (nLETrackSlot2.LJJJLL().LIZLLL() / 2)) / 1000));
                            } else {
                                arrayList.add(Long.valueOf(nLETrackSlot2.LIZLLL() / 1000));
                            }
                            i = i2;
                        }
                    } else if (C722920SHf.LJIILJJIL(next) == nLETrackTypeLJIILJJIL) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = next.LJJLIIIJLLLLLLLZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                        ArrayList arrayList3 = new ArrayList();
                        Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                        while (it3.hasNext()) {
                            NLETrackSlot next3 = it3.next();
                            if (!Intrinsics.areEqual(next3, nLETrackSlot)) {
                                arrayList3.add(next3);
                            }
                        }
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) it4.next();
                            long j2 = 1000;
                            arrayList.add(Long.valueOf(nLETimeSpaceNode.LJIIJJI() / j2));
                            arrayList.add(Long.valueOf(nLETimeSpaceNode.LIZLLL() / j2));
                        }
                    }
                }
            }
            arrayList.add(Long.valueOf(j));
            int size = arrayList.size() - 1;
            long j3 = -1;
            while (-1 < size) {
                long jLongValue = ((Number) arrayList.get(size)).longValue();
                if (jLongValue == j3) {
                    arrayList.remove(size);
                }
                size--;
                j3 = jLongValue;
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
        return arrayList;
    }
}
