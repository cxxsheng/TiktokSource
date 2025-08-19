package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vXP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750240vXP extends C1708580uSD {
    public final boolean b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final boolean h;

    public C1750240vXP() {
        this(NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1750240vXP)) {
            return false;
        }
        C1750240vXP c1750240vXP = (C1750240vXP) obj;
        return this.b == c1750240vXP.b && Intrinsics.areEqual(this.c, c1750240vXP.c) && Intrinsics.areEqual(this.d, c1750240vXP.d) && Intrinsics.areEqual(this.e, c1750240vXP.e) && Intrinsics.areEqual(this.f, c1750240vXP.f) && Intrinsics.areEqual(this.g, c1750240vXP.g) && this.h == c1750240vXP.h;
    }

    public final int hashCode() {
        int i = (this.b ? 1231 : 1237) * 31;
        String str = this.c;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.h ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonGuideTopBarState(show=");
        sb.append(this.b);
        sb.append(", barIconDark=");
        sb.append(this.c);
        sb.append(", barIconLight=");
        sb.append(this.d);
        sb.append(", barContent=");
        sb.append(this.e);
        sb.append(", barBtnText=");
        sb.append(this.f);
        sb.append(", barBtnLink=");
        sb.append(this.g);
        sb.append(", canClose=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1750240vXP(int i) {
        boolean z;
        if ((i & 64) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(null, null, null, null, null, false, z);
    }

    public C1750240vXP(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2) {
        super(z);
        this.b = z;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = z2;
    }

    public static C1750240vXP LIZIZ(C1750240vXP c1750240vXP, boolean z, String str, String str2, String str3, String str4, String str5, boolean z2, int i) {
        boolean z3 = z2;
        String str6 = str5;
        String str7 = str4;
        String str8 = str3;
        String str9 = str2;
        String str10 = str;
        boolean z4 = z;
        if ((i & 1) != 0) {
            z4 = c1750240vXP.b;
        }
        if ((i & 2) != 0) {
            str10 = c1750240vXP.c;
        }
        if ((i & 4) != 0) {
            str9 = c1750240vXP.d;
        }
        if ((i & 8) != 0) {
            str8 = c1750240vXP.e;
        }
        if ((i & 16) != 0) {
            str7 = c1750240vXP.f;
        }
        if ((i & 32) != 0) {
            str6 = c1750240vXP.g;
        }
        if ((i & 64) != 0) {
            z3 = c1750240vXP.h;
        }
        c1750240vXP.getClass();
        return new C1750240vXP(str10, str9, str8, str7, str6, z4, z3);
    }
}
