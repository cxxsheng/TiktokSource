package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bC2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968190bC2 {

    @SerializedName(Constants.APP_ID)
    public final String LIZ;

    @SerializedName("host_id")
    public final int LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZLLL;

    @SerializedName("query")
    public final String LJ;

    @SerializedName("channel")
    public final String LJFF;

    @SerializedName("share_extra")
    public final JsonObject LJI;

    @SerializedName("uid")
    public final String LJII;

    @SerializedName("sec_uid")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968190bC2)) {
            return false;
        }
        C968190bC2 c968190bC2 = (C968190bC2) obj;
        return Intrinsics.areEqual(this.LIZ, c968190bC2.LIZ) && this.LIZIZ == c968190bC2.LIZIZ && Intrinsics.areEqual(this.LIZJ, c968190bC2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968190bC2.LIZLLL) && Intrinsics.areEqual(this.LJ, c968190bC2.LJ) && Intrinsics.areEqual(this.LJFF, c968190bC2.LJFF) && Intrinsics.areEqual(this.LJI, c968190bC2.LJI) && Intrinsics.areEqual(this.LJII, c968190bC2.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c968190bC2.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        JsonObject jsonObject = this.LJI;
        int iHashCode6 = (iHashCode5 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareMessageRequest(appId=");
        sb.append(this.LIZ);
        sb.append(", hostId=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", description=");
        sb.append(this.LIZLLL);
        sb.append(", startPage=");
        sb.append(this.LJ);
        sb.append(", channel=");
        sb.append(this.LJFF);
        sb.append(", shareExtra=");
        sb.append(this.LJI);
        sb.append(", uid=");
        sb.append(this.LJII);
        sb.append(", secUid=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968190bC2() {
        this(null, 0, null, null, null, null, null, null, null);
    }

    public C968190bC2(String str, int i, String str2, String str3, String str4, String str5, JsonObject jsonObject, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = jsonObject;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
    }
}
