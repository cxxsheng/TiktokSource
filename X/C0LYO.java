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
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LYO, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LYO implements C0LVP {
    public final C0LYP a;
    public Map<NLETrackSlot, Set<C0LVS>> b;
    public List<? extends NLETrackSlot> c;
    public final String d;

    @Override // X.C0LVP
    public final String getTag() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r32v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.HashSet, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Iterable, java.lang.Object, java.util.Collection, java.util.Set] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.util.Set] */
    @Override // X.C0LVP
    public final C0LVZ LJIILL() {
        boolean z;
        int iLIZ;
        ?? linkedHashSet;
        int i;
        int i2;
        int i3;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1993207kd frameData = this.a.getFrameData();
        float curScrollX = this.a.getCurScrollX() - (C0SW1.LIZJ(C0SYK.LIZ()) / 2);
        float f = frameData.LIZ;
        float f2 = curScrollX / f;
        float f3 = (r2 * 2) / f;
        float f4 = frameData.LIZIZ / f;
        int i4 = 0;
        for (Object obj : this.c) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NLETrackSlot nLETrackSlot = (NLETrackSlot) obj;
            if (nLETrackSlot.LJJLIIIJILLIZJL().getType() == NLEResType.VIDEO || nLETrackSlot.LJJLIIIJILLIZJL().getType() == NLEResType.IMAGE) {
                float fLJIIJJI = nLETrackSlot.LJIIJJI() / 1000.0f;
                long j = 1000;
                NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                float fMax = Math.max(fLJIIJJI, f2 - f3);
                float fMin = Math.min((nLETrackSlot.getDuration() / j) + fLJIIJJI, (2 * f3) + f2);
                String strLIZJ = C548350LVu.LIZJ(nLETrackSlot);
                long jLIZ = C0LYQ.LIZ(strLIZJ);
                if (nLETrackSlot.LJJLIIIJILLIZJL().getType() == NLEResType.IMAGE) {
                    z = true;
                    iLIZ = 0;
                } else {
                    z = false;
                    iLIZ = C548350LVu.LIZ(((int) nLESegmentVideoDynamicCast.getTimeClipStart()) / 1000);
                    long duration = nLESegmentVideoDynamicCast.getResource().getDuration() / j;
                    if (iLIZ > duration) {
                        iLIZ = (int) duration;
                    }
                }
                if (fMin <= fMax) {
                    linkedHashSet = SetsKt__SetsKt.mutableSetOf(new C0LVS(iLIZ, jLIZ, 2, strLIZJ, z));
                } else {
                    float f5 = f2 + f3;
                    if (z) {
                        if ((fMax <= f2 && f2 <= fMin) || ((fMax <= f5 && f5 <= fMin) || (f2 <= fMax && fMax <= f5))) {
                            i2 = 1;
                            i3 = 3;
                        } else {
                            i2 = 1;
                            i3 = 2;
                        }
                        C0LVS[] c0lvsArr = new C0LVS[i2];
                        String strLJ = nLESegmentVideoDynamicCast.getResource().LJ();
                        Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
                        String strLJ2 = nLESegmentVideoDynamicCast.getResource().LJ();
                        Intrinsics.checkNotNullExpressionValue(strLJ2, "getResourceFile(...)");
                        c0lvsArr[0] = new C0LVS(iLIZ, C0LYQ.LIZ(strLJ2), i3, strLJ, i2);
                        linkedHashSet = SetsKt__SetsKt.mutableSetOf(c0lvsArr);
                    } else {
                        float timeClipStart = nLESegmentVideoDynamicCast.getTimeClipStart() / j;
                        Intrinsics.checkNotNull(nLESegmentVideoDynamicCast);
                        float fLIZ = fLJIIJJI - (timeClipStart / C721520SBv.LIZ(nLESegmentVideoDynamicCast));
                        float f6 = fLIZ;
                        while (true) {
                            float f7 = f6 + f4;
                            if (f7 >= fMax) {
                                break;
                            }
                            f6 = f7;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(Float.valueOf(f6));
                        while (true) {
                            f6 += f4;
                            if (f6 > fMin) {
                                break;
                            }
                            arrayList.add(Float.valueOf(f6));
                        }
                        linkedHashSet = new LinkedHashSet();
                        Iterator it = arrayList.iterator();
                        boolean z2 = false;
                        while (it.hasNext()) {
                            float fFloatValue = ((Number) it.next()).floatValue();
                            if (fFloatValue + f4 >= f2 && fFloatValue - f4 <= f5) {
                                i = 3;
                            } else {
                                i = 2;
                            }
                            int iLIZ2 = C548350LVu.LIZ((int) ((fFloatValue - fLIZ) * C721520SBv.LIZ(nLESegmentVideoDynamicCast)));
                            long duration2 = nLESegmentVideoDynamicCast.getResource().getDuration() / j;
                            if (iLIZ2 > duration2) {
                                iLIZ2 = (int) duration2;
                            }
                            if (iLIZ2 == iLIZ) {
                                z2 = true;
                            }
                            linkedHashSet.add(new C0LVS(iLIZ2, jLIZ, i, strLIZJ, false));
                        }
                        if (!z2) {
                            linkedHashSet.add(new C0LVS(iLIZ, jLIZ, 2, strLIZJ, false));
                        }
                    }
                }
                Set<C0LVS> setRemove = this.b.remove(nLETrackSlot);
                if (setRemove == null) {
                    linkedHashSet3.addAll(linkedHashSet);
                } else {
                    linkedHashSet2.addAll(SetsKt___SetsKt.minus((Set) setRemove, (Iterable) linkedHashSet));
                    linkedHashSet3.addAll(SetsKt___SetsKt.minus((Set) linkedHashSet, (Iterable) setRemove));
                }
                linkedHashSet4.addAll(linkedHashSet);
                linkedHashMap.put(nLETrackSlot, linkedHashSet);
            }
            i4 = i5;
        }
        Iterator it2 = ((LinkedHashMap) this.b).entrySet().iterator();
        while (it2.hasNext()) {
            linkedHashSet2.addAll((Set) ((Map.Entry) it2.next()).getValue());
        }
        this.b = linkedHashMap;
        return new C0LVZ(CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet2), CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet3), CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet4));
    }

    @Override // X.C0LVP
    public final void LLJJJIL(C548150LVa key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a.LIZ();
    }

    public C0LYO(C0LYP callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.a = callBack;
        this.b = new LinkedHashMap();
        this.c = new ArrayList();
        this.d = "ScrollViewFrameRequest";
    }
}
