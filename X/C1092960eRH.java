package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092960eRH {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1092960eRH)) {
            return false;
        }
        C1092960eRH c1092960eRH = (C1092960eRH) obj;
        return Intrinsics.areEqual(this.LIZ, c1092960eRH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1092960eRH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1092960eRH.LIZJ);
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
        sb.append("ShareCopyLinkInfo(shareShortUrl=");
        sb.append(this.LIZ);
        sb.append(", shareLongUrl=");
        sb.append(this.LIZIZ);
        sb.append(", shareDesc=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1092960eRH(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
