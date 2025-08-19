package X;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n5J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1425300n5J extends BaseSchemaModel {

    @SerializedName("categoryKey")
    public String a;

    @SerializedName("subCategoryKey")
    public String b;

    @SerializedName("effectID")
    public String c;

    @SerializedName("shouldScrollToEffect")
    public Boolean d;

    @SerializedName("shouldSelectEffect")
    public Boolean e;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public final String getSchemaHost() {
        return "webcast_open_live_effect_panel";
    }

    public final String LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.c;
    }

    public final Boolean LIZJ() {
        return this.d;
    }

    public final Boolean LIZLLL() {
        return this.e;
    }

    public final String LJ() {
        return this.b;
    }
}
