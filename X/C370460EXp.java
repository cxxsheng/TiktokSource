package X;

import X.InterfaceC370470EXq;
import Y.AComparatorS62S0000000_8;
import Y.AObjectS299S0100000_8;
import Y.AObjectS490S0100000_8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;

/* renamed from: X.0EXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370460EXp<T, K, KF extends InterfaceC370470EXq<? extends K>> implements C0EX1<T, KF> {
    public final Integer LIZ;
    public final List<KF> LIZIZ;
    public final T LIZJ;
    public final Function4<KF, K, K, Float, T> LIZLLL;
    public final List<KF> LJ;
    public final List<ClosedFloatingPointRange<Float>> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.C0EX1
    public final List<KF> LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.C0ET8
    public final Integer getIndex() {
        return this.LIZ;
    }

    @Override // X.C0ET8
    public final T LIZ(C0EV2 state) {
        boolean z;
        InterfaceC370470EXq interfaceC370470EXq;
        InterfaceC370470EXq interfaceC370470EXq2;
        Object start;
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.LJ.isEmpty()) {
            return this.LIZJ;
        }
        if (state.LIZLLL >= ((Number) this.LJII.getValue()).floatValue()) {
            InterfaceC370470EXq interfaceC370470EXq3 = (InterfaceC370470EXq) CollectionsKt___CollectionsKt.getOrNull(this.LJ, CollectionsKt__CollectionsKt.getLastIndex(r2) - 1);
            InterfaceC370470EXq interfaceC370470EXq4 = (InterfaceC370470EXq) CollectionsKt___CollectionsKt.last((List) this.LJ);
            Function4<KF, K, K, Float, T> function4 = this.LIZLLL;
            if (interfaceC370470EXq3 == null || (start = interfaceC370470EXq3.getStart()) == null) {
                start = interfaceC370470EXq4.getStart();
            }
            if (start != null) {
                Object start2 = interfaceC370470EXq4.getStart();
                if (start2 != null || (interfaceC370470EXq3 != null && ((start2 = interfaceC370470EXq3.getEnd()) != null || (interfaceC370470EXq3 != null && (start2 = interfaceC370470EXq3.getStart()) != null)))) {
                    return (T) function4.invoke(interfaceC370470EXq4, start, start2, Float.valueOf(1.0f));
                }
                "Invalid keyframe".toString();
                throw new IllegalArgumentException("Invalid keyframe");
            }
            "Invalid keyframe".toString();
            throw new IllegalArgumentException("Invalid keyframe");
        }
        if (state.LIZLLL <= ((Number) this.LJI.getValue()).floatValue()) {
            InterfaceC370470EXq interfaceC370470EXq5 = (InterfaceC370470EXq) CollectionsKt___CollectionsKt.first((List) this.LJ);
            Function4<KF, K, K, Float, T> function42 = this.LIZLLL;
            Object start3 = interfaceC370470EXq5.getStart();
            if (start3 != null) {
                Object objLIZ = interfaceC370470EXq5.LIZ();
                if (objLIZ != null || ((interfaceC370470EXq2 = (InterfaceC370470EXq) CollectionsKt___CollectionsKt.getOrNull(this.LJ, 1)) != null && (objLIZ = interfaceC370470EXq2.getStart()) != null)) {
                    return (T) function42.invoke(interfaceC370470EXq5, start3, objLIZ, Float.valueOf(0.0f));
                }
                "Invalid keyframe".toString();
                throw new IllegalArgumentException("Invalid keyframe");
            }
            "Invalid keyframe".toString();
            throw new IllegalArgumentException("Invalid keyframe");
        }
        int iBinarySearch$default = CollectionsKt__CollectionsKt.binarySearch$default(this.LJFF, 0, 0, new AObjectS299S0100000_8(state, 29), 3, (Object) null);
        if (iBinarySearch$default >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ClosedFloatingPointRange<Float> closedFloatingPointRange = this.LJFF.get(iBinarySearch$default);
            float fFloatValue = (state.LIZLLL - closedFloatingPointRange.getStart().floatValue()) / (closedFloatingPointRange.getEndInclusive().floatValue() - closedFloatingPointRange.getStart().floatValue());
            KF kf = this.LJ.get(iBinarySearch$default);
            Function4<KF, K, K, Float, T> function43 = this.LIZLLL;
            Object start4 = kf.getStart();
            if (start4 != null) {
                Object objLIZ2 = kf.LIZ();
                if (objLIZ2 != null || ((interfaceC370470EXq = (InterfaceC370470EXq) CollectionsKt___CollectionsKt.getOrNull(this.LJ, iBinarySearch$default + 1)) != null && (objLIZ2 = interfaceC370470EXq.getStart()) != null)) {
                    return (T) function43.invoke(kf, start4, objLIZ2, Float.valueOf(fFloatValue));
                }
                "Invalid keyframe".toString();
                throw new IllegalArgumentException("Invalid keyframe");
            }
            "Invalid keyframe".toString();
            throw new IllegalArgumentException("Invalid keyframe");
        }
        "Invalid keyframe".toString();
        throw new IllegalArgumentException("Invalid keyframe");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List<kotlin.ranges.ClosedFloatingPointRange<java.lang.Float>>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Iterable, java.lang.Object, java.util.Collection, java.util.List<? extends KF extends X.0EXq<? extends K>>, java.util.List<KF extends X.0EXq<? extends K>>] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, kotlin.jvm.functions.Function4<? super KF extends X.0EXq<? extends K>, ? super K, ? super K, ? super java.lang.Float, ? extends T>, kotlin.jvm.functions.Function4<KF extends X.0EXq<? extends K>, K, K, java.lang.Float, T>] */
    public C370460EXp(Integer num, List<? extends KF> keyframes, T emptyValue, Function4<? super KF, ? super K, ? super K, ? super Float, ? extends T> map) {
        ?? EmptyList;
        Intrinsics.checkNotNullParameter(keyframes, "keyframes");
        Intrinsics.checkNotNullParameter(emptyValue, "emptyValue");
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = num;
        this.LIZIZ = keyframes;
        this.LIZJ = emptyValue;
        this.LIZLLL = map;
        List<KF> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(keyframes, new AComparatorS62S0000000_8(30));
        listSortedWith = (!(Intrinsics.areEqual(listSortedWith, (Object) keyframes) ^ true) || listSortedWith == null) ? keyframes : listSortedWith;
        this.LJ = listSortedWith;
        if (!keyframes.isEmpty()) {
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(listSortedWith);
            EmptyList = new ArrayList(lastIndex);
            int i = 0;
            while (i < lastIndex) {
                float time = this.LJ.get(i).getTime();
                i++;
                EmptyList.add(RangesKt__RangesKt.rangeTo(time, this.LJ.get(i).getTime()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LJFF = EmptyList;
        this.LJI = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 54));
        this.LJII = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 56));
    }
}
