package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430490nDg {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public List<C1566290qki> LIZLLL;

    public C1430490nDg() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1430490nDg)) {
            return false;
        }
        C1430490nDg c1430490nDg = (C1430490nDg) obj;
        return Intrinsics.areEqual(this.LIZ, c1430490nDg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1430490nDg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1430490nDg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1430490nDg.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C1566290qki> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MoreData(currentUrl=");
        sb.append(this.LIZ);
        sb.append(", moreEnterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", currentSessionId=");
        sb.append(this.LIZJ);
        sb.append(", panelButtons=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1430490nDg(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
