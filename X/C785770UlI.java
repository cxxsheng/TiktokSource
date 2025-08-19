package X;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785770UlI<T> implements Comparator {
    public static final C785770UlI<T> a = new C785770UlI<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer num = (Integer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        Intrinsics.checkNotNull(num);
        return iIntValue - num.intValue();
    }
}
