package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.01uL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC524601uL extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "data", required = false)
    Map<String, Object> getData();

    @XBridgeParamField(isGetter = true, keyPath = "ext", required = false)
    Map<String, Object> getExt();

    @XBridgeParamField(isGetter = true, keyPath = "name", required = true)
    String getName();
}
