package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832700xgP {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("link_text")
    public final String LIZIZ;

    @SerializedName("link")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1832700xgP)) {
            return false;
        }
        C1832700xgP c1832700xgP = (C1832700xgP) obj;
        return Intrinsics.areEqual(this.LIZ, c1832700xgP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1832700xgP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1832700xgP.LIZJ);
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
        sb.append("AgreementInfo(text=");
        sb.append(this.LIZ);
        sb.append(", linkText=");
        sb.append(this.LIZIZ);
        sb.append(", link=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1832700xgP() {
        this(null, null, "aweme://webview?url=https%3A%2F%2Ffe.amemv.com%2Fsocial%2Fpage%2Fsocial_stable%2Fpages%2Fim%2Findex.html");
    }

    public C1832700xgP(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
