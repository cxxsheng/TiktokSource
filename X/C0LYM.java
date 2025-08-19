package X;

import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LYM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LYM implements C0LVP {
    public final C0LYN a;
    public final Function1<C548150LVa, Unit> b;
    public Map<NLETrackSlot, Set<C0LVS>> c;
    public List<? extends NLETrackSlot> d;
    public final String e;

    @Override // X.C0LVP
    public final String getTag() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.HashSet, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Iterable, java.lang.Object, java.util.Collection, java.util.Set] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.util.Set] */
    @Override // X.C0LVP
    public final C0LVZ LJIILL() {
        ?? linkedHashSet;
        int i;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C560230LrO c560230LrOLIZ = this.a.LIZ();
        int iLIZLLL = c560230LrOLIZ.LIZLLL();
        int iLIZJ = c560230LrOLIZ.LIZJ();
        float fLIZIZ = (iLIZLLL - iLIZJ) / c560230LrOLIZ.LIZIZ();
        float fLIZIZ2 = (iLIZJ * 2) / c560230LrOLIZ.LIZIZ();
        float fLIZ = c560230LrOLIZ.LIZ() / c560230LrOLIZ.LIZIZ();
        int i2 = 0;
        for (Object obj : this.d) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NLETrackSlot nLETrackSlot = (NLETrackSlot) obj;
            if (nLETrackSlot.LJJLIIIJILLIZJL().getType() == NLEResType.VIDEO) {
                float fLJIIJJI = nLETrackSlot.LJIIJJI() / 1000.0f;
                long j = 1000;
                NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                float fMax = Math.max(fLJIIJJI, fLIZIZ - fLIZIZ2);
                float fMin = Math.min((nLETrackSlot.getDuration() / j) + fLJIIJJI, (2 * fLIZIZ2) + fLIZIZ);
                String strLIZJ = C548350LVu.LIZJ(nLETrackSlot);
                long jLIZIZ = C548350LVu.LIZIZ(strLIZJ);
                int iLIZ = C548350LVu.LIZ(((int) nLESegmentVideoDynamicCast.getTimeClipStart()) / 1000);
                long duration = nLESegmentVideoDynamicCast.getResource().getDuration() / j;
                if (iLIZ > duration) {
                    iLIZ = (int) duration;
                }
                if (fMin <= fMax) {
                    linkedHashSet = SetsKt__SetsKt.mutableSetOf(new C0LVS(iLIZ, jLIZIZ, 2, strLIZJ, false));
                } else {
                    float f = fLIZIZ + fLIZIZ2;
                    float timeClipStart = nLESegmentVideoDynamicCast.getTimeClipStart() / j;
                    Intrinsics.checkNotNull(nLESegmentVideoDynamicCast);
                    float fLIZ2 = fLJIIJJI - (timeClipStart / C721520SBv.LIZ(nLESegmentVideoDynamicCast));
                    float f2 = fLIZ2;
                    while (true) {
                        float f3 = f2 + fLIZ;
                        if (f3 >= fMax) {
                            break;
                        }
                        f2 = f3;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Float.valueOf(f2));
                    while (true) {
                        f2 += fLIZ;
                        if (f2 > fMin) {
                            break;
                        }
                        arrayList.add(Float.valueOf(f2));
                    }
                    linkedHashSet = new LinkedHashSet();
                    Iterator it = arrayList.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        float fFloatValue = ((Number) it.next()).floatValue();
                        if (fFloatValue + fLIZ >= fLIZIZ && fFloatValue - fLIZ <= f) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        int iLIZ2 = C548350LVu.LIZ((int) ((fFloatValue - fLIZ2) * C721520SBv.LIZ(nLESegmentVideoDynamicCast)));
                        long duration2 = nLESegmentVideoDynamicCast.getResource().getDuration() / j;
                        if (iLIZ2 > duration2) {
                            iLIZ2 = (int) duration2;
                        }
                        if (iLIZ2 == iLIZ) {
                            z = true;
                        }
                        linkedHashSet.add(new C0LVS(iLIZ2, jLIZIZ, i, strLIZJ, false));
                    }
                    if (!z) {
                        linkedHashSet.add(new C0LVS(iLIZ, jLIZIZ, 2, strLIZJ, false));
                    }
                }
                Set<C0LVS> setRemove = this.c.remove(nLETrackSlot);
                if (setRemove == null) {
                    linkedHashSet3.addAll(linkedHashSet);
                } else {
                    linkedHashSet2.addAll(SetsKt___SetsKt.minus((Set) setRemove, (Iterable) linkedHashSet));
                    linkedHashSet3.addAll(SetsKt___SetsKt.minus((Set) linkedHashSet, (Iterable) setRemove));
                }
                linkedHashSet4.addAll(linkedHashSet);
                linkedHashMap.put(nLETrackSlot, linkedHashSet);
            }
            i2 = i3;
        }
        Iterator it2 = ((LinkedHashMap) this.c).entrySet().iterator();
        while (it2.hasNext()) {
            linkedHashSet2.addAll((Set) ((Map.Entry) it2.next()).getValue());
        }
        this.c = linkedHashMap;
        return new C0LVZ(CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet2), CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet3), CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet4));
    }

    @Override // X.C0LVP
    public final void LLJJJIL(C548150LVa key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Function1<C548150LVa, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(key);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0LYM(C0LYN viewDataOwner, Function1<? super C548150LVa, Unit> function1) {
        Intrinsics.checkNotNullParameter(viewDataOwner, "viewDataOwner");
        this.a = viewDataOwner;
        this.b = function1;
        this.c = new LinkedHashMap();
        this.d = new ArrayList();
        this.e = "ScrollViewFrameRequest";
    }
}
