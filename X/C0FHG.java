package X;

import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FHG, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FHG extends C0FH0 implements C0F3U {
    public final NodeCoordinator i;
    public Map<C0EZT, Integer> k;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC387300F0j f1544m;
    public long j = C387380F0r.LIZIZ;
    public final C0FHH l = new C0FHH(this);
    public final Map<C0EZT, Integer> n = new LinkedHashMap();

    @Override // X.C0F4Z
    public abstract int LJ(int i);

    @Override // X.C0F4Z
    public abstract int LJIIIIZZ(int i);

    @Override // X.C0F4Z
    public abstract int LJIILJJIL(int i);

    @Override // X.C0F4Z
    public abstract int LJIILL(int i);

    @Override // X.C0FH0, X.C0F11
    public final boolean LJJJJJ() {
        return true;
    }

    @Override // X.C0FH0
    public final long LJJLIIIJL() {
        return this.j;
    }

    @Override // X.C0FCX, X.C0F4Z
    public final Object LJJJ() {
        return this.i.LJJJ();
    }

    @Override // X.C0FH0
    public final boolean LJJLI() {
        if (this.f1544m != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0FH0
    public final void LJJLJ() {
        LJJJJLL(this.j, 0.0f, null);
    }

    public void LJJZZIII() {
        LJJLIIIIJ().LJFF();
    }

    @Override // X.InterfaceC371120Ea3
    public final float getDensity() {
        return this.i.getDensity();
    }

    @Override // X.InterfaceC371130Ea4
    public final float getFontScale() {
        return this.i.getFontScale();
    }

    @Override // X.C0F11
    public final LayoutDirection getLayoutDirection() {
        return this.i.i.r;
    }

    @Override // X.C0FH0
    public final C0FH0 LJJJZ() {
        NodeCoordinator nodeCoordinator = this.i.j;
        if (nodeCoordinator != null) {
            return nodeCoordinator.LJLJJL();
        }
        return null;
    }

    @Override // X.C0FH0
    public final InterfaceC387300F0j LJJLIIIIJ() {
        InterfaceC387300F0j interfaceC387300F0j = this.f1544m;
        if (interfaceC387300F0j != null) {
            return interfaceC387300F0j;
        }
        "LookaheadDelegate has not been measured yet when measureResult is requested.".toString();
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    public C0FHG(NodeCoordinator nodeCoordinator) {
        this.i = nodeCoordinator;
    }

    public final void LJL(long j) {
        if (!C387380F0r.LIZIZ(this.j, j)) {
            this.j = j;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.i.i.y.LJIILL;
            if (lookaheadPassDelegate != null) {
                lookaheadPassDelegate.LJJJZ();
            }
            C0FH0.LJJLIIIJLLLLLLLZ(this.i);
        }
    }

    public final long LJLI(C0FHG c0fhg) {
        long jLIZ = C387380F0r.LIZIZ;
        C0FHG c0fhgLJLJJL = this;
        while (!Intrinsics.areEqual(c0fhgLJLJJL, c0fhg)) {
            long j = c0fhgLJLJJL.j;
            jLIZ = C371070EZy.LIZ(((int) (jLIZ >> 32)) + ((int) (j >> 32)), C387380F0r.LIZJ(jLIZ) + C387380F0r.LIZJ(j));
            NodeCoordinator nodeCoordinator = c0fhgLJLJJL.i.k;
            Intrinsics.checkNotNull(nodeCoordinator);
            c0fhgLJLJJL = nodeCoordinator.LJLJJL();
            Intrinsics.checkNotNull(c0fhgLJLJJL);
        }
        return jLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIIL(X.InterfaceC387300F0j r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L15
            int r1 = r3.getWidth()
            int r0 = r3.getHeight()
            long r0 = X.C386400Eyh.LIZ(r1, r0)
            r2.LJJJJZ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L1a
        L15:
            r0 = 0
            r2.LJJJJZ(r0)
        L1a:
            X.0F0j r0 = r2.f1544m
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L6b
            if (r3 == 0) goto L6b
            java.util.Map<X.0EZT, java.lang.Integer> r0 = r2.k
            if (r0 == 0) goto L2e
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L3a
        L2e:
            java.util.Map r0 = r3.LIZLLL()
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L6b
        L3a:
            java.util.Map r1 = r3.LIZLLL()
            java.util.Map<X.0EZT, java.lang.Integer> r0 = r2.k
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6b
            androidx.compose.ui.node.NodeCoordinator r0 = r2.i
            androidx.compose.ui.node.LayoutNode r0 = r0.i
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r0.y
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r0.LJIILL
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.0FHE r0 = r0.p
            r0.LJI()
            java.util.Map<X.0EZT, java.lang.Integer> r1 = r2.k
            if (r1 != 0) goto L61
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r2.k = r1
        L61:
            r1.clear()
            java.util.Map r0 = r3.LIZLLL()
            r1.putAll(r0)
        L6b:
            r2.f1544m = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FHG.LJLIIIL(X.0F0j):void");
    }

    @Override // X.C0FCX
    public final void LJJJJLL(long j, float f, Function1<? super InterfaceC389360F8h, Unit> function1) {
        LJL(j);
        if (this.f) {
            return;
        }
        LJJZZIII();
    }
}
