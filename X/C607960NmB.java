package X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NmB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607960NmB {
    public final Set<InterfaceC607970NmC> LIZ = new LinkedHashSet();

    public final void LIZIZ() {
        Iterator<InterfaceC607970NmC> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.LIZ.clear();
    }

    public final void LIZ(InterfaceC607970NmC... plugins) {
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        for (InterfaceC607970NmC interfaceC607970NmC : plugins) {
            interfaceC607970NmC.LIZJ();
        }
        CollectionsKt__MutableCollectionsKt.addAll(this.LIZ, plugins);
    }
}
