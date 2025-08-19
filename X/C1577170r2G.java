package X;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r2G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577170r2G<T> implements Comparator {
    public static final C1577170r2G<T> a = new C1577170r2G<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) obj;
        AbstractC1587520rIx abstractC1587520rIx2 = (AbstractC1587520rIx) obj2;
        if (abstractC1587520rIx == null) {
            return 1;
        }
        if (abstractC1587520rIx2 == null) {
            return -1;
        }
        long jLongValue = abstractC1587520rIx.LJIIZILJ().longValue();
        Long lLJIIZILJ = abstractC1587520rIx2.LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(lLJIIZILJ, "getMessageReceiveTime(...)");
        return (int) (jLongValue - lLJIIZILJ.longValue());
    }
}
