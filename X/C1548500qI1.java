package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qI1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548500qI1 extends BDXLynxKitModel implements InterfaceC1543250q9Y {
    public StringParam LJJIJL;
    public BooleanParam LJJIJLIJ;

    @Override // X.InterfaceC1543250q9Y
    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StringParam stringParam = this.LJJIJL;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channelName");
        }
        JSONObject jSONObjectPutOpt = jSONObject.putOpt("ad_channel_name", stringParam.getValue());
        Intrinsics.checkExpressionValueIsNotNull(jSONObjectPutOpt, "JSONObject()\n           …name\", channelName.value)");
        return jSONObjectPutOpt;
    }

    public final String LIZIZ() {
        StringParam stringParam = this.LJJIJL;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channelName");
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    @Override // com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData iSchemaData) {
        super.initWithData(iSchemaData);
        this.LJJIJL = new StringParam(iSchemaData, "lynx_channel_name", null);
        this.LJJIJLIJ = new BooleanParam(iSchemaData, "hide_lynx_button", Boolean.FALSE);
    }
}
