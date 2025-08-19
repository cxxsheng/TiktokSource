package X;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0niJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449480niJ extends BaseSchemaModel {

    @SerializedName("image_url")
    public final String a;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public final String getSchemaHost() {
        return "webcast_pic_preview";
    }

    public final String getUrl() {
        return this.a;
    }

    public C1449480niJ(String str) {
        this.a = str;
    }
}
