package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0VaA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC804350VaA extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "afid", required = false)
    Number getAfid();

    @XBridgeParamField(isGetter = true, keyPath = "extraBizParams", required = false)
    Map<String, Object> getExtraBizParams();

    @XBridgeParamField(isGetter = true, keyPath = "status", required = false)
    Number getStatus();

    @XBridgeParamField(isGetter = true, keyPath = "verifyExtraParams", required = false)
    Map<String, Object> getVerifyExtraParams();

    @XBridgeParamField(isGetter = true, keyPath = "verifyTicket", required = false)
    String getVerifyTicket();

    @XBridgeParamField(isGetter = true, keyPath = "verifyWay", required = false)
    String getVerifyWay();
}
