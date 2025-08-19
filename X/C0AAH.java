package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AAH {

    @SerializedName("user_config")
    public final Map<String, JsonObject> LIZ;

    @SerializedName("device_config")
    public final Map<String, JsonObject> LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C0AAI LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AAH)) {
            return false;
        }
        C0AAH c0aah = (C0AAH) obj;
        return Intrinsics.areEqual(this.LIZ, c0aah.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aah.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0aah.LIZJ);
    }

    public final int hashCode() {
        Map<String, JsonObject> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, JsonObject> map2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        C0AAI c0aai = this.LIZJ;
        return iHashCode2 + (c0aai != null ? c0aai.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeOperationConfigData(userConfig=");
        sb.append(this.LIZ);
        sb.append(", deviceConfig=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, JsonObject> LIZ() {
        return this.LIZIZ;
    }

    public final C0AAI LIZIZ() {
        return this.LIZJ;
    }

    public final Map<String, JsonObject> LIZJ() {
        return this.LIZ;
    }

    public C0AAH() {
        this(null, null, null);
    }

    public C0AAH(Map<String, JsonObject> map, Map<String, JsonObject> map2, C0AAI c0aai) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = c0aai;
    }
}
