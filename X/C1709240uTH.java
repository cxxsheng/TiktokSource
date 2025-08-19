package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uTH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709240uTH extends C1708580uSD {
    public final boolean b;
    public final boolean c;
    public final String d;
    public final String e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1709240uTH)) {
            return false;
        }
        C1709240uTH c1709240uTH = (C1709240uTH) obj;
        return this.b == c1709240uTH.b && this.c == c1709240uTH.c && Intrinsics.areEqual(this.d, c1709240uTH.d) && Intrinsics.areEqual(this.e, c1709240uTH.e);
    }

    public final int hashCode() {
        int i = (((this.b ? 1231 : 1237) * 31) + (this.c ? 1231 : 1237)) * 31;
        String str = this.d;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushBannerState(show=");
        sb.append(this.b);
        sb.append(", enableAnimate=");
        sb.append(this.c);
        sb.append(", pushText=");
        sb.append(this.d);
        sb.append(", url=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public C1709240uTH() {
        this(false, false, null, null);
    }

    public C1709240uTH(boolean z, boolean z2, String str, String str2) {
        super(z);
        this.b = z;
        this.c = z2;
        this.d = str;
        this.e = str2;
    }

    public static C1709240uTH LIZIZ(C1709240uTH c1709240uTH, boolean z, boolean z2, String str, String str2, int i) {
        if ((i & 1) != 0) {
            z = c1709240uTH.b;
        }
        if ((i & 2) != 0) {
            z2 = c1709240uTH.c;
        }
        if ((i & 4) != 0) {
            str = c1709240uTH.d;
        }
        if ((i & 8) != 0) {
            str2 = c1709240uTH.e;
        }
        c1709240uTH.getClass();
        return new C1709240uTH(z, z2, str, str2);
    }
}
