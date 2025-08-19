package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.0KGD, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KGD extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "category_id", required = true)
    String getCategoryId();

    @XBridgeParamField(isGetter = true, keyPath = "icon", required = true)
    Map<String, Object> getIcon();

    @XBridgeParamField(isGetter = true, keyPath = "name", required = true)
    String getName();
}
