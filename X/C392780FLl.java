package X;

import Y.AComparatorS62S0000000_8;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.TreeSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392780FLl {
    public final boolean LIZ = false;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS304S0000000_8.get$arr$(26));
    public final TreeSet<LayoutNode> LIZJ = new TreeSet<>(new AComparatorS62S0000000_8(0));

    public final boolean LIZJ() {
        return this.LIZJ.isEmpty();
    }

    public final String toString() {
        return this.LIZJ.toString();
    }

    public final LayoutNode LIZLLL() {
        LayoutNode layoutNodeFirst = this.LIZJ.first();
        LJ(layoutNodeFirst);
        return layoutNodeFirst;
    }

    public final boolean LIZIZ(LayoutNode layoutNode) {
        boolean zContains = this.LIZJ.contains(layoutNode);
        if (this.LIZ && zContains != ((Map) this.LIZIZ.getValue()).containsKey(layoutNode)) {
            "inconsistency in TreeSet".toString();
            throw new IllegalStateException("inconsistency in TreeSet");
        }
        return zContains;
    }

    public final void LIZ(LayoutNode layoutNode) {
        if (layoutNode.LJJIJIL()) {
            if (this.LIZ) {
                Integer num = (Integer) ((Map) this.LIZIZ.getValue()).get(layoutNode);
                if (num == null) {
                    ((Map) this.LIZIZ.getValue()).put(layoutNode, Integer.valueOf(layoutNode.j));
                } else {
                    if (num.intValue() != layoutNode.j) {
                        "invalid node depth".toString();
                        throw new IllegalStateException("invalid node depth");
                    }
                }
            }
            this.LIZJ.add(layoutNode);
            return;
        }
        "DepthSortedSet.add called on an unattached node".toString();
        throw new IllegalStateException("DepthSortedSet.add called on an unattached node");
    }

    public final boolean LJ(LayoutNode layoutNode) {
        Integer numValueOf;
        if (layoutNode.LJJIJIL()) {
            boolean zRemove = this.LIZJ.remove(layoutNode);
            if (this.LIZ) {
                Object objRemove = ((Map) this.LIZIZ.getValue()).remove(layoutNode);
                if (zRemove) {
                    numValueOf = Integer.valueOf(layoutNode.j);
                } else {
                    numValueOf = null;
                }
                if (!Intrinsics.areEqual(objRemove, numValueOf)) {
                    "invalid node depth".toString();
                    throw new IllegalStateException("invalid node depth");
                }
            }
            return zRemove;
        }
        "DepthSortedSet.remove called on an unattached node".toString();
        throw new IllegalStateException("DepthSortedSet.remove called on an unattached node");
    }
}
