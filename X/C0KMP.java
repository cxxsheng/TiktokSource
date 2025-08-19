package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KMP, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KMP extends XBaseParamModel {
    @XBridgeStringEnum(option = {"images", "shoot", "record"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "defaultTab", required = false)
    String getDefaultTab();

    @XBridgeParamField(isGetter = true, keyPath = "logParams", required = true)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = true, keyPath = "maxImageCount", required = true)
    Number getMaxImageCount();

    @XBridgeParamField(isGetter = true, keyPath = "videoConfig", nestedClassType = C0KMS.class, required = false)
    C0KMS getVideoConfig();
}
