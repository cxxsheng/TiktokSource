package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0p1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1499910p1e extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "accessKey", required = true)
    String getAccessKey();

    @XBridgeParamField(isGetter = true, keyPath = "channel", required = true)
    String getChannel();
}
