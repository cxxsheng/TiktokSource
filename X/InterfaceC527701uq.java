package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.01uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC527701uq extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "res", required = false)
    Map<String, Object> getRes();

    @XBridgeParamField(isGetter = false, keyPath = "res", required = false)
    void setRes(Map<String, ? extends Object> map);
}
