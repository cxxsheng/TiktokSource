package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iYL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251100iYL {
    public static final C1251100iYL LIZIZ = new C1251100iYL("main");
    public static final C1251100iYL LIZJ = new C1251100iYL("push");
    public static final C1251100iYL LIZLLL = new C1251100iYL("external");
    public static final C1251100iYL LJ = new C1251100iYL("inner");
    public static final C1251100iYL LJFF = new C1251100iYL("unknown");
    public final String LIZ;

    public final String toString() {
        return this.LIZ;
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public C1251100iYL(String str) {
        this.LIZ = str;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C1251100iYL) && Intrinsics.areEqual(this.LIZ, ((C1251100iYL) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
