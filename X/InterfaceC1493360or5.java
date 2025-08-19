package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0or5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493360or5 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "fontSize", required = true)
    Number getFontSize();

    @XBridgeParamField(isGetter = true, keyPath = "maxWidth", required = true)
    Number getMaxWidth();

    @XBridgeParamField(isGetter = true, keyPath = "text", required = true)
    String getText();
}
