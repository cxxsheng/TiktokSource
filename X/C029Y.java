package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.029Y, reason: invalid class name */
/* loaded from: classes.dex */
public interface C029Y extends XBaseParamModel {
    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(stringValue = ProfileManager.VERSION, type = DefaultType.STRING), isGetter = true, keyPath = "action", required = true)
    Number getAction();

    @XBridgeParamField(isGetter = true, keyPath = "cacheData", required = false)
    String getCacheData();

    @XBridgeParamField(isGetter = true, keyPath = "checkParams", primitiveClassType = String.class, required = false)
    List<String> getCheckParams();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = true)
    String getSchema();
}
