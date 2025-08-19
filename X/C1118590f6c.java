package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118590f6c {

    @SerializedName("app_widget_id")
    public final String LIZ;

    @SerializedName("app_widget_key")
    public final String LIZIZ;

    @SerializedName("key_word")
    public final String LIZJ;

    @SerializedName("layout_id")
    public final String LIZLLL;

    @SerializedName("search_widget_bind_alasrc")
    public final String LJ;

    @SerializedName("search_widget_bind_keyword")
    public final String LJFF;

    @SerializedName("search_widget_info")
    public final String LJI;

    @SerializedName("widget_click_type")
    public final String LJII;

    @SerializedName("words_content")
    public final String LJIIIIZZ;

    @SerializedName("words_position")
    public final String LJIIIZ;

    @SerializedName("words_source")
    public final String LJIIJ;

    public final String LIZ() {
        return this.LJI;
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
