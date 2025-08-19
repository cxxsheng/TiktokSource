package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608960Nnn implements InterfaceC609470Noc {
    public final List<InterfaceC609470Noc> a;

    @Override // X.InterfaceC609470Noc
    public final void LJJIIZI() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC609470Noc) it.next()).LJJIIZI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C608960Nnn(List<? extends InterfaceC609470Noc> children) {
        Intrinsics.checkNotNullParameter(children, "children");
        this.a = children;
    }
}
