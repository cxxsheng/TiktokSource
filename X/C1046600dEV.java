package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046600dEV {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1046600dEV)) {
            return false;
        }
        C1046600dEV c1046600dEV = (C1046600dEV) obj;
        return Intrinsics.areEqual(this.LIZ, c1046600dEV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1046600dEV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1046600dEV.LIZJ);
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
        sb.append("CommentServerData(awemeData=");
        sb.append(this.LIZ);
        sb.append(", userData=");
        sb.append(this.LIZIZ);
        sb.append(", commentData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1046600dEV() {
        this(null, null, null);
    }

    public C1046600dEV(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
