package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0EyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386310EyY<T> implements InterfaceC386160EyJ<T> {
    public final float LIZ;
    public final float LIZIZ;
    public final T LIZJ;

    public C386310EyY() {
        this(null, 7);
    }

    public final int hashCode() {
        int iHashCode;
        T t2 = this.LIZJ;
        if (t2 != null) {
            iHashCode = t2.hashCode();
        } else {
            iHashCode = 0;
        }
        return (((iHashCode * 31) + Float.floatToIntBits(this.LIZ)) * 31) + Float.floatToIntBits(this.LIZIZ);
    }

    @Override // X.InterfaceC386000Ey3
    public final InterfaceC386100EyD LIZ(InterfaceC386270EyU interfaceC386270EyU) {
        final AbstractC386260EyT abstractC386260EyT;
        final float f = this.LIZ;
        final float f2 = this.LIZIZ;
        T t2 = this.LIZJ;
        if (t2 == null) {
            abstractC386260EyT = null;
        } else {
            abstractC386260EyT = (AbstractC386260EyT) interfaceC386270EyU.LIZ().invoke(t2);
        }
        return new InterfaceC386100EyD(f, f2, abstractC386260EyT) { // from class: X.0EyV
            public final /* synthetic */ C386290EyW<V> LIZ;

            @Override // X.InterfaceC386100EyD
            public final long LIZ(V v, V v2, V v3) {
                return this.LIZ.LIZ(v, v2, v3);
            }

            @Override // X.InterfaceC386100EyD
            public final V LIZLLL(long j, V v, V v2, V v3) {
                return (V) this.LIZ.LIZLLL(j, v, v2, v3);
            }

            @Override // X.InterfaceC386100EyD
            public final V LJ(V v, V v2, V v3) {
                return (V) this.LIZ.LJ(v, v2, v3);
            }

            @Override // X.InterfaceC386100EyD
            public final V LJFF(long j, V v, V v2, V v3) {
                return (V) this.LIZ.LJFF(j, v, v2, v3);
            }

            @Override // X.InterfaceC386100EyD
            public final boolean isInfinite() {
                this.LIZ.getClass();
                return false;
            }

            {
                InterfaceC386350Eyc interfaceC386350Eyc;
                if (abstractC386260EyT != null) {
                    interfaceC386350Eyc = new InterfaceC386350Eyc(f, f2, abstractC386260EyT) { // from class: X.0EyX
                        public final List<C386360Eyd> LIZ;

                        @Override // X.InterfaceC386350Eyc
                        public final InterfaceC386320EyZ get(int i) {
                            return (C386360Eyd) ((ArrayList) this.LIZ).get(i);
                        }

                        {
                            IntRange intRangeUntil = RangesKt___RangesKt.until(0, abstractC386260EyT.LIZIZ());
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
                            Iterator<Integer> it = intRangeUntil.iterator();
                            while (it.hasNext()) {
                                arrayList.add(new C386360Eyd(f, f2, abstractC386260EyT.LIZ(((IntIterator) it).nextInt())));
                            }
                            this.LIZ = arrayList;
                        }
                    };
                } else {
                    interfaceC386350Eyc = new InterfaceC386350Eyc(f, f2) { // from class: X.0Eya
                        public final C386360Eyd LIZ;

                        @Override // X.InterfaceC386350Eyc
                        public final InterfaceC386320EyZ get(int i) {
                            return this.LIZ;
                        }

                        {
                            this.LIZ = new C386360Eyd(f, f2, 4);
                        }
                    };
                }
                this.LIZ = new C386290EyW<>(interfaceC386350Eyc);
            }
        };
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C386310EyY)) {
            return false;
        }
        C386310EyY c386310EyY = (C386310EyY) obj;
        if (c386310EyY.LIZ != this.LIZ || c386310EyY.LIZIZ != this.LIZIZ || !Intrinsics.areEqual(c386310EyY.LIZJ, this.LIZJ)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C386310EyY(Object obj, int i) {
        float f;
        if ((i & 1) != 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this((i & 4) != 0 ? null : obj, f, (i & 2) != 0 ? 1500.0f : 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C386310EyY(Object obj, float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = obj;
    }
}
