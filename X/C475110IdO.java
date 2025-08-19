package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IdO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475110IdO {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final List<String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C475110IdO)) {
            return false;
        }
        C475110IdO c475110IdO = (C475110IdO) obj;
        return Intrinsics.areEqual(this.LIZ, c475110IdO.LIZ) && this.LIZIZ == c475110IdO.LIZIZ && this.LIZJ == c475110IdO.LIZJ && Intrinsics.areEqual(this.LIZLLL, c475110IdO.LIZLLL) && Intrinsics.areEqual(this.LJ, c475110IdO.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaErrorProxy(domain=");
        sb.append(this.LIZ);
        sb.append(", code=");
        sb.append(this.LIZIZ);
        sb.append(", subCode=");
        sb.append(this.LIZJ);
        sb.append(", summary=");
        sb.append(this.LIZLLL);
        sb.append(", stacks=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C475110IdO(String str, int i, int i2, String str2, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str2;
        this.LJ = list;
    }
}
