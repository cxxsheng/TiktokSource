package X;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.07cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1945107cs extends BaseSchemaModel {

    @SerializedName("source_params")
    public String a;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public final String getSchemaHost() {
        return "webcast_open_real_time_chorus";
    }

    public final String getSourceParams() {
        return this.a;
    }
}
