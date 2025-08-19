package X;

import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337721GVz extends BaseNativeInfo {
    public String LIZ;
    public int LIZIZ;
    public String LIZJ;

    public C2337721GVz() {
        super("nativeError");
        this.LIZ = "lynx_error";
    }

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public final void fillInJsonObject(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JsonUtils.safePut(jsonObject, Scene.SCENE_SERVICE, this.LIZ);
        JsonUtils.safePut(jsonObject, "error_code", this.LIZIZ);
        JsonUtils.safePut(jsonObject, "error_msg", this.LIZJ);
    }
}
