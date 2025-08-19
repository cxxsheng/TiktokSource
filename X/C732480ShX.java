package X;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ShX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732480ShX<T> implements Comparator {
    public static final C732480ShX<T> a = new C732480ShX<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C2312821FYf o1 = (C2312821FYf) obj;
        C2312821FYf o2 = (C2312821FYf) obj2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return o2.b - o1.b;
    }
}
