package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592430rQs implements InterfaceC1620450sA4 {
    public final String LIZ;
    public final int LIZIZ;

    @Override // X.InterfaceC1620450sA4
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1620450sA4
    public final String LJ() {
        return "SimpleStrategy";
    }

    @Override // X.InterfaceC1620450sA4
    public final String LIZLLL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1620450sA4
    public final List<String> LIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC1620450sA4
    public final Object LIZJ() {
        return Integer.valueOf(this.LIZIZ);
    }

    @Override // X.InterfaceC1620450sA4
    public final List<String> LJFF() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public C1592430rQs(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = i;
    }
}
