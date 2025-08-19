package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0hEY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1200390hEY extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "imageUrl", required = true)
    Map<String, Object> getImageUrl();

    @XBridgeParamField(isGetter = true, keyPath = "searchKeyword", required = true)
    String getSearchKeyword();

    @XBridgeParamField(isGetter = true, keyPath = "source", required = true)
    String getSource();
}
