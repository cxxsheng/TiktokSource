package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.16Gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20789616Gt extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "errorPhotos", required = true)
    String getErrorPhotos();

    @XBridgeParamField(isGetter = false, keyPath = "errorPhotos", required = true)
    void setErrorPhotos(String str);
}
