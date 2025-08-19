package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KL7, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KL7 extends XBaseResultModel {
    @XBridgeStringEnum(option = {"update", "add"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "action", required = false)
    String getAction();

    @XBridgeParamField(isGetter = true, keyPath = "errorCode", required = true)
    Number getErrorCode();

    @XBridgeParamField(isGetter = true, keyPath = "errorMsg", required = false)
    String getErrorMsg();

    @XBridgeParamField(isGetter = true, keyPath = "respInstances", nestedClassType = C0KL4.class, required = false)
    List<C0KL4> getRespInstances();

    @XBridgeStringEnum(option = {"images", "shoot", "record"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "selectedTab", required = false)
    String getSelectedTab();

    @XBridgeStringEnum(option = {"update", "add"})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "action", required = false)
    void setAction(String str);

    @XBridgeParamField(isGetter = false, keyPath = "errorCode", required = true)
    void setErrorCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "errorMsg", required = false)
    void setErrorMsg(String str);

    @XBridgeParamField(isGetter = false, keyPath = "respInstances", nestedClassType = C0KL4.class, required = false)
    void setRespInstances(List<? extends C0KL4> list);

    @XBridgeStringEnum(option = {"images", "shoot", "record"})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "selectedTab", required = false)
    void setSelectedTab(String str);
}
