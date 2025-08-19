package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DhT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350240DhT {
    public final C350410Dhk LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C350240DhT)) {
            return false;
        }
        C350240DhT c350240DhT = (C350240DhT) obj;
        return Intrinsics.areEqual(this.LIZ, c350240DhT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c350240DhT.LIZIZ) && this.LIZJ == c350240DhT.LIZJ && this.LIZLLL == c350240DhT.LIZLLL;
    }

    public final int hashCode() {
        C350410Dhk c350410Dhk = this.LIZ;
        int iHashCode = (c350410Dhk == null ? 0 : c350410Dhk.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyNowResponseWrapper(response=");
        sb.append(this.LIZ);
        sb.append(", logId=");
        sb.append(this.LIZIZ);
        sb.append(", responseSize=");
        sb.append(this.LIZJ);
        sb.append(", responseType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C350240DhT(C350410Dhk c350410Dhk, String str, int i, int i2) {
        this.LIZ = c350410Dhk;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
