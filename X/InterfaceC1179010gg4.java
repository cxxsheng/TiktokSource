package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0gg4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1179010gg4 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "searchBgConfig", required = true)
    Map<String, Object> getSearchBgConfig();

    @XBridgeParamField(isGetter = true, keyPath = "searchId", required = true)
    String getSearchId();
}
