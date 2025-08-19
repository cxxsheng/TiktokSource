package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VE0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VE0 {

    @SerializedName("sec_user_id")
    public final String LIZ;

    @SerializedName("last_login_time")
    public Long LIZIZ;

    @SerializedName("screen_name")
    public final String LIZJ;

    @SerializedName("avatar_url")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VE0)) {
            return false;
        }
        C0VE0 c0ve0 = (C0VE0) obj;
        return Intrinsics.areEqual(this.LIZ, c0ve0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ve0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ve0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ve0.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrustUserResponseModel(secUid=");
        sb.append(this.LIZ);
        sb.append(", lastLoginTimeInSeconds=");
        sb.append(this.LIZIZ);
        sb.append(", username=");
        sb.append(this.LIZJ);
        sb.append(", avatarUrl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C0VE0() {
        this(null, null, null, null);
    }

    public C0VE0(String str, Long l, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
