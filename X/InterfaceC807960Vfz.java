package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0Vfz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC807960Vfz extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "ban_album", required = false)
    Boolean getBanAlbum();

    @XBridgeParamField(isGetter = true, keyPath = "ban_camera", required = false)
    Boolean getBanCamera();

    @XBridgeParamField(isGetter = true, keyPath = "ban_scan", required = false)
    Boolean getBanScan();

    @XBridgeParamField(isGetter = true, keyPath = "card_type", required = true)
    Number getCardType();

    @XBridgeParamField(isGetter = true, keyPath = "direction", required = false)
    Number getDirection();
}
