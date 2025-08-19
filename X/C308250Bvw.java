package X;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Bvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308250Bvw extends BaseSchemaModel {

    @SerializedName("query_user_name")
    public String a;

    @SerializedName("query_user_id")
    public long b;

    @SerializedName("request_page")
    public String c;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public final String getSchemaHost() {
        return "webcast_open_hight_score";
    }

    public final long LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final String getRequestPage() {
        return this.c;
    }
}
