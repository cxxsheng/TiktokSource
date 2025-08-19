package X;

import androidx.compose.foundation.FocusedBoundsKt;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ebe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372110Ebe extends C0FK7 implements InterfaceC372140Ebh, InterfaceC372910Ecw {
    public boolean n;
    public InterfaceC372210Ebo o;

    @Override // X.InterfaceC372140Ebh
    public final /* synthetic */ Object LJLJJLL(C372070Eba c372070Eba) {
        return C390070FBa.LIZ(this, c372070Eba);
    }

    @Override // X.InterfaceC372140Ebh
    public final AbstractC372100Ebd LJIJJLI() {
        return C372060EbZ.LIZ;
    }

    @Override // X.InterfaceC372910Ecw
    public final void LJJIIZ(NodeCoordinator nodeCoordinator) {
        Function1 function1;
        Function1 function12;
        this.o = nodeCoordinator;
        if (!this.n) {
            return;
        }
        if (nodeCoordinator.isAttached()) {
            InterfaceC372210Ebo interfaceC372210Ebo = this.o;
            if (interfaceC372210Ebo != null) {
                Intrinsics.checkNotNull(interfaceC372210Ebo);
                if (interfaceC372210Ebo.isAttached() && this.f1548m && (function12 = (Function1) C390070FBa.LIZ(this, FocusedBoundsKt.LIZ)) != null) {
                    function12.invoke(this.o);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.f1548m || (function1 = (Function1) C390070FBa.LIZ(this, FocusedBoundsKt.LIZ)) == null) {
            return;
        }
        function1.invoke(null);
    }
}
