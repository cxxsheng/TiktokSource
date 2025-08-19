package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xnc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837170xnc {
    public String LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public C1837170xnc() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1837170xnc)) {
            return false;
        }
        C1837170xnc c1837170xnc = (C1837170xnc) obj;
        return Intrinsics.areEqual(this.LIZ, c1837170xnc.LIZ) && this.LIZIZ == c1837170xnc.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1837170xnc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1837170xnc.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JoinGroupProcessData(domain=");
        sb.append(this.LIZ);
        sb.append(", clickEnterGroup=");
        sb.append(this.LIZIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZJ);
        sb.append(", statusMsg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1837170xnc(int i) {
        this.LIZ = null;
        this.LIZIZ = false;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
