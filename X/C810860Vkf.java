package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810860Vkf {

    @SerializedName("popup_cover")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZJ;

    @SerializedName("confirm_button_text")
    public final String LIZLLL;

    @SerializedName("schema")
    public final String LJ;

    @SerializedName("popup_type")
    public final String LJFF;

    @SerializedName("popup_ability")
    public final Map<String, Integer> LJI;

    @SerializedName("log_extra")
    public final Map<String, String> LJII;

    @SerializedName("popup_extra")
    public final JsonElement LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C810860Vkf)) {
            return false;
        }
        C810860Vkf c810860Vkf = (C810860Vkf) obj;
        return Intrinsics.areEqual(this.LIZ, c810860Vkf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c810860Vkf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c810860Vkf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c810860Vkf.LIZLLL) && Intrinsics.areEqual(this.LJ, c810860Vkf.LJ) && Intrinsics.areEqual(this.LJFF, c810860Vkf.LJFF) && Intrinsics.areEqual(this.LJI, c810860Vkf.LJI) && Intrinsics.areEqual(this.LJII, c810860Vkf.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c810860Vkf.LJIIIIZZ);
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
        Map<String, Integer> map = this.LJI;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (map2 == null ? 0 : map2.hashCode())) * 31;
        JsonElement jsonElement = this.LJIIIIZZ;
        return iHashCode8 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupsInfo(popup_cover=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", description=");
        sb.append(this.LIZJ);
        sb.append(", button_text=");
        sb.append(this.LIZLLL);
        sb.append(", button_schema=");
        sb.append(this.LJ);
        sb.append(", popupType=");
        sb.append(this.LJFF);
        sb.append(", popupAbility=");
        sb.append(this.LJI);
        sb.append(", logExtra=");
        sb.append(this.LJII);
        sb.append(", popupExtra=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJII;
    }

    public final Map<String, Integer> LJ() {
        return this.LJI;
    }

    public final JsonElement LJFF() {
        return this.LJIIIIZZ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public C810860Vkf() {
        this(null, null, null, null, null, "", null, null, null);
    }

    public C810860Vkf(String str, String str2, String str3, String str4, String str5, String str6, Map<String, Integer> map, Map<String, String> map2, JsonElement jsonElement) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = map;
        this.LJII = map2;
        this.LJIIIIZZ = jsonElement;
    }
}
