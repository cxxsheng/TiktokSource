package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546130LNg {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C546130LNg)) {
            return false;
        }
        C546130LNg c546130LNg = (C546130LNg) obj;
        return Intrinsics.areEqual(this.LIZ, c546130LNg.LIZ) && this.LIZIZ == c546130LNg.LIZIZ && Intrinsics.areEqual(this.LIZJ, c546130LNg.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchGuideMobData(groupId=");
        sb.append(this.LIZ);
        sb.append(", rank=");
        sb.append(this.LIZIZ);
        sb.append(", searchId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C546130LNg(String str, int i, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
    }
}
