package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968340bCH {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZ;

    @SerializedName("head")
    public final String LIZIZ;

    @SerializedName("expires")
    public final Number LIZJ;

    @SerializedName("query")
    public final JsonObject LIZLLL;

    @SerializedName("sdk")
    public final Integer LJ;

    @SerializedName("version")
    public final Number LJFF;

    @SerializedName("url")
    public final String LJI;

    @SerializedName("enforce")
    public final Boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968340bCH)) {
            return false;
        }
        C968340bCH c968340bCH = (C968340bCH) obj;
        return Intrinsics.areEqual(this.LIZ, c968340bCH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968340bCH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968340bCH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968340bCH.LIZLLL) && Intrinsics.areEqual(this.LJ, c968340bCH.LJ) && Intrinsics.areEqual(this.LJFF, c968340bCH.LJFF) && Intrinsics.areEqual(this.LJI, c968340bCH.LJI) && Intrinsics.areEqual(this.LJII, c968340bCH.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Number number = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (number == null ? 0 : number.hashCode())) * 31;
        JsonObject jsonObject = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Number number2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (number2 == null ? 0 : number2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJII;
        return iHashCode7 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(content=");
        sb.append(this.LIZ);
        sb.append(", head=");
        sb.append(this.LIZIZ);
        sb.append(", expires=");
        sb.append(this.LIZJ);
        sb.append(", query=");
        sb.append(this.LIZLLL);
        sb.append(", sdk=");
        sb.append(this.LJ);
        sb.append(", version=");
        sb.append(this.LJFF);
        sb.append(", url=");
        sb.append(this.LJI);
        sb.append(", enforce=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LJII;
    }

    public final Number LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final JsonObject LJ() {
        return this.LIZLLL;
    }

    public final Integer LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LJI;
    }

    public final Number LJII() {
        return this.LJFF;
    }

    public C968340bCH(String str, String str2, Number number, JsonObject jsonObject, Integer num, Number number2, String str3, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = number;
        this.LIZLLL = jsonObject;
        this.LJ = num;
        this.LJFF = number2;
        this.LJI = str3;
        this.LJII = bool;
    }
}
