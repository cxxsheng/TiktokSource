package X;

import androidx.compose.ui.node.NodeCoordinator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Ezd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386980Ezd extends C0FK7 implements InterfaceC372910Ecw {
    public Function1<? super InterfaceC372210Ebo, Unit> n;

    public C386980Ezd(Function1<? super InterfaceC372210Ebo, Unit> function1) {
        this.n = function1;
    }

    @Override // X.InterfaceC372910Ecw
    public final void LJJIIZ(NodeCoordinator nodeCoordinator) {
        this.n.invoke(nodeCoordinator);
    }
}
