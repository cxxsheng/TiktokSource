package X;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Bsd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306200Bsd extends BaseSchemaModel {

    @SerializedName("type")
    public String a;

    @SerializedName("source")
    public String b;

    @SerializedName("match_type")
    public Integer c;

    @SerializedName("request_source")
    public String d;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public final String getSchemaHost() {
        return "webcast_open_play_mode_panel";
    }

    public final Integer LIZ() {
        return this.c;
    }

    public final String LIZIZ() {
        return this.d;
    }

    public final String getSource() {
        return this.b;
    }

    public final String getType() {
        return this.a;
    }
}
