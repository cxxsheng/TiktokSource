package androidx.compose.animation;

import X.C0F3U;
import X.C0F47;
import X.C0F4Z;
import X.C0FCX;
import X.C0FH2;
import X.C386400Eyh;
import X.C388990F6w;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class AnimatedEnterExitMeasurePolicy implements C0FH2 {
    public final C388990F6w LIZ;

    public AnimatedEnterExitMeasurePolicy(C388990F6w c388990F6w) {
        this.LIZ = c388990F6w;
    }

    @Override // X.C0FH2
    public final int LIZ(NodeCoordinator nodeCoordinator, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(((C0F4Z) list.get(0)).LJIIIIZZ(i));
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                Integer numValueOf2 = Integer.valueOf(((C0F4Z) list.get(i2)).LJIIIIZZ(i));
                if (numValueOf2.compareTo(numValueOf) > 0) {
                    numValueOf = numValueOf2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    @Override // X.C0FH2
    public final int LIZIZ(NodeCoordinator nodeCoordinator, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(((C0F4Z) list.get(0)).LJIILL(i));
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                Integer numValueOf2 = Integer.valueOf(((C0F4Z) list.get(i2)).LJIILL(i));
                if (numValueOf2.compareTo(numValueOf) > 0) {
                    numValueOf = numValueOf2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    @Override // X.C0FH2
    public final int LIZJ(NodeCoordinator nodeCoordinator, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(((C0F4Z) list.get(0)).LJ(i));
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                Integer numValueOf2 = Integer.valueOf(((C0F4Z) list.get(i2)).LJ(i));
                if (numValueOf2.compareTo(numValueOf) > 0) {
                    numValueOf = numValueOf2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    @Override // X.C0FH2
    public final int LIZLLL(NodeCoordinator nodeCoordinator, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(((C0F4Z) list.get(0)).LJIILJJIL(i));
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                Integer numValueOf2 = Integer.valueOf(((C0F4Z) list.get(i2)).LJIILJJIL(i));
                if (numValueOf2.compareTo(numValueOf) > 0) {
                    numValueOf = numValueOf2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    @Override // X.C0FH2
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, List<? extends C0F3U> list, long j) {
        Object obj;
        int i;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(list.get(i3).LJJI(j));
        }
        int i4 = 1;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(0);
            int i5 = ((C0FCX) obj).a;
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList);
            if (1 <= lastIndex) {
                int i6 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i6);
                    int i7 = ((C0FCX) obj3).a;
                    if (i5 < i7) {
                        obj = obj3;
                        i5 = i7;
                    }
                    if (i6 == lastIndex) {
                        break;
                    }
                    i6++;
                }
            }
        }
        C0FCX c0fcx = (C0FCX) obj;
        if (c0fcx != null) {
            i = c0fcx.a;
        } else {
            i = 0;
        }
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int i8 = ((C0FCX) obj2).b;
            int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(arrayList);
            if (1 <= lastIndex2) {
                while (true) {
                    Object obj4 = arrayList.get(i4);
                    int i9 = ((C0FCX) obj4).b;
                    if (i8 < i9) {
                        obj2 = obj4;
                        i8 = i9;
                    }
                    if (i4 == lastIndex2) {
                        break;
                    }
                    i4++;
                }
            }
        }
        C0FCX c0fcx2 = (C0FCX) obj2;
        if (c0fcx2 != null) {
            i2 = c0fcx2.b;
        }
        this.LIZ.LIZ.setValue(new C0F47(C386400Eyh.LIZ(i, i2)));
        return interfaceC387420F0v.LJJIL(i, i2, MapsKt__MapsKt.emptyMap(), new ALambdaS892S0100000_8(arrayList, (List<? extends C0FCX>) 2));
    }
}
