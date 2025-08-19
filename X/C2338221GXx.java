package X;

import com.bytedance.android.monitorV2.entity.NativeCommon;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.lynx.tasm.LynxEnv;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338221GXx extends NativeCommon {
    public int LIZ;
    public String LIZIZ = "";
    public final String LIZJ = LynxEnv.inst().getLynxVersion();
    public volatile boolean LIZLLL;

    public C2338221GXx() {
        this.containerType = "lynx";
    }

    @Override // com.bytedance.android.monitorV2.entity.NativeCommon, com.bytedance.android.monitorV2.base.BaseMonitorData
    public final void fillInJsonObject(JSONObject jSONObject) throws JSONException {
        super.fillInJsonObject(jSONObject);
        JsonUtils.safePut(jSONObject, "template_state", this.LIZ);
        JsonUtils.safePut(jSONObject, "lynx_version", this.LIZJ);
        JsonUtils.safePut(jSONObject, "page_version", this.LIZIZ);
    }
}
