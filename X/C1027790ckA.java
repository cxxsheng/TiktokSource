package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ckA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027790ckA {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1027790ckA)) {
            return false;
        }
        C1027790ckA c1027790ckA = (C1027790ckA) obj;
        return Intrinsics.areEqual(this.LIZ, c1027790ckA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1027790ckA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1027790ckA.LIZJ);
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
        sb.append("FeedTabGuideData(aid=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", targetTabId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1027790ckA(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
