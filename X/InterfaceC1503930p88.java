package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0p88, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1503930p88 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "params", required = true)
    Object getParams();

    @XBridgeParamField(isGetter = true, keyPath = "showSpuTab", required = true)
    boolean getShowSpuTab();

    @XBridgeParamField(isGetter = true, keyPath = "spuPageSchema", required = true)
    String getSpuPageSchema();
}
