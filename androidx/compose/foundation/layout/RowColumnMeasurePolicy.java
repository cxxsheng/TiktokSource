package androidx.compose.foundation.layout;

import X.C0F3U;
import X.C0F4Z;
import X.C0F7C;
import X.C0F7D;
import X.C0FCX;
import X.C0FH2;
import X.C386750EzG;
import X.C386950Eza;
import X.C388920F6p;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import X.InterfaceC387450F0y;
import X.InterfaceC387460F0z;
import androidx.compose.ui.node.NodeCoordinator;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class RowColumnMeasurePolicy implements C0FH2 {
    public final LayoutOrientation LIZ;
    public final InterfaceC387450F0y LIZIZ;
    public final InterfaceC387460F0z LIZJ;
    public final float LIZLLL;
    public final SizeMode LJ;
    public final C0F7C LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RowColumnMeasurePolicy)) {
            return false;
        }
        RowColumnMeasurePolicy rowColumnMeasurePolicy = (RowColumnMeasurePolicy) obj;
        return this.LIZ == rowColumnMeasurePolicy.LIZ && Intrinsics.areEqual(this.LIZIZ, rowColumnMeasurePolicy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, rowColumnMeasurePolicy.LIZJ) && C386750EzG.LIZIZ(this.LIZLLL, rowColumnMeasurePolicy.LIZLLL) && this.LJ == rowColumnMeasurePolicy.LJ && Intrinsics.areEqual(this.LJFF, rowColumnMeasurePolicy.LJFF);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RowColumnMeasurePolicy(orientation=");
        sb.append(this.LIZ);
        sb.append(", horizontalArrangement=");
        sb.append(this.LIZIZ);
        sb.append(", verticalArrangement=");
        sb.append(this.LIZJ);
        sb.append(", arrangementSpacing=");
        sb.append((Object) C386750EzG.LIZJ(this.LIZLLL));
        sb.append(", crossAxisSize=");
        sb.append(this.LJ);
        sb.append(", crossAxisAlignment=");
        sb.append(this.LJFF);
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
        return ((((((i + iHashCode3) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    @Override // X.C0FH2
    public final int LIZ(NodeCoordinator nodeCoordinator, List list, int i) {
        Function3<List<? extends C0F4Z>, Integer, Integer, Integer> function3;
        if (this.LIZ == LayoutOrientation.Horizontal) {
            function3 = IntrinsicMeasureBlocks.LJI;
        } else {
            function3 = IntrinsicMeasureBlocks.LJII;
        }
        Integer numValueOf = Integer.valueOf(i);
        float f = this.LIZLLL;
        nodeCoordinator.getClass();
        return function3.invoke(list, numValueOf, Integer.valueOf(C386950Eza.LIZ(f, nodeCoordinator))).intValue();
    }

    @Override // X.C0FH2
    public final int LIZIZ(NodeCoordinator nodeCoordinator, List list, int i) {
        Function3<List<? extends C0F4Z>, Integer, Integer, Integer> function3;
        if (this.LIZ == LayoutOrientation.Horizontal) {
            function3 = IntrinsicMeasureBlocks.LJ;
        } else {
            function3 = IntrinsicMeasureBlocks.LJFF;
        }
        Integer numValueOf = Integer.valueOf(i);
        float f = this.LIZLLL;
        nodeCoordinator.getClass();
        return function3.invoke(list, numValueOf, Integer.valueOf(C386950Eza.LIZ(f, nodeCoordinator))).intValue();
    }

    @Override // X.C0FH2
    public final int LIZJ(NodeCoordinator nodeCoordinator, List list, int i) {
        Function3<List<? extends C0F4Z>, Integer, Integer, Integer> function3;
        if (this.LIZ == LayoutOrientation.Horizontal) {
            function3 = IntrinsicMeasureBlocks.LIZ;
        } else {
            function3 = IntrinsicMeasureBlocks.LIZIZ;
        }
        Integer numValueOf = Integer.valueOf(i);
        float f = this.LIZLLL;
        nodeCoordinator.getClass();
        return function3.invoke(list, numValueOf, Integer.valueOf(C386950Eza.LIZ(f, nodeCoordinator))).intValue();
    }

    @Override // X.C0FH2
    public final int LIZLLL(NodeCoordinator nodeCoordinator, List list, int i) {
        Function3<List<? extends C0F4Z>, Integer, Integer, Integer> function3;
        if (this.LIZ == LayoutOrientation.Horizontal) {
            function3 = IntrinsicMeasureBlocks.LIZJ;
        } else {
            function3 = IntrinsicMeasureBlocks.LIZLLL;
        }
        Integer numValueOf = Integer.valueOf(i);
        float f = this.LIZLLL;
        nodeCoordinator.getClass();
        return function3.invoke(list, numValueOf, Integer.valueOf(C386950Eza.LIZ(f, nodeCoordinator))).intValue();
    }

    @Override // X.C0FH2
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, List<? extends C0F3U> list, long j) throws Throwable {
        int i;
        int i2;
        C388920F6p c388920F6p = new C388920F6p(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, list, new C0FCX[list.size()]);
        C0F7D c0f7dLIZ = c388920F6p.LIZ(interfaceC387420F0v, j, 0, list.size());
        if (this.LIZ == LayoutOrientation.Horizontal) {
            i = c0f7dLIZ.LIZIZ;
            i2 = c0f7dLIZ.LIZ;
        } else {
            i = c0f7dLIZ.LIZ;
            i2 = c0f7dLIZ.LIZIZ;
        }
        return interfaceC387420F0v.LJJIL(i, i2, MapsKt__MapsKt.emptyMap(), new ALambdaS231S0300000_8(c388920F6p, c0f7dLIZ, interfaceC387420F0v, 7));
    }

    public RowColumnMeasurePolicy(LayoutOrientation layoutOrientation, InterfaceC387450F0y interfaceC387450F0y, InterfaceC387460F0z interfaceC387460F0z, float f, SizeMode sizeMode, C0F7C c0f7c) {
        this.LIZ = layoutOrientation;
        this.LIZIZ = interfaceC387450F0y;
        this.LIZJ = interfaceC387460F0z;
        this.LIZLLL = f;
        this.LJ = sizeMode;
        this.LJFF = c0f7c;
    }
}
