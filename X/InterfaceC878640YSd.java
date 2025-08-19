package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0YSd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC878640YSd extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "anchor", nestedClassType = InterfaceC878630YSc.class, required = false)
    InterfaceC878630YSc getAnchor();

    @XBridgeParamField(isGetter = true, keyPath = "android_offset_mode", required = false)
    Boolean getAndroidOffsetMode();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = false)
    String getSchema();
}
