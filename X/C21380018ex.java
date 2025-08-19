package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21380018ex {

    @SerializedName("popup_key")
    public final String LIZ;

    @SerializedName("priority")
    public final Integer LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("second_title")
    public final String LIZLLL;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LJ;

    @SerializedName("action_name")
    public final String LJFF;

    @SerializedName("action_url")
    public final String LJI;

    @SerializedName("ctime")
    public final Integer LJII;

    @SerializedName("reward")
    public final C1118040f5j LJIIIIZZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21380018ex)) {
            return false;
        }
        C21380018ex c21380018ex = (C21380018ex) obj;
        return Intrinsics.areEqual(this.LIZ, c21380018ex.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21380018ex.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21380018ex.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21380018ex.LIZLLL) && Intrinsics.areEqual(this.LJ, c21380018ex.LJ) && Intrinsics.areEqual(this.LJFF, c21380018ex.LJFF) && Intrinsics.areEqual(this.LJI, c21380018ex.LJI) && Intrinsics.areEqual(this.LJII, c21380018ex.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c21380018ex.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c21380018ex.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        C1118040f5j c1118040f5j = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c1118040f5j == null ? 0 : c1118040f5j.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Popup(popupKey=");
        sb.append(this.LIZ);
        sb.append(", priority=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", secondTitle=");
        sb.append(this.LIZLLL);
        sb.append(", content=");
        sb.append(this.LJ);
        sb.append(", actionName=");
        sb.append(this.LJFF);
        sb.append(", actionUrl=");
        sb.append(this.LJI);
        sb.append(", ctime=");
        sb.append(this.LJII);
        sb.append(", reward=");
        sb.append(this.LJIIIIZZ);
        sb.append(", extra=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C21380018ex() {
        this(null, -1, null, null, null, null, null, -1, null, null);
    }

    public C21380018ex(String str, Integer num, String str2, String str3, String str4, String str5, String str6, Integer num2, C1118040f5j c1118040f5j, String str7) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = num2;
        this.LJIIIIZZ = c1118040f5j;
        this.LJIIIZ = str7;
    }
}
