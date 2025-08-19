package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0r4G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578410r4G {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZIZ;

    @SerializedName("request_source")
    public final String LIZJ;

    @SerializedName("version")
    public final String LIZLLL;

    @SerializedName("room_id")
    public final String LJ;

    @SerializedName("sender")
    public final String LJFF;

    @SerializedName("args")
    public final JSONObject LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1578410r4G)) {
            return false;
        }
        C1578410r4G c1578410r4G = (C1578410r4G) obj;
        return Intrinsics.areEqual(this.LIZ, c1578410r4G.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1578410r4G.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1578410r4G.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1578410r4G.LIZLLL) && Intrinsics.areEqual(this.LJ, c1578410r4G.LJ) && Intrinsics.areEqual(this.LJFF, c1578410r4G.LJFF) && Intrinsics.areEqual(this.LJI, c1578410r4G.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        JSONObject jSONObject = this.LJI;
        return iHashCode5 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(type=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", requestSource=");
        sb.append(this.LIZJ);
        sb.append(", version=");
        sb.append(this.LIZLLL);
        sb.append(", roomId=");
        sb.append(this.LJ);
        sb.append(", sender=");
        sb.append(this.LJFF);
        sb.append(", args=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JSONObject LIZ() {
        return this.LJI;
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
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public C1578410r4G(String type, String content, String str, String str2, String str3, String str4, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = type;
        this.LIZIZ = content;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = jSONObject;
    }
}
