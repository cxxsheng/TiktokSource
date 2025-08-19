package X;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0niL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449500niL extends BaseSchemaModel {

    @SerializedName("biz_id")
    public final String a;

    @SerializedName("type")
    public final String b;

    @SerializedName("room_id")
    public final String c;

    @SerializedName("to_user_id")
    public final String d;

    @SerializedName("request_page")
    public final String e;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String f;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public final String getSchemaHost() {
        return "webcast_linkmic_dynamic_event";
    }

    public final String getBizId() {
        return this.a;
    }
}
