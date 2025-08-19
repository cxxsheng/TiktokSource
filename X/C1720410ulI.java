package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ulI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720410ulI extends C1709290uTM {
    public final boolean a;
    public final int b;
    public final C1720420ulJ c;
    public final String d;
    public final boolean e;
    public final boolean f;

    public C1720410ulI() {
        this(63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1720410ulI)) {
            return false;
        }
        C1720410ulI c1720410ulI = (C1720410ulI) obj;
        return this.a == c1720410ulI.a && this.b == c1720410ulI.b && Intrinsics.areEqual(this.c, c1720410ulI.c) && Intrinsics.areEqual(this.d, c1720410ulI.d) && this.e == c1720410ulI.e && this.f == c1720410ulI.f;
    }

    public final int hashCode() {
        int i = (((this.a ? 1231 : 1237) * 31) + this.b) * 31;
        C1720420ulJ c1720420ulJ = this.c;
        return ((((((i + (c1720420ulJ == null ? 0 : c1720420ulJ.hashCode())) * 31) + this.d.hashCode()) * 31) + (this.e ? 1231 : 1237)) * 31) + (this.f ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImportantMsgTipsStateNew(show=");
        sb.append(this.a);
        sb.append(", arrowDrawableRes=");
        sb.append(this.b);
        sb.append(", avatar=");
        sb.append(this.c);
        sb.append(", title=");
        sb.append(this.d);
        sb.append(", elevatorToUp=");
        sb.append(this.e);
        sb.append(", isLoading=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1720410ulI(int i) {
        int i2;
        String str;
        if ((i & 2) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        if ((i & 8) != 0) {
            str = "";
        } else {
            str = null;
        }
        this(false, i2, null, str, false, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1720410ulI(boolean z, int i, C1720420ulJ c1720420ulJ, String title, boolean z2, boolean z3) {
        super(0);
        Intrinsics.checkNotNullParameter(title, "title");
        this.a = z;
        this.b = i;
        this.c = c1720420ulJ;
        this.d = title;
        this.e = z2;
        this.f = z3;
    }

    public static C1720410ulI LIZ(C1720410ulI c1720410ulI, boolean z, int i, C1720420ulJ c1720420ulJ, String str, boolean z2, boolean z3, int i2) {
        boolean z4 = z3;
        boolean z5 = z2;
        String title = str;
        C1720420ulJ c1720420ulJ2 = c1720420ulJ;
        int i3 = i;
        boolean z6 = z;
        if ((i2 & 1) != 0) {
            z6 = c1720410ulI.a;
        }
        if ((i2 & 2) != 0) {
            i3 = c1720410ulI.b;
        }
        if ((i2 & 4) != 0) {
            c1720420ulJ2 = c1720410ulI.c;
        }
        if ((i2 & 8) != 0) {
            title = c1720410ulI.d;
        }
        if ((i2 & 16) != 0) {
            z5 = c1720410ulI.e;
        }
        if ((i2 & 32) != 0) {
            z4 = c1720410ulI.f;
        }
        c1720410ulI.getClass();
        Intrinsics.checkNotNullParameter(title, "title");
        return new C1720410ulI(z6, i3, c1720420ulJ2, title, z5, z4);
    }
}
