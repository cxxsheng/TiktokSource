package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.18Fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21296218Fp extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bizData", required = false)
    Map<String, Object> getBizData();

    @XBridgeParamField(isGetter = true, keyPath = "certID", required = true)
    String getCertID();

    @XBridgeParamField(isGetter = true, keyPath = "certOperator", required = true)
    Number getCertOperator();

    @XBridgeParamField(isGetter = true, keyPath = "expireTime", required = false)
    Number getExpireTime();

    @XBridgeParamField(isGetter = true, keyPath = "monitorParams", required = false)
    Map<String, Object> getMonitorParams();
}
