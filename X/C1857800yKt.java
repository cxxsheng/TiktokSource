package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857800yKt extends C1708580uSD {
    public final boolean b;
    public final String c;
    public final String d;

    public C1857800yKt() {
        this(7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1857800yKt)) {
            return false;
        }
        C1857800yKt c1857800yKt = (C1857800yKt) obj;
        return this.b == c1857800yKt.b && Intrinsics.areEqual(this.c, c1857800yKt.c) && Intrinsics.areEqual(this.d, c1857800yKt.d);
    }

    public final int hashCode() {
        int i = (this.b ? 1231 : 1237) * 31;
        String str = this.c;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveTopbarState(show=");
        sb.append(this.b);
        sb.append(", titleText=");
        sb.append(this.c);
        sb.append(", btnText=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public /* synthetic */ C1857800yKt(int i) {
        this(false, null, null);
    }

    public C1857800yKt(boolean z, String str, String str2) {
        super(z);
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static C1857800yKt LIZIZ(C1857800yKt c1857800yKt, boolean z, String str, String str2, int i) {
        if ((i & 1) != 0) {
            z = c1857800yKt.b;
        }
        if ((i & 2) != 0) {
            str = c1857800yKt.c;
        }
        if ((i & 4) != 0) {
            str2 = c1857800yKt.d;
        }
        c1857800yKt.getClass();
        return new C1857800yKt(z, str, str2);
    }
}
