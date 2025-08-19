package X;

import androidx.compose.ui.layout.PlaceableKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FH0, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FH0 extends C0FCX implements InterfaceC387420F0v {
    public boolean f;
    public boolean g;
    public final C391570FGu h;

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ long LJJII(long j) {
        return C386950Eza.LIZJ(this, j);
    }

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ int LJJIJIIJIL(float f) {
        return C386950Eza.LIZ(f, this);
    }

    @Override // X.InterfaceC371120Ea3
    public final /* synthetic */ float LJJIJIL(long j) {
        return C386950Eza.LIZIZ(this, j);
    }

    @Override // X.InterfaceC371130Ea4
    public final /* synthetic */ float LJJJIL(long j) {
        return C0F05.LIZ(this, j);
    }

    @Override // X.C0F11
    public boolean LJJJJJ() {
        return false;
    }

    public abstract int LJJJLL(C0EZT c0ezt);

    public abstract C0FH0 LJJJZ();

    public abstract boolean LJJLI();

    public abstract InterfaceC387300F0j LJJLIIIIJ();

    public abstract long LJJLIIIJL();

    public abstract void LJJLJ();

    public final /* synthetic */ long LJJLL(float f) {
        return C0F05.LIZIZ(this, f);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0FGu] */
    public C0FH0() {
        Function1<InterfaceC389360F8h, Unit> function1 = PlaceableKt.LIZ;
        this.h = new C0F45(this) { // from class: X.0FGu
            public final C0FH0 LIZ;

            @Override // X.C0F45
            public final LayoutDirection LIZ() {
                return this.LIZ.getLayoutDirection();
            }

            @Override // X.C0F45
            public final int LIZIZ() {
                return this.LIZ.LJJJJL();
            }

            {
                this.LIZ = this;
            }
        };
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJLIIIJJIZ(float f) {
        return f * getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJL(int i) {
        return i / getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJLJ(float f) {
        return f / getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJIIZI(float f) {
        return LJJLL(LJLJLJ(f));
    }

    public final int LJJJLZIJ(C0EZT c0ezt) {
        int iLJJJLL;
        if (!LJJLI() || (iLJJJLL = LJJJLL(c0ezt)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        return iLJJJLL + C387380F0r.LIZJ(this.e);
    }

    public static void LJJLIIIJLLLLLLLZ(NodeCoordinator nodeCoordinator) {
        LayoutNode layoutNode;
        C0FHF c0fhf;
        NodeCoordinator nodeCoordinator2 = nodeCoordinator.j;
        if (nodeCoordinator2 != null) {
            layoutNode = nodeCoordinator2.i;
        } else {
            layoutNode = null;
        }
        if (!Intrinsics.areEqual(layoutNode, nodeCoordinator.i)) {
            nodeCoordinator.i.y.LJIILJJIL.s.LJI();
            return;
        }
        C0FKF c0fkfLJJIJIIJI = nodeCoordinator.i.y.LJIILJJIL.LJJIJIIJI();
        if (c0fkfLJJIJIIJI == null || (c0fhf = ((LayoutNodeLayoutDelegate.MeasurePassDelegate) c0fkfLJJIJIIJI).s) == null) {
            return;
        }
        c0fhf.LJI();
    }

    @Override // X.InterfaceC387420F0v
    public final InterfaceC387300F0j LJJIL(final int i, final int i2, final Map<C0EZT, Integer> map, final Function1<? super C0F45, Unit> function1) {
        if ((i & ViewCompat.MEASURED_STATE_MASK) == 0 && ((-16777216) & i2) == 0) {
            return new InterfaceC387300F0j() { // from class: X.0FGz
                @Override // X.InterfaceC387300F0j
                public final Map<C0EZT, Integer> LIZLLL() {
                    return map;
                }

                @Override // X.InterfaceC387300F0j
                public final int getHeight() {
                    return i2;
                }

                @Override // X.InterfaceC387300F0j
                public final int getWidth() {
                    return i;
                }

                @Override // X.InterfaceC387300F0j
                public final void LJFF() {
                    function1.invoke(this.h);
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Size(");
        sb.append(i);
        sb.append(" x ");
        sb.append(i2);
        sb.append(") is out of range. Each dimension must be between 0 and 16777215.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
