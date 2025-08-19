package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.01u2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC522701u2 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "localUri", required = true)
    String getLocalUri();

    @XBridgeParamField(isGetter = true, keyPath = "onlineUri", required = true)
    String getOnlineUri();
}
