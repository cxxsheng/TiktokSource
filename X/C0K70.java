package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0K70, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K70 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "imagePathList", primitiveClassType = String.class, required = false)
    List<String> getImagePathList();

    @XBridgeParamField(isGetter = false, keyPath = "imagePathList", primitiveClassType = String.class, required = false)
    void setImagePathList(List<String> list);
}
