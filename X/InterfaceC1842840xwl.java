package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0xwl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1842840xwl extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_CONTENT, required = true)
    Object getContent();

    @XBridgeParamField(isGetter = true, keyPath = "disableCreateGroup", required = false)
    Boolean getDisableCreateGroup();

    @XBridgeParamField(isGetter = true, keyPath = "disabledSecUids", primitiveClassType = String.class, required = false)
    List<String> getDisabledSecUids();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enterMethod", required = false)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "ext", required = false)
    String getExt();

    @XBridgeParamField(isGetter = true, keyPath = "filterBlockedRelation", required = false)
    Boolean getFilterBlockedRelation();

    @XBridgeParamField(isGetter = true, keyPath = "filterGroup", required = false)
    Boolean getFilterGroup();

    @XBridgeParamField(isGetter = true, keyPath = "forbidSingleFollow", required = false)
    Boolean getForbidSingleFollow();

    @XBridgeParamField(isGetter = true, keyPath = "forbidToastAfterShare", required = false)
    Boolean getForbidToastAfterShare();

    @XBridgeParamField(isGetter = true, keyPath = "forceLight", required = false)
    Boolean getForceLight();

    @XBridgeParamField(isGetter = true, keyPath = "mobExt", required = false)
    String getMobExt();

    @XBridgeParamField(isGetter = true, keyPath = "msgType", required = true)
    Number getMsgType();

    @XBridgeParamField(isGetter = true, keyPath = "onlyShowSecUids", primitiveClassType = String.class, required = false)
    List<String> getOnlyShowSecUids();
}
