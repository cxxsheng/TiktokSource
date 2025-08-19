package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.1GR6, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1GR6 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "config", nestedClassType = C1GR9.class, required = false)
    C1GR9 getConfig();

    @XBridgeParamField(isGetter = true, keyPath = "presetData", nestedClassType = C1GRA.class, required = false)
    C1GRA getPresetData();

    @XBridgeParamField(isGetter = true, keyPath = "scriptSchema", required = true)
    String getScriptSchema();
}
