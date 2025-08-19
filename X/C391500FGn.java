package X;

import android.view.ViewGroup;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.layout.ComposableSingletons$SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS584S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391500FGn implements InterfaceC2386321IMx {
    public final LayoutNode a;
    public AbstractC2386651IOe b;
    public InterfaceC391430FGg c;
    public int d;
    public int e;
    public int n;
    public int o;
    public final HashMap<LayoutNode, C391540FGr> f = new HashMap<>();
    public final HashMap<Object, LayoutNode> g = new HashMap<>();
    public final C391510FGo h = new C391510FGo(this);
    public final C391520FGp i = new C391520FGp(this);
    public final HashMap<Object, LayoutNode> j = new HashMap<>();
    public final C391410FGe k = new C391410FGe(0);
    public final Map<Object, InterfaceC391460FGj> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final C392820FLp<Object> f1543m = new C392820FLp<>(new Object[16]);
    public final String p = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    @Override // X.InterfaceC2386321IMx
    public final void LJ() {
        LIZJ(false);
    }

    @Override // X.InterfaceC2386321IMx
    public final void LJIIIZ() {
        LIZJ(true);
    }

    @Override // X.InterfaceC2386321IMx
    public final void onRelease() {
        LayoutNode layoutNode = this.a;
        layoutNode.k = true;
        Iterator<T> it = this.f.values().iterator();
        while (it.hasNext()) {
            InterfaceC391580FGv interfaceC391580FGv = ((C391540FGr) it.next()).LIZJ;
            if (interfaceC391580FGv != null) {
                interfaceC391580FGv.dispose();
            }
        }
        this.a.LJJJIL();
        layoutNode.k = false;
        this.f.clear();
        this.g.clear();
        this.o = 0;
        this.n = 0;
        this.j.clear();
        LIZIZ();
    }

    public final void LIZIZ() {
        int size = this.a.LJIJJLI().size();
        if (this.f.size() == size) {
            if ((size - this.n) - this.o >= 0) {
                if (this.j.size() == this.o) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Incorrect state. Precomposed children ");
                sb.append(this.o);
                sb.append(". Map size ");
                sb.append(this.j.size());
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Incorrect state. Total children ");
            sb2.append(size);
            sb2.append(". Reusable children ");
            sb2.append(this.n);
            sb2.append(". Precomposed children ");
            sb2.append(this.o);
            String strRelease2 = StringBuilderCache.release(sb2);
            strRelease2.toString();
            throw new IllegalArgumentException(strRelease2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Inconsistency between the count of nodes tracked by the state (");
        sb3.append(this.f.size());
        sb3.append(") and the children count on the SubcomposeLayout (");
        sb3.append(size);
        sb3.append("). Are you trying to use the state of the disposed SubcomposeLayout?");
        String strRelease3 = StringBuilderCache.release(sb3);
        strRelease3.toString();
        throw new IllegalArgumentException(strRelease3);
    }

    public final void LIZ(int i) {
        this.n = 0;
        int size = (this.a.LJIJJLI().size() - this.o) - 1;
        if (i <= size) {
            this.k.clear();
            if (i <= size) {
                int i2 = i;
                while (true) {
                    C391540FGr c391540FGr = this.f.get(this.a.LJIJJLI().get(i2));
                    Intrinsics.checkNotNull(c391540FGr);
                    this.k.a.add(c391540FGr.LIZ);
                    if (i2 == size) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.c.LIZIZ(this.k);
            C0FR4 c0fr4LIZ = C0FQP.LIZ();
            try {
                C0FR4 c0fr4LJIIIZ = c0fr4LIZ.LJIIIZ();
                boolean z = false;
                while (size >= i) {
                    try {
                        LayoutNode layoutNode = this.a.LJIJJLI().get(size);
                        C391540FGr c391540FGr2 = this.f.get(layoutNode);
                        Intrinsics.checkNotNull(c391540FGr2);
                        C391540FGr c391540FGr3 = c391540FGr2;
                        Object obj = c391540FGr3.LIZ;
                        if (this.k.contains(obj)) {
                            this.n++;
                            if (c391540FGr3.LJFF.getValue().booleanValue()) {
                                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.y;
                                LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = layoutNodeLayoutDelegate.LJIILJJIL;
                                LayoutNode.UsageByParent usageByParent = LayoutNode.UsageByParent.NotUsed;
                                measurePassDelegate.k = usageByParent;
                                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.LJIILL;
                                if (lookaheadPassDelegate != null) {
                                    lookaheadPassDelegate.i = usageByParent;
                                }
                                c391540FGr3.LJFF.setValue(Boolean.FALSE);
                                z = true;
                            }
                        } else {
                            LayoutNode layoutNode2 = this.a;
                            layoutNode2.k = true;
                            this.f.remove(layoutNode);
                            InterfaceC391580FGv interfaceC391580FGv = c391540FGr3.LIZJ;
                            if (interfaceC391580FGv != null) {
                                interfaceC391580FGv.dispose();
                            }
                            this.a.LJJJJ(size, 1);
                            layoutNode2.k = false;
                        }
                        this.g.remove(obj);
                        size--;
                    } catch (Throwable th) {
                        C0FR4.LJIILL(c0fr4LJIIIZ);
                        throw th;
                    }
                }
                C0FR4.LJIILL(c0fr4LJIIIZ);
                if (z) {
                    C0FQP.LIZLLL();
                }
            } finally {
                c0fr4LIZ.LIZJ();
            }
        }
        LIZIZ();
    }

    public final void LIZJ(boolean z) {
        this.o = 0;
        this.j.clear();
        int size = this.a.LJIJJLI().size();
        if (this.n != size) {
            this.n = size;
            C0FR4 c0fr4LIZ = C0FQP.LIZ();
            try {
                C0FR4 c0fr4LJIIIZ = c0fr4LIZ.LJIIIZ();
                for (int i = 0; i < size; i++) {
                    try {
                        LayoutNode layoutNode = this.a.LJIJJLI().get(i);
                        C391540FGr c391540FGr = this.f.get(layoutNode);
                        if (c391540FGr != null && c391540FGr.LJFF.getValue().booleanValue()) {
                            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.y;
                            LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = layoutNodeLayoutDelegate.LJIILJJIL;
                            LayoutNode.UsageByParent usageByParent = LayoutNode.UsageByParent.NotUsed;
                            measurePassDelegate.k = usageByParent;
                            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.LJIILL;
                            if (lookaheadPassDelegate != null) {
                                lookaheadPassDelegate.i = usageByParent;
                            }
                            if (z) {
                                InterfaceC391580FGv interfaceC391580FGv = c391540FGr.LIZJ;
                                if (interfaceC391580FGv != null) {
                                    interfaceC391580FGv.deactivate();
                                }
                                Boolean bool = Boolean.FALSE;
                                C388910F6o.LJIILIIL();
                                c391540FGr.LJFF = C388910F6o.LJ(bool, C385960Exz.LIZ);
                            } else {
                                c391540FGr.LJFF.setValue(Boolean.FALSE);
                            }
                            c391540FGr.LIZ = SubcomposeLayoutKt.LIZ;
                        }
                    } catch (Throwable th) {
                        C0FR4.LJIILL(c0fr4LJIIIZ);
                        throw th;
                    }
                }
                C0FR4.LJIILL(c0fr4LJIIIZ);
                c0fr4LIZ.LIZJ();
                this.g.clear();
            } catch (Throwable th2) {
                c0fr4LIZ.LIZJ();
                throw th2;
            }
        }
        LIZIZ();
    }

    public final LayoutNode LJI(Object obj) {
        int i;
        if (this.n == 0) {
            return null;
        }
        int size = this.a.LJIJJLI().size() - this.o;
        int i2 = size - this.n;
        int i3 = size - 1;
        int i4 = i3;
        while (true) {
            if (i4 < i2) {
                break;
            }
            C391540FGr c391540FGr = this.f.get(this.a.LJIJJLI().get(i4));
            Intrinsics.checkNotNull(c391540FGr);
            if (Intrinsics.areEqual(c391540FGr.LIZ, obj)) {
                i = i4;
                if (i == -1) {
                    break;
                }
            } else {
                i4--;
            }
        }
        while (i3 >= i2) {
            C391540FGr c391540FGr2 = this.f.get(this.a.LJIJJLI().get(i3));
            Intrinsics.checkNotNull(c391540FGr2);
            C391540FGr c391540FGr3 = c391540FGr2;
            Object obj2 = c391540FGr3.LIZ;
            if (obj2 != SubcomposeLayoutKt.LIZ && !this.c.LIZ(obj, obj2)) {
                i3--;
            } else {
                c391540FGr3.LIZ = obj;
                i4 = i3;
                i = i3;
                if (i == -1) {
                    return null;
                }
                if (i4 != i2) {
                    LayoutNode layoutNode = this.a;
                    layoutNode.k = true;
                    layoutNode.LJJIZ(i4, i2, 1);
                    layoutNode.k = false;
                }
                this.n--;
                LayoutNode layoutNode2 = this.a.LJIJJLI().get(i2);
                C391540FGr c391540FGr4 = this.f.get(layoutNode2);
                Intrinsics.checkNotNull(c391540FGr4);
                C391540FGr c391540FGr5 = c391540FGr4;
                Boolean bool = Boolean.TRUE;
                C388910F6o.LJIILIIL();
                c391540FGr5.LJFF = C388910F6o.LJ(bool, C385960Exz.LIZ);
                c391540FGr5.LJ = true;
                c391540FGr5.LIZLLL = true;
                return layoutNode2;
            }
        }
        return null;
    }

    public C391500FGn(LayoutNode layoutNode, InterfaceC391430FGg interfaceC391430FGg) {
        this.a = layoutNode;
        this.c = interfaceC391430FGg;
    }

    public final InterfaceC391460FGj LIZLLL(final Object obj, Function2<? super C0F5S, ? super Integer, Unit> function2) {
        if (!this.a.LJJIJIL()) {
            return new InterfaceC391460FGj() { // from class: X.0FGw
                @Override // X.InterfaceC391460FGj
                public final /* synthetic */ int LIZ() {
                    return 0;
                }

                @Override // X.InterfaceC391460FGj
                public final /* synthetic */ void LIZIZ(int i, long j) {
                }

                @Override // X.InterfaceC391460FGj
                public final void dispose() {
                }
            };
        }
        LIZIZ();
        if (!this.g.containsKey(obj)) {
            this.l.remove(obj);
            HashMap<Object, LayoutNode> map = this.j;
            LayoutNode layoutNodeLJI = map.get(obj);
            if (layoutNodeLJI == null) {
                layoutNodeLJI = LJI(obj);
                if (layoutNodeLJI != null) {
                    int iIndexOf = this.a.LJIJJLI().indexOf(layoutNodeLJI);
                    int size = this.a.LJIJJLI().size();
                    LayoutNode layoutNode = this.a;
                    layoutNode.k = true;
                    layoutNode.LJJIZ(iIndexOf, size, 1);
                    layoutNode.k = false;
                    this.o++;
                } else {
                    int size2 = this.a.LJIJJLI().size();
                    layoutNodeLJI = new LayoutNode(true, 2, 0);
                    LayoutNode layoutNode2 = this.a;
                    layoutNode2.k = true;
                    layoutNode2.LJJIIJZLJL(size2, layoutNodeLJI);
                    layoutNode2.k = false;
                    this.o++;
                }
                map.put(obj, layoutNodeLJI);
            }
            LJFF(layoutNodeLJI, obj, function2);
        }
        return new InterfaceC391460FGj() { // from class: X.0FGq
            @Override // X.InterfaceC391460FGj
            public final int LIZ() {
                LayoutNode layoutNode3 = this.LIZ.j.get(obj);
                if (layoutNode3 != null) {
                    return layoutNode3.LJIJI().size();
                }
                return 0;
            }

            @Override // X.InterfaceC391460FGj
            public final void dispose() {
                this.LIZ.LIZIZ();
                LayoutNode layoutNodeRemove = this.LIZ.j.remove(obj);
                if (layoutNodeRemove != null) {
                    C391500FGn c391500FGn = this.LIZ;
                    if (c391500FGn.o > 0) {
                        int iIndexOf2 = c391500FGn.a.LJIJJLI().indexOf(layoutNodeRemove);
                        int size3 = this.LIZ.a.LJIJJLI().size();
                        C391500FGn c391500FGn2 = this.LIZ;
                        int i = c391500FGn2.o;
                        if (iIndexOf2 >= size3 - i) {
                            c391500FGn2.n++;
                            c391500FGn2.o = i - 1;
                            int size4 = c391500FGn2.a.LJIJJLI().size();
                            C391500FGn c391500FGn3 = this.LIZ;
                            int i2 = (size4 - c391500FGn3.o) - c391500FGn3.n;
                            LayoutNode layoutNode3 = c391500FGn3.a;
                            layoutNode3.k = true;
                            layoutNode3.LJJIZ(iIndexOf2, i2, 1);
                            layoutNode3.k = false;
                            this.LIZ.LIZ(i2);
                            return;
                        }
                        "Item is not in pre-composed item range".toString();
                        throw new IllegalStateException("Item is not in pre-composed item range");
                    }
                    "No pre-composed items to dispose".toString();
                    throw new IllegalStateException("No pre-composed items to dispose");
                }
            }

            @Override // X.InterfaceC391460FGj
            public final void LIZIZ(int i, long j) {
                LayoutNode layoutNode3 = this.LIZ.j.get(obj);
                if (layoutNode3 != null && layoutNode3.LJJIJIL()) {
                    int size3 = layoutNode3.LJIJI().size();
                    if (i >= 0 && i < size3) {
                        if (!layoutNode3.LJJIJL()) {
                            LayoutNode layoutNode4 = this.LIZ.a;
                            layoutNode4.k = true;
                            C0FBS.LIZ(layoutNode3).LIZ(layoutNode3.LJIJI().get(i), j);
                            layoutNode4.k = false;
                            return;
                        }
                        "Pre-measure called on node that is not placed".toString();
                        throw new IllegalArgumentException("Pre-measure called on node that is not placed");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Index (");
                    sb.append(i);
                    sb.append(") is out of bound of [0, ");
                    sb.append(size3);
                    sb.append(')');
                    throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
                }
            }
        };
    }

    public final void LJFF(LayoutNode layoutNode, Object obj, Function2<? super C0F5S, ? super Integer, Unit> function2) {
        boolean zLIZLLL;
        HashMap<LayoutNode, C391540FGr> map = this.f;
        C391540FGr c391540FGr = map.get(layoutNode);
        if (c391540FGr == null) {
            c391540FGr = new C391540FGr(obj, ComposableSingletons$SubcomposeLayoutKt.LIZ);
            map.put(layoutNode, c391540FGr);
        }
        C391540FGr c391540FGr2 = c391540FGr;
        InterfaceC391580FGv interfaceC391580FGv = c391540FGr2.LIZJ;
        if (interfaceC391580FGv != null) {
            zLIZLLL = interfaceC391580FGv.LIZLLL();
        } else {
            zLIZLLL = true;
        }
        if (c391540FGr2.LIZIZ != function2 || zLIZLLL || c391540FGr2.LIZLLL) {
            c391540FGr2.LIZIZ = function2;
            C0FR4 c0fr4LIZ = C0FQP.LIZ();
            try {
                C0FR4 c0fr4LJIIIZ = c0fr4LIZ.LJIIIZ();
                try {
                    LayoutNode layoutNode2 = this.a;
                    layoutNode2.k = true;
                    Function2<? super C0F5S, ? super Integer, Unit> function22 = c391540FGr2.LIZIZ;
                    InterfaceC391580FGv c1iou = c391540FGr2.LIZJ;
                    AbstractC2386651IOe abstractC2386651IOe = this.b;
                    if (abstractC2386651IOe != null) {
                        boolean z = c391540FGr2.LJ;
                        ComposableLambdaImpl composableLambdaImpl = new ComposableLambdaImpl(-1750409193, new ALambdaS584S0200000_8(c391540FGr2, (C391540FGr) function22, (Function2<? super C0F5S, ? super Integer, Unit>) 6), true);
                        if (c1iou == null || c1iou.isDisposed()) {
                            ViewGroup.LayoutParams layoutParams = C0FH3.LIZ;
                            c1iou = new C1IOU(abstractC2386651IOe, new C391600FGx(layoutNode));
                        }
                        if (z) {
                            c1iou.LJIIZILJ(composableLambdaImpl);
                        } else {
                            c1iou.LJ(composableLambdaImpl);
                        }
                        c391540FGr2.LIZJ = c1iou;
                        c391540FGr2.LJ = false;
                        layoutNode2.k = false;
                        C0FR4.LJIILL(c0fr4LJIIIZ);
                        c0fr4LIZ.LIZJ();
                        c391540FGr2.LIZLLL = false;
                        return;
                    }
                    "parent composition reference not set".toString();
                    throw new IllegalStateException("parent composition reference not set");
                } catch (Throwable th) {
                    C0FR4.LJIILL(c0fr4LJIIIZ);
                    throw th;
                }
            } catch (Throwable th2) {
                c0fr4LIZ.LIZJ();
                throw th2;
            }
        }
    }
}
