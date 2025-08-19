package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0LJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC545110LJi extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "client_key", required = true)
    String getClientKey();

    @XBridgeParamField(isGetter = true, keyPath = "source_from", required = true)
    String getSourceFrom();

    @XBridgeParamField(isGetter = true, keyPath = "is_landspace", required = false)
    Boolean isLandspace();
}
