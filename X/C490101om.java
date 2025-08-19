package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01om, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C490101om {

    @SerializedName("verify_mode")
    public final int LIZ;

    @SerializedName("version")
    public final String LIZIZ;

    @SerializedName("jsb_allow_list")
    public final Map<String, C01QM> LIZJ;

    @SerializedName("param_limit_setting")
    public final Map<String, C491201ox> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C490101om)) {
            return false;
        }
        C490101om c490101om = (C490101om) obj;
        return this.LIZ == c490101om.LIZ && Intrinsics.areEqual(this.LIZIZ, c490101om.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c490101om.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c490101om.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, C01QM> map = this.LIZJ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, C491201ox> map2 = this.LIZLLL;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECStoreJsbPolicy(verifyMode=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(", jsbAllowList=");
        sb.append(this.LIZJ);
        sb.append(", paramLimitSetting=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C01QM> LIZ() {
        return this.LIZJ;
    }

    public final Map<String, C491201ox> LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C490101om() {
        this(0, null, null, null);
    }

    public C490101om(int i, String str, Map<String, C01QM> map, Map<String, C491201ox> map2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = map;
        this.LIZLLL = map2;
    }
}
