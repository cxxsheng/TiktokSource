package X;

import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1561450qcu {
    public final LinkedList<C1569840qqR> LIZ;

    public final C1569840qqR LIZ() {
        C1569840qqR c1569840qqRPeek = this.LIZ.peek();
        if (c1569840qqRPeek == null) {
            return new C1569840qqR("", null);
        }
        return c1569840qqRPeek;
    }

    public AbstractC1561450qcu(C1569840qqR trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        LinkedList<C1569840qqR> linkedList = new LinkedList<>();
        linkedList.add(trace);
        this.LIZ = linkedList;
    }
}
