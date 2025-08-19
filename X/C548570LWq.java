package X;

import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LWq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548570LWq implements InterfaceC548220LVh {
    public final InterfaceC548580LWr LIZ;
    public final int LIZIZ;
    public Map<String, Set<C548230LVi>> LIZJ;
    public List<C1770200w3b> LIZLLL;
    public final int LJ;
    public final int LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.HashSet, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Iterable, java.lang.Object, java.util.Collection, java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.Set] */
    @Override // X.InterfaceC548220LVh
    public final C548200LVf LJIILL() {
        float f;
        float f2;
        ?? linkedHashSet;
        boolean z;
        int i;
        boolean z2;
        int i2;
        Map mutableMap = MapsKt__MapsKt.toMutableMap(this.LIZJ);
        if (this.LIZLLL.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = mutableMap.entrySet().iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) ((Map.Entry) it.next()).getValue());
            }
            return new C548200LVf(arrayList, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        }
        float fLIZ = C548610LWu.LIZ();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int hasScrolledX = this.LIZ.getHasScrolledX();
        int screenWidth = UIUtils.getScreenWidth(C2317371Fga.LIZ) / 2;
        float f3 = (hasScrolledX - screenWidth) / fLIZ;
        float f4 = (screenWidth * 2) / fLIZ;
        float f5 = this.LIZIZ / fLIZ;
        int i3 = 0;
        for (Object obj : this.LIZLLL) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1770200w3b c1770200w3b = (C1770200w3b) obj;
            float f6 = C548600LWt.LIZ / 1000;
            int i5 = this.LJFF;
            if (i5 == -1 || ((i2 = this.LJ) != 1 ? i2 != 2 || i3 <= i5 : i3 >= i5)) {
                f = c1770200w3b.LJI;
            } else {
                f = c1770200w3b.LJI + (0.0f / f6);
            }
            float f7 = c1770200w3b.LIZLLL + f;
            if (i5 == i3 && this.LJ == 1) {
                f2 = f - c1770200w3b.LJFF;
            } else {
                f2 = f;
            }
            float fMax = Math.max(f2, f3 - (2 * f4));
            float fMin = Math.min(f7, (3 * f4) + f3);
            String str = c1770200w3b.LJIIJJI;
            long j = c1770200w3b.LJFF;
            int i6 = (int) j;
            int i7 = (i6 / 1000) * 1000;
            if (i7 + LivePhotoEditExperiments.DEFAULT < i6) {
                i7 += 1000;
            }
            long j2 = i7;
            long j3 = c1770200w3b.LJ;
            if (j2 > j3) {
                long j4 = 1000;
                i7 = (int) ((j3 / j4) * j4);
            }
            if (fMin <= fMax) {
                boolean z3 = true;
                C548230LVi[] c548230LViArr = new C548230LVi[1];
                if (c1770200w3b.LJJIJIIJI == null) {
                    z3 = false;
                }
                c548230LViArr[0] = new C548230LVi(str, i7, 0, z3);
                linkedHashSet = SetsKt__SetsKt.mutableSetOf(c548230LViArr);
            } else {
                float f8 = f3 + f4;
                float f9 = (float) (f - (j / c1770200w3b.LJIILLIIL));
                while (true) {
                    float f10 = f9 + f5;
                    if (f10 >= fMax) {
                        break;
                    }
                    f9 = f10;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(f9));
                while (true) {
                    f9 += f5;
                    if (f9 > fMin) {
                        break;
                    }
                    arrayList2.add(Float.valueOf(f9));
                }
                linkedHashSet = new LinkedHashSet();
                Iterator it2 = arrayList2.iterator();
                boolean z4 = false;
                while (it2.hasNext()) {
                    float fFloatValue = ((Number) it2.next()).floatValue();
                    if (fFloatValue + f5 >= f3 && fFloatValue - f5 <= f8) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    int i8 = (int) ((fFloatValue - r7) * c1770200w3b.LJIILLIIL);
                    int i9 = (i8 / 1000) * 1000;
                    if (i9 + LivePhotoEditExperiments.DEFAULT < i8) {
                        i9 += 1000;
                    }
                    long j5 = i9;
                    long j6 = c1770200w3b.LJ;
                    if (j5 > j6) {
                        long j7 = 1000;
                        i9 = (int) ((j6 / j7) * j7);
                    }
                    if (i9 == i7) {
                        z4 = true;
                    }
                    if (c1770200w3b.LJJIJIIJI != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    linkedHashSet.add(new C548230LVi(str, i9, i, z2));
                }
                if (!z4) {
                    if (c1770200w3b.LJJIJIIJI != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    linkedHashSet.add(new C548230LVi(str, i7, 0, z));
                }
            }
            Set set = (Set) mutableMap.remove(c1770200w3b.LIZ);
            if (set == null) {
                linkedHashSet3.addAll(linkedHashSet);
            } else {
                linkedHashSet2.addAll(SetsKt___SetsKt.minus(set, (Iterable) linkedHashSet));
                linkedHashSet3.addAll(SetsKt___SetsKt.minus((Set) linkedHashSet, (Iterable) set));
            }
            linkedHashSet4.addAll(linkedHashSet);
            linkedHashMap.put(c1770200w3b.LIZ, linkedHashSet);
            i3 = i4;
        }
        Iterator it3 = mutableMap.entrySet().iterator();
        while (it3.hasNext()) {
            linkedHashSet2.addAll((Set) ((Map.Entry) it3.next()).getValue());
        }
        this.LIZJ = linkedHashMap;
        return new C548200LVf(CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet2), CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet3), CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet4));
    }

    @Override // X.InterfaceC548220LVh
    public final void LJIILLIIL(C548310LVq key) {
        Intrinsics.checkNotNullParameter(key, "key");
        for (Map.Entry<String, Set<C548230LVi>> entry : this.LIZJ.entrySet()) {
            String key2 = entry.getKey();
            Iterator<T> it = entry.getValue().iterator();
            while (true) {
                int i = 0;
                if (it.hasNext()) {
                    Object next = it.next();
                    C548230LVi c548230LVi = (C548230LVi) next;
                    if (Intrinsics.areEqual(c548230LVi.LIZ, key.LIZ) && c548230LVi.LIZIZ == key.LIZIZ) {
                        if (next != null) {
                            Iterator<C1770200w3b> it2 = this.LIZLLL.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (Intrinsics.areEqual(it2.next().LIZ, key2)) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                } else {
                                    i = -1;
                                    break;
                                }
                            }
                            this.LIZ.LIZ(i);
                        }
                    }
                }
            }
        }
    }

    public C548570LWq(InterfaceC548580LWr videoTrack, int i) {
        Intrinsics.checkNotNullParameter(videoTrack, "videoTrack");
        this.LIZ = videoTrack;
        this.LIZIZ = i;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new CopyOnWriteArrayList();
        this.LJ = -1;
        this.LJFF = -1;
    }
}
