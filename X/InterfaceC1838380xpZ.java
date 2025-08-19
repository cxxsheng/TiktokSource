package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0xpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1838380xpZ extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "favorite", required = true)
    boolean getFavorite();

    @XBridgeParamField(isGetter = true, keyPath = "prop_id", required = true)
    String getProp_id();
}
