package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21416118km {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21416118km)) {
            return false;
        }
        C21416118km c21416118km = (C21416118km) obj;
        return Intrinsics.areEqual(this.LIZ, c21416118km.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21416118km.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21416118km.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21416118km.LIZLLL) && Intrinsics.areEqual(this.LJ, c21416118km.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceEggLogParam(eggType=");
        sb.append(this.LIZ);
        sb.append(", creativeId=");
        sb.append(this.LIZIZ);
        sb.append(", logExtra=");
        sb.append(this.LIZJ);
        sb.append(", groupId=");
        sb.append(this.LIZLLL);
        sb.append(", eggId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C21416118km(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, null);
    }

    public C21416118km(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
