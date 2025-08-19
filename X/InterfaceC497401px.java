package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.tt.miniapphost.AppbrandHostConstants;

@XBridgeParamModel
/* renamed from: X.01px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC497401px extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "key", required = false)
    String getKey();

    @XBridgeParamField(isGetter = true, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, required = false)
    String getPath();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = false)
    String getType();
}
