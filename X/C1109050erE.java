package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0erE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109050erE {

    @SerializedName("confirm_button_text")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZIZ;

    @SerializedName("popup_cover")
    public final String LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ;

    @SerializedName("popup_type")
    public final String LJFF;

    @SerializedName("popup_extra")
    public final JsonElement LJI;

    @SerializedName("sidebar_business_id")
    public final String LJII;

    @SerializedName("bind_sidebar")
    public final Boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1109050erE)) {
            return false;
        }
        C1109050erE c1109050erE = (C1109050erE) obj;
        return Intrinsics.areEqual(this.LIZ, c1109050erE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1109050erE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1109050erE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1109050erE.LIZLLL) && Intrinsics.areEqual(this.LJ, c1109050erE.LJ) && Intrinsics.areEqual(this.LJFF, c1109050erE.LJFF) && Intrinsics.areEqual(this.LJI, c1109050erE.LJI) && Intrinsics.areEqual(this.LJII, c1109050erE.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1109050erE.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JsonElement jsonElement = this.LJI;
        int iHashCode3 = (((iHashCode2 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31) + this.LJII.hashCode()) * 31;
        Boolean bool = this.LJIIIIZZ;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UniversalPopupStruct(confirm_button_text=");
        sb.append(this.LIZ);
        sb.append(", description=");
        sb.append(this.LIZIZ);
        sb.append(", popup_cover=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(", popupType=");
        sb.append(this.LJFF);
        sb.append(", popupExtra=");
        sb.append(this.LJI);
        sb.append(", sidebarBusinessId=");
        sb.append(this.LJII);
        sb.append(", bindSidebar=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final JsonElement LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LJII;
    }

    public final String LJIIIIZZ() {
        return this.LJ;
    }

    public C1109050erE() {
        this("", "", "", "", "", "", null, "", Boolean.FALSE);
    }

    public C1109050erE(String confirm_button_text, String description, String popup_cover, String schema, String title, String str, JsonElement jsonElement, String sidebarBusinessId, Boolean bool) {
        Intrinsics.checkNotNullParameter(confirm_button_text, "confirm_button_text");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(popup_cover, "popup_cover");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sidebarBusinessId, "sidebarBusinessId");
        this.LIZ = confirm_button_text;
        this.LIZIZ = description;
        this.LIZJ = popup_cover;
        this.LIZLLL = schema;
        this.LJ = title;
        this.LJFF = str;
        this.LJI = jsonElement;
        this.LJII = sidebarBusinessId;
        this.LJIIIIZZ = bool;
    }
}
