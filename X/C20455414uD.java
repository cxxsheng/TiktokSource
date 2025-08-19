package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14uD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20455414uD {
    public String LIZ;
    public final Set<String> LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public C20455414uD() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20455414uD)) {
            return false;
        }
        C20455414uD c20455414uD = (C20455414uD) obj;
        return Intrinsics.areEqual(this.LIZ, c20455414uD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20455414uD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20455414uD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20455414uD.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CertificateRecord(firstGroup=");
        sb.append(this.LIZ);
        sb.append(", visibleGroupIdSet=");
        sb.append(this.LIZIZ);
        sb.append(", firstChat=");
        sb.append(this.LIZJ);
        sb.append(", firstCertificate=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20455414uD(int i) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.LIZ = null;
        this.LIZIZ = linkedHashSet;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
