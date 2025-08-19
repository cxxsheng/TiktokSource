package X;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Beh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297560Beh extends BaseSchemaModel {

    @SerializedName("source_params")
    public String a;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public final String getSchemaHost() {
        return "webcast_open_video_chorus";
    }

    public final String getSourceParams() {
        return this.a;
    }
}
