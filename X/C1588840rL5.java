package X;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rL5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588840rL5 implements InterfaceC1589230rLi {
    public static final C1588840rL5 LIZ = new C1588840rL5();
    public static final List<C1588810rL2> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(C1588810rL2.LIZ);

    @Override // X.InterfaceC1589230rLi
    public final void LIZ(AbstractC1587520rIx<?> msg, InterfaceC1588880rL9 config) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(config, "config");
        Iterator<T> it = LIZIZ.iterator();
        while (it.hasNext()) {
            ((C1588810rL2) it.next()).LIZ(msg, config);
        }
    }
}
