package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271350AdW {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C271350AdW() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C271350AdW)) {
            return false;
        }
        C271350AdW c271350AdW = (C271350AdW) obj;
        return Intrinsics.areEqual(this.LIZ, c271350AdW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c271350AdW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c271350AdW.LIZJ);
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
        sb.append("ExtraRequestData(requestFromPage=");
        sb.append(this.LIZ);
        sb.append(", subTab=");
        sb.append(this.LIZIZ);
        sb.append(", searchSource=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C271350AdW(String str, int i) {
        str = (i & 4) != 0 ? null : str;
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = str;
    }
}
