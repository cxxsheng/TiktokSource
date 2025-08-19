package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0esZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109880esZ {

    @SerializedName("is_show")
    public final String LIZ;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final String LIZIZ;

    @SerializedName("guide_style_type")
    public final String LIZJ;

    @SerializedName("scene_name")
    public final String LIZLLL;

    @SerializedName("enter_from")
    public final String LJ;

    @SerializedName("pitaya_trace_id")
    public final String LJFF;

    @SerializedName("action_name")
    public final String LJI;

    @SerializedName("origin_event_params")
    public JSONObject LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1109880esZ)) {
            return false;
        }
        C1109880esZ c1109880esZ = (C1109880esZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1109880esZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1109880esZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1109880esZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1109880esZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1109880esZ.LJ) && Intrinsics.areEqual(this.LJFF, c1109880esZ.LJFF) && Intrinsics.areEqual(this.LJI, c1109880esZ.LJI) && Intrinsics.areEqual(this.LJII, c1109880esZ.LJII);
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
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        JSONObject jSONObject = this.LJII;
        return iHashCode7 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopGuidePitayaData(isShow=");
        sb.append(this.LIZ);
        sb.append(", reason=");
        sb.append(this.LIZIZ);
        sb.append(", guideStyleType=");
        sb.append(this.LIZJ);
        sb.append(", sceneName=");
        sb.append(this.LIZLLL);
        sb.append(", enterFrom=");
        sb.append(this.LJ);
        sb.append(", pitayaTraceId=");
        sb.append(this.LJFF);
        sb.append(", actionName=");
        sb.append(this.LJI);
        sb.append(", originEvent=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public C1109880esZ() {
        this("", "", "", "", "", "", "", new JSONObject());
    }

    public C1109880esZ(String str, String str2, String str3, String str4, String str5, String str6, String str7, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = jSONObject;
    }
}
