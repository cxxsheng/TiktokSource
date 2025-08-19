package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lw5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563140Lw5 {
    public int LIZ;
    public int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C563140Lw5)) {
            return false;
        }
        C563140Lw5 c563140Lw5 = (C563140Lw5) obj;
        return this.LIZ == c563140Lw5.LIZ && this.LIZIZ == c563140Lw5.LIZIZ && Intrinsics.areEqual(this.LIZJ, c563140Lw5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c563140Lw5.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewIdentifyDsl(layoutId=");
        sb.append(this.LIZ);
        sb.append(", viewId=");
        sb.append(this.LIZIZ);
        sb.append(", layoutIdName=");
        sb.append(this.LIZJ);
        sb.append(", viewIdName=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C563140Lw5(int i, int i2, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
