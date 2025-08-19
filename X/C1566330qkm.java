package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qkm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566330qkm {

    @SerializedName("tag")
    public String LIZ;

    @SerializedName("refer")
    public String LIZIZ;

    @SerializedName("is_from_landing_page")
    public boolean LIZJ;

    @SerializedName("ad_extra_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1566330qkm)) {
            return false;
        }
        C1566330qkm c1566330qkm = (C1566330qkm) obj;
        return Intrinsics.areEqual(this.LIZ, c1566330qkm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1566330qkm.LIZIZ) && this.LIZJ == c1566330qkm.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1566330qkm.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogData(tag=");
        sb.append(this.LIZ);
        sb.append(", refer=");
        sb.append(this.LIZIZ);
        sb.append(", isFromLandingPage=");
        sb.append(this.LIZJ);
        sb.append(", adExtraData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C1566330qkm() {
        this(null, null, false, null);
    }

    public C1566330qkm(String str, String str2, boolean z, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = str3;
    }
}
