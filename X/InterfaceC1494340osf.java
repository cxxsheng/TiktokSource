package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0osf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1494340osf extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bizCode", required = true)
    String getBizCode();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(stringValue = ProfileManager.VERSION, type = DefaultType.STRING), isGetter = true, keyPath = "level", required = true)
    Number getLevel();
}
