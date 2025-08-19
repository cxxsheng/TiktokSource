package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PDI, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDI {

    @SerializedName("token")
    public final String LIZ;

    @SerializedName("rtc_info")
    public final C0PAZ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PDI)) {
            return false;
        }
        C0PDI c0pdi = (C0PDI) obj;
        return Intrinsics.areEqual(this.LIZ, c0pdi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0pdi.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C0PAZ c0paz = this.LIZIZ;
        return iHashCode + (c0paz == null ? 0 : c0paz.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetTokenResponseData(token=");
        sb.append(this.LIZ);
        sb.append(", rtcInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0PAZ LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0PDI(String token, C0PAZ c0paz) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.LIZ = token;
        this.LIZIZ = c0paz;
    }
}
