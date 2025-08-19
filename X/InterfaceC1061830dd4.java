package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.0dd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1061830dd4 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "businessParams", required = false)
    Map<String, Object> getBusinessParams();

    @XBridgeParamField(isGetter = true, keyPath = "customItem", required = true)
    String getCustomItem();
}
