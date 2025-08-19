package androidx.compose.foundation.layout;

import X.C0F0H;
import X.C0F64;
import X.C0F68;
import X.C0F7C;
import X.C0FH2;
import X.C386750EzG;
import X.C386950Eza;
import X.InterfaceC387450F0y;
import X.InterfaceC387460F0z;
import androidx.compose.ui.node.NodeCoordinator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS472S0000000_8;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* loaded from: classes54.dex */
public final class FlowMeasurePolicy implements C0FH2 {
    public final LayoutOrientation LIZ;
    public final InterfaceC387450F0y LIZIZ;
    public final InterfaceC387460F0z LIZJ;
    public final float LIZLLL;
    public final SizeMode LJ;
    public final C0F7C LJFF;
    public final float LJI;
    public final int LJII = UserPublishActiveness.INVALID_VALUE;
    public final Lambda LJIIIIZZ;
    public final Lambda LJIIIZ;
    public final Lambda LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlowMeasurePolicy)) {
            return false;
        }
        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) obj;
        return this.LIZ == flowMeasurePolicy.LIZ && Intrinsics.areEqual(this.LIZIZ, flowMeasurePolicy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, flowMeasurePolicy.LIZJ) && C386750EzG.LIZIZ(this.LIZLLL, flowMeasurePolicy.LIZLLL) && this.LJ == flowMeasurePolicy.LJ && Intrinsics.areEqual(this.LJFF, flowMeasurePolicy.LJFF) && C386750EzG.LIZIZ(this.LJI, flowMeasurePolicy.LJI) && this.LJII == flowMeasurePolicy.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlowMeasurePolicy(orientation=");
        sb.append(this.LIZ);
        sb.append(", horizontalArrangement=");
        sb.append(this.LIZIZ);
        sb.append(", verticalArrangement=");
        sb.append(this.LIZJ);
        sb.append(", mainAxisArrangementSpacing=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZLLL));
        sb.append(", crossAxisSize=");
        sb.append(this.LJ);
        sb.append(", crossAxisAlignment=");
        sb.append(this.LJFF);
        sb.append(", crossAxisArrangementSpacing=");
        sb.append((Object) C386750EzG.LIZJ(this.LJI));
        sb.append(", maxItemsInMainAxis=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.LIZ.hashCode() * 31;
        InterfaceC387450F0y interfaceC387450F0y = this.LIZIZ;
        int iHashCode3 = 0;
        if (interfaceC387450F0y == null) {
            iHashCode = 0;
        } else {
            iHashCode = interfaceC387450F0y.hashCode();
        }
        int i = (iHashCode2 + iHashCode) * 31;
        InterfaceC387460F0z interfaceC387460F0z = this.LIZJ;
        if (interfaceC387460F0z != null) {
            iHashCode3 = interfaceC387460F0z.hashCode();
        }
        return ((((((((((i + iHashCode3) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + Float.floatToIntBits(this.LJI)) * 31) + this.LJII;
    }

    @Override // X.C0FH2
    public final int LIZ(NodeCoordinator nodeCoordinator, List list, int i) {
        if (this.LIZ == LayoutOrientation.Horizontal) {
            float f = this.LIZLLL;
            nodeCoordinator.getClass();
            return LJFF(i, C386950Eza.LIZ(f, nodeCoordinator), C386950Eza.LIZ(this.LJI, nodeCoordinator), list);
        }
        float f2 = this.LIZLLL;
        nodeCoordinator.getClass();
        return LJI(i, C386950Eza.LIZ(f2, nodeCoordinator), list);
    }

    @Override // X.C0FH2
    public final int LIZIZ(NodeCoordinator nodeCoordinator, List list, int i) {
        if (this.LIZ == LayoutOrientation.Horizontal) {
            float f = this.LIZLLL;
            nodeCoordinator.getClass();
            return LJI(i, C386950Eza.LIZ(f, nodeCoordinator), list);
        }
        float f2 = this.LIZLLL;
        nodeCoordinator.getClass();
        return LJFF(i, C386950Eza.LIZ(f2, nodeCoordinator), C386950Eza.LIZ(this.LJI, nodeCoordinator), list);
    }

    @Override // X.C0FH2
    public final int LIZJ(NodeCoordinator nodeCoordinator, List list, int i) {
        if (this.LIZ == LayoutOrientation.Horizontal) {
            float f = this.LIZLLL;
            nodeCoordinator.getClass();
            return LJII(i, C386950Eza.LIZ(f, nodeCoordinator), C386950Eza.LIZ(this.LJI, nodeCoordinator), list);
        }
        float f2 = this.LIZLLL;
        nodeCoordinator.getClass();
        return LJFF(i, C386950Eza.LIZ(f2, nodeCoordinator), C386950Eza.LIZ(this.LJI, nodeCoordinator), list);
    }

    @Override // X.C0FH2
    public final int LIZLLL(NodeCoordinator nodeCoordinator, List list, int i) {
        if (this.LIZ == LayoutOrientation.Horizontal) {
            float f = this.LIZLLL;
            nodeCoordinator.getClass();
            return LJFF(i, C386950Eza.LIZ(f, nodeCoordinator), C386950Eza.LIZ(this.LJI, nodeCoordinator), list);
        }
        float f2 = this.LIZLLL;
        nodeCoordinator.getClass();
        return LJII(i, C386950Eza.LIZ(f2, nodeCoordinator), C386950Eza.LIZ(this.LJI, nodeCoordinator), list);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    public final int LJI(int i, int i2, List list) {
        ?? r8 = this.LJIIIIZZ;
        int i3 = this.LJII;
        C0F64 c0f64 = C0F68.LIZ;
        int size = list.size();
        int i4 = 0;
        int iMax = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < size) {
            int iIntValue = ((Number) r8.invoke(list.get(i4), Integer.valueOf(i4), Integer.valueOf(i))).intValue() + i2;
            int i7 = i4 + 1;
            if (i7 - i5 != i3 && i7 != list.size()) {
                i6 += iIntValue;
            } else {
                iMax = Math.max(iMax, (i6 + iIntValue) - i2);
                i6 = 0;
                i5 = i4;
            }
            i4 = i7;
        }
        return iMax;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00f0  */
    @Override // X.C0FH2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC387300F0j LJ(X.InterfaceC387420F0v r34, java.util.List<? extends X.C0F3U> r35, long r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowMeasurePolicy.LJ(X.0F0v, java.util.List, long):X.0F0j");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    public final int LJFF(int i, int i2, int i3, List list) {
        return C0F68.LIZ(list, this.LJIIJ, this.LJIIIZ, i, i2, i3, this.LJII);
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Iterator, kotlin.collections.IntIterator] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Iterator, kotlin.collections.IntIterator] */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.jvm.functions.Function3, kotlin.jvm.internal.Lambda] */
    public final int LJII(int i, int i2, int i3, List list) {
        ?? r11 = this.LJIIJ;
        ?? r9 = this.LJIIIZ;
        int i4 = this.LJII;
        C0F64 c0f64 = C0F68.LIZ;
        int size = list.size();
        int[] iArr = new int[size];
        for (int i5 = 0; i5 < size; i5++) {
            iArr[i5] = 0;
        }
        int size2 = list.size();
        int[] iArr2 = new int[size2];
        for (int i6 = 0; i6 < size2; i6++) {
            iArr2[i6] = 0;
        }
        int size3 = list.size();
        for (int i7 = 0; i7 < size3; i7++) {
            Object obj = list.get(i7);
            int iIntValue = ((Number) r11.invoke(obj, Integer.valueOf(i7), Integer.valueOf(i))).intValue();
            iArr[i7] = iIntValue;
            iArr2[i7] = ((Number) r9.invoke(obj, Integer.valueOf(i7), Integer.valueOf(iIntValue))).intValue();
        }
        int iSum = ArraysKt___ArraysKt.sum(iArr);
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int iLIZ = iArr2[0];
        ?? it = new IntRange(1, ArraysKt___ArraysKt.getLastIndex(iArr2)).iterator();
        while (it.hasNext()) {
            int i8 = iArr2[it.nextInt()];
            if (iLIZ < i8) {
                iLIZ = i8;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i9 = iArr[0];
        ?? it2 = new IntRange(1, ArraysKt___ArraysKt.getLastIndex(iArr)).iterator();
        while (it2.hasNext()) {
            int i10 = iArr[it2.nextInt()];
            if (i9 < i10) {
                i9 = i10;
            }
        }
        int i11 = iSum;
        while (i9 < iSum && iLIZ != i) {
            i11 = (i9 + iSum) / 2;
            iLIZ = C0F68.LIZ(list, new ALambdaS996S0100000_8(iArr, 1), new ALambdaS996S0100000_8(iArr2, 2), i11, i2, i3, i4);
            if (iLIZ == i) {
                break;
            }
            if (iLIZ > i) {
                i9 = i11 + 1;
            } else {
                iSum = i11 - 1;
            }
        }
        return i11;
    }

    public FlowMeasurePolicy(LayoutOrientation layoutOrientation, C0F0H c0f0h, C0F0H c0f0h2, float f, SizeMode sizeMode, C0F64 c0f64, float f2) {
        AFLambdaS472S0000000_8 aFLambdaS472S0000000_8;
        AFLambdaS472S0000000_8 aFLambdaS472S0000000_82;
        AFLambdaS472S0000000_8 aFLambdaS472S0000000_83;
        this.LIZ = layoutOrientation;
        this.LIZIZ = c0f0h;
        this.LIZJ = c0f0h2;
        this.LIZLLL = f;
        this.LJ = sizeMode;
        this.LJFF = c0f64;
        this.LJI = f2;
        LayoutOrientation layoutOrientation2 = LayoutOrientation.Horizontal;
        if (layoutOrientation == layoutOrientation2) {
            aFLambdaS472S0000000_8 = AFLambdaS472S0000000_8.get$arr$(4);
        } else {
            aFLambdaS472S0000000_8 = AFLambdaS472S0000000_8.get$arr$(5);
        }
        this.LJIIIIZZ = aFLambdaS472S0000000_8;
        if (layoutOrientation == layoutOrientation2) {
            AFLambdaS472S0000000_8.get$arr$(2);
        } else {
            AFLambdaS472S0000000_8.get$arr$(3);
        }
        if (layoutOrientation == layoutOrientation2) {
            aFLambdaS472S0000000_82 = AFLambdaS472S0000000_8.get$arr$(6);
        } else {
            aFLambdaS472S0000000_82 = AFLambdaS472S0000000_8.get$arr$(7);
        }
        this.LJIIIZ = aFLambdaS472S0000000_82;
        if (layoutOrientation == layoutOrientation2) {
            aFLambdaS472S0000000_83 = AFLambdaS472S0000000_8.get$arr$(8);
        } else {
            aFLambdaS472S0000000_83 = AFLambdaS472S0000000_8.get$arr$(9);
        }
        this.LJIIJ = aFLambdaS472S0000000_83;
    }
}
