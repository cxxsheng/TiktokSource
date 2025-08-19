package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0LAQ, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0LAQ extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "noLanding", required = true)
    boolean getNoLanding();

    @XBridgeParamField(isGetter = true, keyPath = "scheme", required = true)
    String getScheme();
}
