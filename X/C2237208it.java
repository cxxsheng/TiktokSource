package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08it, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2237208it {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2237208it)) {
            return false;
        }
        C2237208it c2237208it = (C2237208it) obj;
        return Intrinsics.areEqual(this.LIZ, c2237208it.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2237208it.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2237208it.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubTitle(serviceLabel1=");
        sb.append(this.LIZ);
        sb.append(", serviceLabel2=");
        sb.append(this.LIZIZ);
        sb.append(", reason=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2237208it(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
