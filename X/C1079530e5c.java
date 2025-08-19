package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079530e5c {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1079530e5c)) {
            return false;
        }
        C1079530e5c c1079530e5c = (C1079530e5c) obj;
        return Intrinsics.areEqual(this.LIZ, c1079530e5c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1079530e5c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1079530e5c.LIZJ);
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
        sb.append("FastChatHalfRepliedEvent(cid=");
        sb.append(this.LIZ);
        sb.append(", receiverUid=");
        sb.append(this.LIZIZ);
        sb.append(", selfUid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1079530e5c(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
