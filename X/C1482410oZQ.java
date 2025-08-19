package X;

import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oZQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482410oZQ implements InterfaceC1482620oZl {
    public static final C1482410oZQ LIZ = new C1482410oZQ();
    public static final Collection<InterfaceC1486220ofZ> LIZIZ = new CopyOnWriteArrayList();
    public static final Collection<InterfaceC1423620n2b> LIZJ = new CopyOnWriteArrayList();

    @Override // X.InterfaceC1482620oZl
    public final void LLII(C1486400ofr provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        ((CopyOnWriteArrayList) LIZIZ).add(provider);
    }
}
