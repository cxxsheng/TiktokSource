package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0Ko7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC532720Ko7 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "imagePath", required = true)
    String getImagePath();

    @XBridgeParamField(isGetter = false, keyPath = "imagePath", required = true)
    void setImagePath(String str);
}
