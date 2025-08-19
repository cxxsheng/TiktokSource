package X;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.07LO, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07LO extends BaseSchemaModel {

    @SerializedName(Constants.APP_ID)
    public final String a;

    @SerializedName("location")
    public final String b;

    @SerializedName("launch_from")
    public final String c;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public final String getSchemaHost() {
        return "webcast_live_mg";
    }

    public final String getAppId() {
        return this.a;
    }

    public C07LO() {
        this("", null, null);
    }

    public C07LO(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
