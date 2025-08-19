package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2060907vY {

    @SerializedName("ac_smart_phone_key")
    public final String LIZ;

    @SerializedName("se_smart_phone_key")
    public final String LIZIZ;

    @SerializedName("smart_phone_new_depend_impl")
    public final Boolean LIZJ;

    @SerializedName("smart_phone_rewrite_auth")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2060907vY)) {
            return false;
        }
        C2060907vY c2060907vY = (C2060907vY) obj;
        return Intrinsics.areEqual(this.LIZ, c2060907vY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2060907vY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2060907vY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2060907vY.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartPhoneConfig(acSmartPhoneKey=");
        sb.append((Object) this.LIZ);
        sb.append(", seSmartPhoneKey=");
        sb.append((Object) this.LIZIZ);
        sb.append(", useSmartPhoneRunTime=");
        sb.append(this.LIZJ);
        sb.append(", enableRewriteAuth=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2060907vY() {
        this(null, null, Boolean.TRUE, Boolean.TRUE);
    }

    public C2060907vY(String str, String str2, Boolean bool, Boolean bool2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
        this.LIZLLL = bool2;
    }
}
