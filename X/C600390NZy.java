package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600390NZy implements Comparable<C600390NZy> {
    public static final C600390NZy b = new C600390NZy(80);
    public static final C600390NZy c = new C600390NZy(90);
    public static final C600390NZy d = new C600390NZy(100);
    public final int a;

    public C600390NZy(int i) {
        this.a = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C600390NZy c600390NZy) {
        C600390NZy other = c600390NZy;
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(this.a, other.a);
    }
}
