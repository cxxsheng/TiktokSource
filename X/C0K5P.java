package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0K5P, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K5P extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "contentSource", required = true)
    String getContentSource();

    @XBridgeParamField(isGetter = true, keyPath = "materials", nestedClassType = C0K5T.class, required = true)
    List<C0K5T> getMaterials();

    @XBridgeParamField(isGetter = false, keyPath = "contentSource", required = true)
    void setContentSource(String str);

    @XBridgeParamField(isGetter = false, keyPath = "materials", nestedClassType = C0K5T.class, required = true)
    void setMaterials(List<? extends C0K5T> list);
}
