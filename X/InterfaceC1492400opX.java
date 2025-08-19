package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0opX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1492400opX extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "imagePath", required = true)
    String getImagePath();

    @XBridgeParamField(isGetter = true, keyPath = "videoPath", required = true)
    String getVideoPath();
}
