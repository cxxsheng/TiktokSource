package X;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0msA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417150msA extends BaseSchemaModel {

    @SerializedName("restart_config")
    public String a = "";

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public final String getSchemaHost() {
        return "webcast_restart_live";
    }

    public final String LIZ() {
        return this.a;
    }
}
