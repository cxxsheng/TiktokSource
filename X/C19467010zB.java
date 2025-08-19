package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10zB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19467010zB<T> extends AbstractC19467110zC {
    public final List<T> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public C19467010zB() {
        this(CollectionsKt__CollectionsKt.emptyList(), false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19467010zB(List<? extends T> list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
