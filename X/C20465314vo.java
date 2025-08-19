package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20465314vo {

    @SerializedName("tips")
    public final String LIZ;

    @SerializedName("highlight")
    public final String LIZIZ;

    @SerializedName("toast")
    public final String LIZJ;

    @SerializedName("force_show")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20465314vo)) {
            return false;
        }
        C20465314vo c20465314vo = (C20465314vo) obj;
        return Intrinsics.areEqual(this.LIZ, c20465314vo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20465314vo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20465314vo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20465314vo.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(tips=");
        sb.append(this.LIZ);
        sb.append(", highlight=");
        sb.append(this.LIZIZ);
        sb.append(", toast=");
        sb.append(this.LIZJ);
        sb.append(", forceShow=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C20465314vo() {
        this(null, null, null, Boolean.FALSE);
    }

    public C20465314vo(String str, String str2, String str3, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = bool;
    }
}
