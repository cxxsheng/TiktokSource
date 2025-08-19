package X;

import com.bytedance.android.livesdk.link.model.bridge.IAnchorPermitDataBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16y4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20988916y4 {

    @SerializedName("response")
    public final IAnchorPermitDataBridge LIZ;

    @SerializedName("request_params")
    public final C20988016xv LIZIZ;

    @SerializedName("client_params")
    public final Map<String, String> LIZJ;

    @SerializedName("state_transition")
    public final C20989416y9 LIZLLL;

    @SerializedName("start_ts")
    public final long LJ;

    @SerializedName("error_code")
    public final long LJFF;

    @SerializedName(PushMessageHelper.ERROR_MESSAGE)
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20988916y4)) {
            return false;
        }
        C20988916y4 c20988916y4 = (C20988916y4) obj;
        return Intrinsics.areEqual(this.LIZ, c20988916y4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20988916y4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20988916y4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20988916y4.LIZLLL) && this.LJ == c20988916y4.LJ && this.LJFF == c20988916y4.LJFF && Intrinsics.areEqual(this.LJI, c20988916y4.LJI);
    }

    public final int hashCode() {
        IAnchorPermitDataBridge iAnchorPermitDataBridge = this.LIZ;
        int iHashCode = (((iAnchorPermitDataBridge == null ? 0 : iAnchorPermitDataBridge.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        C20989416y9 c20989416y9 = this.LIZLLL;
        int iHashCode3 = c20989416y9 == null ? 0 : c20989416y9.hashCode();
        long j = this.LJ;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJFF;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LJI;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermitParamsAndResultData(result=");
        sb.append(this.LIZ);
        sb.append(", serverParams=");
        sb.append(this.LIZIZ);
        sb.append(", clientParams=");
        sb.append(this.LIZJ);
        sb.append(", sideEffect=");
        sb.append(this.LIZLLL);
        sb.append(", startTs=");
        sb.append(this.LJ);
        sb.append(", code=");
        sb.append(this.LJFF);
        sb.append(", errorMessage=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20988916y4(IAnchorPermitDataBridge iAnchorPermitDataBridge, C20988016xv serverParams, Map<String, String> map, C20989416y9 c20989416y9, long j, long j2, String str) {
        Intrinsics.checkNotNullParameter(serverParams, "serverParams");
        this.LIZ = iAnchorPermitDataBridge;
        this.LIZIZ = serverParams;
        this.LIZJ = map;
        this.LIZLLL = c20989416y9;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = str;
    }
}
