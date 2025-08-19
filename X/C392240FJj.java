package X;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392240FJj extends C0FHG {
    @Override // X.C0FHG
    public final void LJJZZIII() {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.i.i.y.LJIILL;
        Intrinsics.checkNotNull(lookaheadPassDelegate);
        lookaheadPassDelegate.LJJLIIIIJ();
    }

    public C392240FJj(C392230FJi c392230FJi) {
        super(c392230FJi);
    }

    @Override // X.C0FHG, X.C0F4Z
    public final int LJ(int i) {
        C392250FJk c392250FJk = this.i.i.p;
        C0FH2 c0fh2LIZ = c392250FJk.LIZ();
        LayoutNode layoutNode = c392250FJk.LIZ;
        return c0fh2LIZ.LIZJ(layoutNode.x.LIZJ, layoutNode.LJIIZILJ(), i);
    }

    @Override // X.C0FHG, X.C0F4Z
    public final int LJIIIIZZ(int i) {
        C392250FJk c392250FJk = this.i.i.p;
        C0FH2 c0fh2LIZ = c392250FJk.LIZ();
        LayoutNode layoutNode = c392250FJk.LIZ;
        return c0fh2LIZ.LIZ(layoutNode.x.LIZJ, layoutNode.LJIIZILJ(), i);
    }

    @Override // X.C0FHG, X.C0F4Z
    public final int LJIILJJIL(int i) {
        C392250FJk c392250FJk = this.i.i.p;
        C0FH2 c0fh2LIZ = c392250FJk.LIZ();
        LayoutNode layoutNode = c392250FJk.LIZ;
        return c0fh2LIZ.LIZLLL(layoutNode.x.LIZJ, layoutNode.LJIIZILJ(), i);
    }

    @Override // X.C0FHG, X.C0F4Z
    public final int LJIILL(int i) {
        C392250FJk c392250FJk = this.i.i.p;
        C0FH2 c0fh2LIZ = c392250FJk.LIZ();
        LayoutNode layoutNode = c392250FJk.LIZ;
        return c0fh2LIZ.LIZIZ(layoutNode.x.LIZJ, layoutNode.LJIIZILJ(), i);
    }

    @Override // X.C0F3U
    public final C0FCX LJJI(long j) {
        LJJJJZI(j);
        C392820FLp<LayoutNode> c392820FLpLJJIII = this.i.i.LJJIII();
        int i = c392820FLpLJJIII.c;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
            int i2 = 0;
            do {
                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeArr[i2].y.LJIILL;
                Intrinsics.checkNotNull(lookaheadPassDelegate);
                lookaheadPassDelegate.i = LayoutNode.UsageByParent.NotUsed;
                i2++;
            } while (i2 < i);
        }
        LayoutNode layoutNode = this.i.i;
        LJLIIIL(layoutNode.o.LJ(this, layoutNode.LJIIZILJ(), j));
        return this;
    }

    @Override // X.C0FH0
    public final int LJJJLL(C0EZT c0ezt) {
        int iIntValue;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.i.i.y.LJIILL;
        Intrinsics.checkNotNull(lookaheadPassDelegate);
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
        if (layoutNodeLayoutDelegate.LIZJ == LayoutNode.LayoutState.LookaheadMeasuring) {
            C0FHE c0fhe = lookaheadPassDelegate.p;
            c0fhe.LJFF = true;
            if (c0fhe.LIZIZ) {
                layoutNodeLayoutDelegate.LJII = true;
                layoutNodeLayoutDelegate.LJIIIIZZ = true;
            }
        } else {
            lookaheadPassDelegate.p.LJI = true;
        }
        C0FHG c0fhg = lookaheadPassDelegate.LJJJJI().I;
        if (c0fhg != null) {
            c0fhg.g = true;
        }
        lookaheadPassDelegate.LJIJJ();
        C0FHG c0fhg2 = lookaheadPassDelegate.LJJJJI().I;
        if (c0fhg2 != null) {
            c0fhg2.g = false;
        }
        Integer num = (Integer) ((HashMap) lookaheadPassDelegate.p.LJIIIIZZ).get(c0ezt);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = Integer.MIN_VALUE;
        }
        this.n.put(c0ezt, Integer.valueOf(iIntValue));
        return iIntValue;
    }
}
