package X;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Ax8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283510Ax8 extends BaseSchemaModel {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String a;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public final String getSchemaHost() {
        return "webcast_open_mini_game_app";
    }

    public final String LIZ() {
        return this.a;
    }

    public C283510Ax8(String str) {
        this.a = str;
    }
}
