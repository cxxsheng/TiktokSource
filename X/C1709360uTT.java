package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uTT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709360uTT extends C1708580uSD {
    public final boolean b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;

    public C1709360uTT() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1709360uTT)) {
            return false;
        }
        C1709360uTT c1709360uTT = (C1709360uTT) obj;
        return this.b == c1709360uTT.b && Intrinsics.areEqual(this.c, c1709360uTT.c) && Intrinsics.areEqual(this.d, c1709360uTT.d) && Intrinsics.areEqual(this.e, c1709360uTT.e) && Intrinsics.areEqual(this.f, c1709360uTT.f);
    }

    public final int hashCode() {
        int i = (this.b ? 1231 : 1237) * 31;
        String str = this.c;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MoveMessageTopBarState(show=");
        sb.append(this.b);
        sb.append(", barText=");
        sb.append(this.c);
        sb.append(", btnText=");
        sb.append(this.d);
        sb.append(", btnAction=");
        sb.append(this.e);
        sb.append(", type=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public /* synthetic */ C1709360uTT(int i) {
        this(null, null, false, null, null);
    }

    public C1709360uTT(String str, String str2, boolean z, Integer num, String str3) {
        super(z);
        this.b = z;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = num;
    }

    public static C1709360uTT LIZIZ(C1709360uTT c1709360uTT, boolean z, String str, String str2, String str3, Integer num, int i) {
        Integer num2 = num;
        String str4 = str3;
        String str5 = str2;
        String str6 = str;
        boolean z2 = z;
        if ((i & 1) != 0) {
            z2 = c1709360uTT.b;
        }
        if ((i & 2) != 0) {
            str6 = c1709360uTT.c;
        }
        if ((i & 4) != 0) {
            str5 = c1709360uTT.d;
        }
        if ((i & 8) != 0) {
            str4 = c1709360uTT.e;
        }
        if ((i & 16) != 0) {
            num2 = c1709360uTT.f;
        }
        c1709360uTT.getClass();
        return new C1709360uTT(str6, str5, z2, num2, str4);
    }
}
