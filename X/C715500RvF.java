package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackDurationType;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RvF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715500RvF {
    public static final /* synthetic */ int LIZ = 0;

    public static NLEEditor LIZ(List nleStrings, List switchPoints) {
        long jLJIIJJI;
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(nleStrings, "nleStrings");
        Intrinsics.checkNotNullParameter(switchPoints, "switchPoints");
        int i = C715510RvG.LIZ;
        NLEEditor nLEEditor = new NLEEditor();
        nLEEditor.LJIIIZ().LJJLIIJ(0.5625f);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(nleStrings, 10));
        Iterator it = nleStrings.iterator();
        while (it.hasNext()) {
            arrayList.add(C0SR6.LIZ((String) it.next()));
        }
        NLEModel nLEModelLJIIIZ = nLEEditor.LJIIIZ();
        nLEModelLJIIIZ.LJJLL(NLETrackDurationType.NLEDurationType_Fixed);
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIL(true);
        nLEModelLJIIIZ.LJJJIL();
        nLEModelLJIIIZ.LJJJI(nLETrack);
        long j = 0;
        if (!switchPoints.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            int i2 = 0;
            long j2 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PackEditor packEditor = (PackEditor) next;
                long jIntValue = ((Number) switchPoints.get(i2)).intValue() - j2;
                ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) packEditor.LJIIJ().LLJ())).LJIIJJI(((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) packEditor.LJIIJ().LLJ())).LJJIJ().getSpeedInTrack(), 0L, jIntValue, 0L, jIntValue, "flatMapNLEModel");
                j2 += jIntValue;
                i2 = i3;
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((PackEditor) it3.next()).LIZ);
        }
        Iterator it4 = arrayList2.iterator();
        long j3 = 0;
        while (it4.hasNext()) {
            NLEEditor nLEEditor2 = (NLEEditor) it4.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLEEditor2.LJIIIZ().LJJJLL().LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            Iterator<NLETrackSlot> it5 = arrayListLJJLIIJ.iterator();
            long jLIZIZ2 = 0;
            while (it5.hasNext()) {
                NLETrackSlot nLETrackSlotLJJJJL = NLETrackSlot.LJJJJL(it5.next().deepClone());
                nLETrackSlotLJJJJL.LJJIJLIJ(nLETrackSlotLJJJJL.LJIIJJI() + j3);
                nLETrackSlotLJJJJL.LJJIII(nLETrackSlotLJJJJL.LIZIZ() + j3);
                nLEModelLJIIIZ.LJJJLL().LJJJJ(nLETrackSlotLJJJJL);
                jLIZIZ2 += nLETrackSlotLJJJJL.LIZIZ() - nLETrackSlotLJJJJL.LJIIJJI();
            }
            ArrayList<NLETrack> arrayListLJJLIIIJL = nLEEditor2.LJIIIZ().LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            ArrayList arrayList3 = new ArrayList();
            Iterator<NLETrack> it6 = arrayListLJJLIIIJL.iterator();
            while (it6.hasNext()) {
                NLETrack next2 = it6.next();
                if (!next2.LJJLIIIJ()) {
                    arrayList3.add(next2);
                }
            }
            Iterator it7 = arrayList3.iterator();
            while (it7.hasNext()) {
                NLETrack nLETrackLJJJJLI = NLETrack.LJJJJLI(((NLENode) it7.next()).deepClone());
                ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLETrackLJJJJLI.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
                Iterator<NLETrackSlot> it8 = arrayListLJJLIIJ2.iterator();
                while (it8.hasNext()) {
                    NLETrackSlot next3 = it8.next();
                    if (next3.LJIIJJI() < j) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ3 = nLEEditor2.LJIIIZ().LJJJLL().LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ3, "getSortedSlots(...)");
                        jLJIIJJI = ((NLETimeSpaceNode) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIJ3)).LJIIJJI();
                    } else {
                        jLJIIJJI = next3.LJIIJJI();
                    }
                    next3.LJJIJLIJ(jLJIIJJI + j3);
                    if (next3.LIZIZ() < 0) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ4 = nLEEditor2.LJIIIZ().LJJJLL().LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ4, "getSortedSlots(...)");
                        jLIZIZ = ((NLETimeSpaceNode) CollectionsKt___CollectionsKt.last((List) arrayListLJJLIIJ4)).LIZIZ();
                    } else {
                        jLIZIZ = next3.LIZIZ();
                    }
                    next3.LJJIII(jLIZIZ + j3);
                    j = 0;
                }
                nLEModelLJIIIZ.LJJJI(nLETrackLJJJJLI);
            }
            j3 += jLIZIZ2;
        }
        nLEEditor.LIZJ();
        nLEEditor.LJFF();
        return nLEEditor;
    }
}
