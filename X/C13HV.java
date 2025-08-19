package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13HV, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13HV {

    @SerializedName("pitaya_trace_id")
    public final String LIZ;

    @SerializedName("pitaya_common_params")
    public final C13HW LIZIZ;

    @SerializedName("life_business_params")
    public final Map<String, ?> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13HV)) {
            return false;
        }
        C13HV c13hv = (C13HV) obj;
        return Intrinsics.areEqual(this.LIZ, c13hv.LIZ) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LIZJ, c13hv.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31 * 31;
        Map<String, ?> map = this.LIZJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyClientAiResponse(pitayaTraceId=");
        sb.append(this.LIZ);
        sb.append(", pitayaCommonParam=");
        sb.append((Object) null);
        sb.append(", lifeBusinessParam=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, ?> LIZJ() {
        return this.LIZJ;
    }

    public C13HV() {
        this(null, null, null);
    }

    public final String LIZ() {
        Object obj;
        Map<String, ?> map = this.LIZJ;
        if (map != null && (obj = map.get("aweme_id")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String LIZIZ() {
        Object obj;
        Map<String, ?> map = this.LIZJ;
        if (map != null && (obj = map.get("client_ai_param")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String LIZLLL() {
        Object obj;
        Map<String, ?> map = this.LIZJ;
        if (map != null && (obj = map.get("trigger_source")) != null) {
            return obj.toString();
        }
        return null;
    }

    public C13HV(String str, C13HW c13hw, Map<String, ?> map) {
        this.LIZ = str;
        this.LIZJ = map;
    }
}
