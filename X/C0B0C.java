package X;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0B0C, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B0C extends BaseSchemaModel {

    @SerializedName("room_id")
    public final String a;

    @SerializedName("match_scene")
    public final Integer b;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public final String getSchemaHost() {
        return "webcast_fast_match";
    }

    public final Integer LIZ() {
        return this.b;
    }

    public final String getRoomId() {
        return this.a;
    }

    public C0B0C(String str, Integer num) {
        this.a = str;
        this.b = num;
    }
}
