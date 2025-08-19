package X;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0FGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391510FGo implements InterfaceC388100F3l {
    public LayoutDirection a = LayoutDirection.Rtl;
    public float b;
    public float c;
    public final /* synthetic */ C391500FGn d;

    public final /* synthetic */ long LIZLLL(float f) {
        return C0F05.LIZIZ(this, f);
    }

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

    @Override // X.InterfaceC371120Ea3
    public final float getDensity() {
        return this.b;
    }

    @Override // X.InterfaceC371130Ea4
    public final float getFontScale() {
        return this.c;
    }

    @Override // X.C0F11
    public final LayoutDirection getLayoutDirection() {
        return this.a;
    }

    @Override // X.C0F11
    public final boolean LJJJJJ() {
        LayoutNode.LayoutState layoutState = this.d.a.y.LIZJ;
        if (layoutState != LayoutNode.LayoutState.LookaheadLayingOut && layoutState != LayoutNode.LayoutState.LookaheadMeasuring) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJJLIIIJJIZ(float f) {
        return f * getDensity();
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJL(int i) {
        return i / this.b;
    }

    @Override // X.InterfaceC371120Ea3
    public final float LJLJLJ(float f) {
        return f / getDensity();
    }

    public C391510FGo(C391500FGn c391500FGn) {
        this.d = c391500FGn;
    }

    @Override // X.InterfaceC371120Ea3
    public final long LJJIIZI(float f) {
        return LIZLLL(LJLJLJ(f));
    }

    @Override // X.InterfaceC388100F3l
    public final List<C0F3U> LJJZ(Object obj, Function2<? super C0F5S, ? super Integer, Unit> function2) {
        C391500FGn c391500FGn = this.d;
        c391500FGn.LIZIZ();
        LayoutNode.LayoutState layoutState = c391500FGn.a.y.LIZJ;
        LayoutNode.LayoutState layoutState2 = LayoutNode.LayoutState.Measuring;
        if (layoutState != layoutState2 && layoutState != LayoutNode.LayoutState.LayingOut && layoutState != LayoutNode.LayoutState.LookaheadMeasuring && layoutState != LayoutNode.LayoutState.LookaheadLayingOut) {
            "subcompose can only be used inside the measure or layout blocks".toString();
            throw new IllegalStateException("subcompose can only be used inside the measure or layout blocks");
        }
        HashMap<Object, LayoutNode> map = c391500FGn.g;
        LayoutNode layoutNodeRemove = map.get(obj);
        if (layoutNodeRemove == null) {
            layoutNodeRemove = c391500FGn.j.remove(obj);
            if (layoutNodeRemove != null) {
                int i = c391500FGn.o;
                if (i > 0) {
                    c391500FGn.o = i - 1;
                } else {
                    "Check failed.".toString();
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                layoutNodeRemove = c391500FGn.LJI(obj);
                if (layoutNodeRemove == null) {
                    int i2 = c391500FGn.d;
                    layoutNodeRemove = new LayoutNode(true, 2, 0);
                    LayoutNode layoutNode = c391500FGn.a;
                    layoutNode.k = true;
                    layoutNode.LJJIIJZLJL(i2, layoutNodeRemove);
                    layoutNode.k = false;
                }
            }
            map.put(obj, layoutNodeRemove);
        }
        LayoutNode layoutNode2 = layoutNodeRemove;
        if (CollectionsKt___CollectionsKt.getOrNull(c391500FGn.a.LJIJJLI(), c391500FGn.d) != layoutNode2) {
            int iIndexOf = c391500FGn.a.LJIJJLI().indexOf(layoutNode2);
            int i3 = c391500FGn.d;
            if (iIndexOf >= i3) {
                if (i3 != iIndexOf) {
                    LayoutNode layoutNode3 = c391500FGn.a;
                    layoutNode3.k = true;
                    layoutNode3.LJJIZ(iIndexOf, i3, 1);
                    layoutNode3.k = false;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Key \"");
                sb.append(obj);
                sb.append("\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
        }
        c391500FGn.d++;
        c391500FGn.LJFF(layoutNode2, obj, function2);
        if (layoutState != layoutState2 && layoutState != LayoutNode.LayoutState.LayingOut) {
            return layoutNode2.LJIIZILJ();
        }
        return layoutNode2.LJIJ();
    }

    @Override // X.InterfaceC387420F0v
    public final InterfaceC387300F0j LJJIL(final int i, final int i2, final Map<C0EZT, Integer> map, final Function1<? super C0F45, Unit> function1) {
        if ((i & ViewCompat.MEASURED_STATE_MASK) == 0 && ((-16777216) & i2) == 0) {
            final C391500FGn c391500FGn = this.d;
            return new InterfaceC387300F0j() { // from class: X.0FGs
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
                    C0FHG c0fhg;
                    if (this.LJJJJJ() && (c0fhg = c391500FGn.a.x.LIZIZ.I) != null) {
                        function1.invoke(c0fhg.h);
                    } else {
                        function1.invoke(c391500FGn.a.x.LIZIZ.h);
                    }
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
