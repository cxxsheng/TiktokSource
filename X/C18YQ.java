package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18YQ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18YQ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18YQ)) {
            return false;
        }
        C18YQ c18yq = (C18YQ) obj;
        return Intrinsics.areEqual(this.LIZ, c18yq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18yq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18yq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c18yq.LIZLLL) && Intrinsics.areEqual(this.LJ, c18yq.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplashAdJumpUrlInfo(openUrl=");
        sb.append(this.LIZ);
        sb.append(", mpUrl=");
        sb.append(this.LIZIZ);
        sb.append(", webUrl=");
        sb.append(this.LIZJ);
        sb.append(", weChatMpUrl=");
        sb.append(this.LIZLLL);
        sb.append(", webTitle=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18YQ(String str, String str2, String str3, String str4, String webTitle) {
        Intrinsics.checkNotNullParameter(webTitle, "webTitle");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = webTitle;
    }
}
