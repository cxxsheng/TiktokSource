package X;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0FGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391520FGp implements InterfaceC388100F3l, InterfaceC387420F0v {
    public final /* synthetic */ C391510FGo a;
    public final /* synthetic */ C391500FGn b;

    @Override // X.InterfaceC371120Ea3
    public final long LJJII(long j) {
        C391510FGo c391510FGo = this.a;
        c391510FGo.getClass();
        return C386950Eza.LIZJ(c391510FGo, j);
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJIIZI(float f) {
        return this.a.LJJIIZI(f);
    }

    @Override // X.InterfaceC371120Ea3
    public final int LJJIJIIJIL(float f) {
        C391510FGo c391510FGo = this.a;
        c391510FGo.getClass();
        return C386950Eza.LIZ(f, c391510FGo);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJIJIL(long j) {
        C391510FGo c391510FGo = this.a;
        c391510FGo.getClass();
        return C386950Eza.LIZIZ(c391510FGo, j);
    }

    @Override // X.InterfaceC387420F0v
    public final InterfaceC387300F0j LJJIL(int i, int i2, Map<C0EZT, Integer> map, Function1<? super C0F45, Unit> function1) {
        return this.a.LJJIL(i, i2, map, function1);
    }

    @Override // X.InterfaceC371130Ea4
    public final float LJJJIL(long j) {
        C391510FGo c391510FGo = this.a;
        c391510FGo.getClass();
        return C0F05.LIZ(c391510FGo, j);
    }

    @Override // X.C0F11
    public final boolean LJJJJJ() {
        return this.a.LJJJJJ();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJL(int i) {
        return this.a.LJLJL(i);
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJLJ(float f) {
        return this.a.LJLJLJ(f);
    }

    @Override // X.InterfaceC371120Ea3
    public final float getDensity() {
        return this.a.b;
    }

    @Override // X.InterfaceC371130Ea4
    public final float getFontScale() {
        return this.a.c;
    }

    @Override // X.C0F11
    public final LayoutDirection getLayoutDirection() {
        return this.a.a;
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJLIIIJJIZ(float f) {
        return f * this.a.getDensity();
    }

    public C391520FGp(C391500FGn c391500FGn) {
        this.b = c391500FGn;
        this.a = c391500FGn.h;
    }

    @Override // X.InterfaceC388100F3l
    public final List<C0F3U> LJJZ(Object obj, Function2<? super C0F5S, ? super Integer, Unit> function2) {
        List<C0F3U> listLJIJ;
        LayoutNode layoutNode = this.b.g.get(obj);
        if (layoutNode != null && (listLJIJ = layoutNode.LJIJ()) != null) {
            return listLJIJ;
        }
        C391500FGn c391500FGn = this.b;
        C392820FLp<Object> c392820FLp = c391500FGn.f1543m;
        int i = c392820FLp.c;
        int i2 = c391500FGn.e;
        if (i >= i2) {
            if (i == i2) {
                c392820FLp.LIZIZ(obj);
            } else {
                c392820FLp.LJIILJJIL(i2, obj);
            }
            c391500FGn.e++;
            if (!c391500FGn.j.containsKey(obj)) {
                c391500FGn.l.put(obj, c391500FGn.LIZLLL(obj, function2));
                LayoutNode layoutNode2 = c391500FGn.a;
                if (layoutNode2.y.LIZJ == LayoutNode.LayoutState.LayingOut) {
                    layoutNode2.LJJJJIZL(true);
                } else {
                    LayoutNode.LJJJJJ(layoutNode2, true, 2);
                }
            }
            LayoutNode layoutNode3 = c391500FGn.j.get(obj);
            if (layoutNode3 != null) {
                List<LayoutNodeLayoutDelegate.MeasurePassDelegate> listLJJJLL = layoutNode3.y.LJIILJJIL.LJJJLL();
                C392830FLq c392830FLq = (C392830FLq) listLJJJLL;
                int i3 = c392830FLq.a.c;
                for (int i4 = 0; i4 < i3; i4++) {
                    LayoutNodeLayoutDelegate.this.LIZIZ = true;
                }
                return listLJJJLL;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        "Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.".toString();
        throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
    }
}
