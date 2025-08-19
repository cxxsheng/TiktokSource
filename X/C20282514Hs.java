package X;

import com.bytedance.android.ec.model.ECApiData;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.14Hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20282514Hs extends ECApiData {

    @SerializedName("item_cards")
    public final List<JsonObject> a;

    @SerializedName("cursor")
    public final int b;

    @SerializedName("ab")
    public final JsonObject c;

    @SerializedName("ad")
    public final JsonObject d;

    @SerializedName("has_more")
    public final boolean e;

    @SerializedName("tabs")
    public final List<JsonObject> f;

    @SerializedName("show_tab_id")
    public final String g;

    @SerializedName("multi_tabs")
    public final List<JsonObject> h;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final JsonObject i;

    @SerializedName("extra_v2")
    public final JsonObject j;

    @SerializedName("bg_config")
    public final JsonObject k;

    public final JsonObject LIZ() {
        return this.d;
    }

    public final JsonObject LIZIZ() {
        return this.k;
    }

    public final JsonObject LIZJ() {
        return this.i;
    }

    public final List<JsonObject> LIZLLL() {
        return this.a;
    }

    public final List<JsonObject> LJ() {
        return this.h;
    }
}
