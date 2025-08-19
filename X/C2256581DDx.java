package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256581DDx {

    @SerializedName("action")
    public final String LIZ;

    @SerializedName("category")
    public final String LIZIZ;

    @SerializedName(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME)
    public final String LIZJ;

    @SerializedName(Constants.PACKAGE_NAME)
    public final String LIZLLL;

    @SerializedName("data_string")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2256581DDx)) {
            return false;
        }
        C2256581DDx c2256581DDx = (C2256581DDx) obj;
        return Intrinsics.areEqual(this.LIZ, c2256581DDx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2256581DDx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2256581DDx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2256581DDx.LIZLLL) && Intrinsics.areEqual(this.LJ, c2256581DDx.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadIconModifyIntentFilter(action=");
        sb.append(this.LIZ);
        sb.append(", category=");
        sb.append(this.LIZIZ);
        sb.append(", className=");
        sb.append(this.LIZJ);
        sb.append(", packageName=");
        sb.append(this.LIZLLL);
        sb.append(", dataString=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public C2256581DDx() {
        this(null, null, null, null, null);
    }

    public C2256581DDx(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
