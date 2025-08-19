package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0or8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493390or8 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "fontSize", required = true)
    Number getFontSize();

    @XBridgeParamField(isGetter = true, keyPath = "text", required = true)
    String getText();
}
