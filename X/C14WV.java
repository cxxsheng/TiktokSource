package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.14WV, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14WV extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "normalMessageMethod", primitiveClassType = String.class, required = false)
    List<String> getNormalMessageMethod();

    @XBridgeParamField(isGetter = true, keyPath = "roomId", required = true)
    String getRoomId();

    @XBridgeParamField(isGetter = true, keyPath = "streamMessageMethod", primitiveClassType = String.class, required = false)
    List<String> getStreamMessageMethod();
}
