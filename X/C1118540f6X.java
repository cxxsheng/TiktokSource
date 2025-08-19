package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f6X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118540f6X {

    @SerializedName("bind_alasrc")
    public final String LIZ;

    @SerializedName("bind_keyword")
    public final String LIZIZ;

    @SerializedName("install_date")
    public final String LIZJ;

    @SerializedName("landing_page_params")
    public final C1118680f6l LIZLLL;

    @SerializedName("name")
    public final String LJ;

    @SerializedName("widget_shown_desc")
    public final String LJFF;

    @SerializedName("widget_shown_title")
    public final String LJI;

    @SerializedName("widget_shown_icon")
    public final String LJII;

    @SerializedName("series_id")
    public final Long LJIIIIZZ = 0L;

    @SerializedName("series_type")
    public final Long LJIIIZ = 0L;

    @SerializedName("total_episode")
    public final Long LJIIJ = 0L;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final C1118680f6l LIZJ() {
        return this.LIZLLL;
    }

    public final Long LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final Long LJ() {
        return this.LJIIIZ;
    }

    public final Long LJFF() {
        return this.LJIIJ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJII;
    }

    public final String LJIIIIZZ() {
        return this.LJI;
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
