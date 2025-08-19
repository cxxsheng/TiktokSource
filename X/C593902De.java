package X;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02De, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C593902De<T> implements Comparator {
    public static final C593902De<T> a = new C593902De<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer num = (Integer) obj2;
        int iIntValue = ((Integer) obj).intValue();
        Intrinsics.checkNotNull(num);
        return iIntValue - num.intValue();
    }
}
