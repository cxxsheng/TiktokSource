package X;

import com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16y3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20988816y3 {

    @SerializedName("response")
    public final ILinkInviteResultBridge LIZ;

    @SerializedName("request_params")
    public final C20987016xl LIZIZ;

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
        if (!(obj instanceof C20988816y3)) {
            return false;
        }
        C20988816y3 c20988816y3 = (C20988816y3) obj;
        return Intrinsics.areEqual(this.LIZ, c20988816y3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20988816y3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20988816y3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20988816y3.LIZLLL) && this.LJ == c20988816y3.LJ && this.LJFF == c20988816y3.LJFF && Intrinsics.areEqual(this.LJI, c20988816y3.LJI);
    }

    public final int hashCode() {
        ILinkInviteResultBridge iLinkInviteResultBridge = this.LIZ;
        int iHashCode = (((iLinkInviteResultBridge == null ? 0 : iLinkInviteResultBridge.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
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
        sb.append("InviteParamsAndResultData(result=");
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

    public C20988816y3(ILinkInviteResultBridge iLinkInviteResultBridge, C20987016xl serverParams, Map<String, String> map, C20989416y9 c20989416y9, long j, long j2, String str) {
        Intrinsics.checkNotNullParameter(serverParams, "serverParams");
        this.LIZ = iLinkInviteResultBridge;
        this.LIZIZ = serverParams;
        this.LIZJ = map;
        this.LIZLLL = c20989416y9;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = str;
    }
}
