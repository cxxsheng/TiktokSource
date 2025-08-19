package X;

import androidx.compose.ui.node.NodeCoordinator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391880FHz extends C0FHG {
    public final /* synthetic */ C391870FHy o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C391880FHz(C391870FHy c391870FHy) {
        super(c391870FHy);
        this.o = c391870FHy;
    }

    @Override // X.C0FH0
    public final int LJJJLL(C0EZT c0ezt) {
        int iLIZ = C0FH1.LIZ(this, c0ezt);
        this.n.put(c0ezt, Integer.valueOf(iLIZ));
        return iLIZ;
    }

    @Override // X.C0FHG, X.C0F4Z
    public final int LJ(int i) {
        C391870FHy c391870FHy = this.o;
        C0FI0 c0fi0 = c391870FHy.H;
        NodeCoordinator nodeCoordinator = c391870FHy.j;
        Intrinsics.checkNotNull(nodeCoordinator);
        C0FHG c0fhgLJLJJL = nodeCoordinator.LJLJJL();
        Intrinsics.checkNotNull(c0fhgLJLJJL);
        return c0fi0.LJLIIL(this, c0fhgLJLJJL, i);
    }

    @Override // X.C0FHG, X.C0F4Z
    public final int LJIIIIZZ(int i) {
        C391870FHy c391870FHy = this.o;
        C0FI0 c0fi0 = c391870FHy.H;
        NodeCoordinator nodeCoordinator = c391870FHy.j;
        Intrinsics.checkNotNull(nodeCoordinator);
        C0FHG c0fhgLJLJJL = nodeCoordinator.LJLJJL();
        Intrinsics.checkNotNull(c0fhgLJLJJL);
        return c0fi0.LJJJZ(this, c0fhgLJLJJL, i);
    }

    @Override // X.C0FHG, X.C0F4Z
    public final int LJIILJJIL(int i) {
        C391870FHy c391870FHy = this.o;
        C0FI0 c0fi0 = c391870FHy.H;
        NodeCoordinator nodeCoordinator = c391870FHy.j;
        Intrinsics.checkNotNull(nodeCoordinator);
        C0FHG c0fhgLJLJJL = nodeCoordinator.LJLJJL();
        Intrinsics.checkNotNull(c0fhgLJLJJL);
        return c0fi0.LJLILLLLZI(this, c0fhgLJLJJL, i);
    }

    @Override // X.C0FHG, X.C0F4Z
    public final int LJIILL(int i) {
        C391870FHy c391870FHy = this.o;
        C0FI0 c0fi0 = c391870FHy.H;
        NodeCoordinator nodeCoordinator = c391870FHy.j;
        Intrinsics.checkNotNull(nodeCoordinator);
        C0FHG c0fhgLJLJJL = nodeCoordinator.LJLJJL();
        Intrinsics.checkNotNull(c0fhgLJLJJL);
        return c0fi0.LJJLJ(this, c0fhgLJLJJL, i);
    }

    @Override // X.C0F3U
    public final C0FCX LJJI(long j) {
        C391870FHy c391870FHy = this.o;
        LJJJJZI(j);
        c391870FHy.I = new C0F43(j);
        C0FI0 c0fi0 = c391870FHy.H;
        NodeCoordinator nodeCoordinator = c391870FHy.j;
        Intrinsics.checkNotNull(nodeCoordinator);
        C0FHG c0fhgLJLJJL = nodeCoordinator.LJLJJL();
        Intrinsics.checkNotNull(c0fhgLJLJJL);
        LJLIIIL(c0fi0.LJ(this, c0fhgLJLJJL, j));
        return this;
    }
}
