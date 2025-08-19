package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1575210qz6 {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final byte[] LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1575210qz6)) {
            return false;
        }
        C1575210qz6 c1575210qz6 = (C1575210qz6) obj;
        return Intrinsics.areEqual(this.LIZ, c1575210qz6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1575210qz6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1575210qz6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1575210qz6.LIZLLL) && Intrinsics.areEqual(this.LJ, c1575210qz6.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        byte[] bArr = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadDataItem(url=");
        sb.append(this.LIZ);
        sb.append(", lynxTemplateByte=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", baseResourceUrl=");
        sb.append(this.LIZJ);
        sb.append(", nativeDslTemplate=");
        sb.append(this.LIZLLL);
        sb.append(", nativeDslData=");
        sb.append(this.LJ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public C1575210qz6(String url, byte[] bArr, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = bArr;
        this.LIZJ = str;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
