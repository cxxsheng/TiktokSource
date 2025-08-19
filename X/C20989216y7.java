package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16y7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20989216y7 {

    @SerializedName("request_params")
    public final C20962116tk LIZ;

    @SerializedName("client_params")
    public final Map<String, String> LIZIZ;

    @SerializedName("state_transition")
    public final C20989416y9 LIZJ;

    @SerializedName("start_ts")
    public final long LIZLLL;

    @SerializedName("error_code")
    public final long LJ;

    @SerializedName(PushMessageHelper.ERROR_MESSAGE)
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20989216y7)) {
            return false;
        }
        C20989216y7 c20989216y7 = (C20989216y7) obj;
        return Intrinsics.areEqual(this.LIZ, c20989216y7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20989216y7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20989216y7.LIZJ) && this.LIZLLL == c20989216y7.LIZLLL && this.LJ == c20989216y7.LJ && Intrinsics.areEqual(this.LJFF, c20989216y7.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        C20989416y9 c20989416y9 = this.LIZJ;
        int iHashCode3 = c20989416y9 == null ? 0 : c20989416y9.hashCode();
        long j = this.LIZLLL;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LJFF;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CancelParamsAndResultData(serverParams=");
        sb.append(this.LIZ);
        sb.append(", clientParams=");
        sb.append(this.LIZIZ);
        sb.append(", sideEffect=");
        sb.append(this.LIZJ);
        sb.append(", startTs=");
        sb.append(this.LIZLLL);
        sb.append(", code=");
        sb.append(this.LJ);
        sb.append(", errorMessage=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20989216y7(C20962116tk serverParams, Map<String, String> map, C20989416y9 c20989416y9, long j, long j2, String str) {
        Intrinsics.checkNotNullParameter(serverParams, "serverParams");
        this.LIZ = serverParams;
        this.LIZIZ = map;
        this.LIZJ = c20989416y9;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = str;
    }
}
