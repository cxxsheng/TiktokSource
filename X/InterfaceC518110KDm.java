package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KDm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC518110KDm extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "contentSubType", required = true)
    Number getContentSubType();

    @XBridgeParamField(isGetter = true, keyPath = "previousPage", required = true)
    String getPreviousPage();

    @XBridgeParamField(isGetter = true, keyPath = "seriesId", required = true)
    String getSeriesId();
}
