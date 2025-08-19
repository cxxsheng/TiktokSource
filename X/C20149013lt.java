package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20149013lt {

    @SerializedName("isp")
    public final int LIZ;

    @SerializedName("domain")
    public final String LIZIZ;

    @SerializedName("cname")
    public final String LIZJ;
    public Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20149013lt)) {
            return false;
        }
        C20149013lt c20149013lt = (C20149013lt) obj;
        return this.LIZ == c20149013lt.LIZ && Intrinsics.areEqual(this.LIZIZ, c20149013lt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20149013lt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20149013lt.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EUPFConnectInfo(isp=");
        sb.append(this.LIZ);
        sb.append(", domain=");
        sb.append(this.LIZIZ);
        sb.append(", cname=");
        sb.append(this.LIZJ);
        sb.append(", verifyStatus=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C20149013lt() {
        this(0, "", "", null);
    }

    public final boolean LIZLLL() {
        if (!TextUtils.isEmpty(this.LIZIZ) && !TextUtils.isEmpty(this.LIZJ)) {
            return true;
        }
        return false;
    }

    public C20149013lt(int i, String str, String str2, Boolean bool) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = bool;
    }
}
