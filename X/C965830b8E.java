package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965830b8E {

    @SerializedName("token")
    public final String LIZ;

    @SerializedName("ug_url")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZLLL;

    @SerializedName("image_url")
    public final String LJ;

    @SerializedName("mini_image_url")
    public final String LJFF;

    @SerializedName("share_extra")
    public final JsonObject LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965830b8E)) {
            return false;
        }
        C965830b8E c965830b8E = (C965830b8E) obj;
        return Intrinsics.areEqual(this.LIZ, c965830b8E.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965830b8E.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965830b8E.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c965830b8E.LIZLLL) && Intrinsics.areEqual(this.LJ, c965830b8E.LJ) && Intrinsics.areEqual(this.LJFF, c965830b8E.LJFF) && Intrinsics.areEqual(this.LJI, c965830b8E.LJI);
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
        JsonObject jsonObject = this.LJI;
        return iHashCode6 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareMessageData(token=");
        sb.append(this.LIZ);
        sb.append(", ugUrl=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", description=");
        sb.append(this.LIZLLL);
        sb.append(", imageUrl=");
        sb.append(this.LJ);
        sb.append(", miniImageUrl=");
        sb.append(this.LJFF);
        sb.append(", shareExtra=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final JsonObject LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C965830b8E() {
        this(null, null, null, null, null, null, null);
    }

    public C965830b8E(String str, String str2, String str3, String str4, String str5, String str6, JsonObject jsonObject) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = jsonObject;
    }
}
