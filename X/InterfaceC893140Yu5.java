package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0Yu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC893140Yu5 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "animation", required = true)
    boolean getAnimation();

    @XBridgeParamField(isGetter = true, keyPath = "needCompletionCallback", required = false)
    Number getNeedCompletionCallback();

    @XBridgeParamField(isGetter = true, keyPath = "offset", required = false)
    Number getOffset();
}
