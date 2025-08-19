package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747990TFq {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C747990TFq)) {
            return false;
        }
        C747990TFq c747990TFq = (C747990TFq) obj;
        return Intrinsics.areEqual(this.LIZ, c747990TFq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c747990TFq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c747990TFq.LIZJ);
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
        sb.append("BTMInfo(btm=");
        sb.append(this.LIZ);
        sb.append(", preBtm=");
        sb.append(this.LIZIZ);
        sb.append(", ppreBtm=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C747990TFq() {
        this(null, null, null);
    }

    public C747990TFq(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
