package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Odl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628220Odl {

    @SerializedName("adm_server_cfg")
    public final JsonObject LIZ;

    @SerializedName("adm_type")
    public final Integer LIZIZ;

    @SerializedName("qId")
    public final String LIZJ;

    @SerializedName("adm_support_hardware_ear_monitor")
    public final Integer LIZLLL;

    @SerializedName("adm_hardware_audio_effect_table")
    public final Map<String, C628240Odn> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C628220Odl)) {
            return false;
        }
        C628220Odl c628220Odl = (C628220Odl) obj;
        return Intrinsics.areEqual(this.LIZ, c628220Odl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c628220Odl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c628220Odl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c628220Odl.LIZLLL) && Intrinsics.areEqual(this.LJ, c628220Odl.LJ);
    }

    public final int hashCode() {
        JsonObject jsonObject = this.LIZ;
        int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Map<String, C628240Odn> map = this.LJ;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushBase(admServerCfg=");
        sb.append(this.LIZ);
        sb.append(", admType=");
        sb.append(this.LIZIZ);
        sb.append(", qId=");
        sb.append(this.LIZJ);
        sb.append(", supportHardwareEarMonitor=");
        sb.append(this.LIZLLL);
        sb.append(", hardwareAudioEffectTable=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LIZ;
    }

    public final Map<String, C628240Odn> LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public C628220Odl(JsonObject jsonObject, Integer num, String str, Integer num2, Map<String, C628240Odn> map) {
        this.LIZ = jsonObject;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = num2;
        this.LJ = map;
    }
}
