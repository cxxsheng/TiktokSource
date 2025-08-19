package X;

import Y.AComparatorS66S0000000_12;
import Y.AComparatorS67S0000000_13;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M8o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C567790M8o implements InterfaceC567750M8k {
    public final List<C567780M8n> LIZ = CollectionsKt__CollectionsJVMKt.listOf(new C567780M8n());
    public final AComparatorS67S0000000_13 LIZIZ = new AComparatorS67S0000000_13(0);
    public final AComparatorS66S0000000_12 LIZJ = new AComparatorS66S0000000_12(0);

    @Override // X.InterfaceC567750M8k, X.InterfaceC567550M7q
    public final Comparator<C567780M8n> getComparator() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC567750M8k
    public Comparator<InterfaceC568000M9j> LIZ(C567780M8n groupKey) {
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        return this.LIZJ;
    }

    @Override // X.InterfaceC567550M7q
    public final List<C567780M8n> LIZJ(InterfaceC568000M9j item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.LIZ;
    }
}
