package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0Ka3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC524000Ka3 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "adExtra", required = false)
    Map<String, Object> getAdExtra();

    @XBridgeParamField(isGetter = true, keyPath = "adFrom", required = true)
    String getAdFrom();

    @XBridgeParamField(isGetter = true, keyPath = "creatorID", required = true)
    String getCreatorID();

    @XBridgeParamField(isGetter = true, keyPath = "extraData", required = false)
    Map<String, Object> getExtraData();

    @XBridgeParamField(isGetter = true, keyPath = "popupReward", required = true)
    Map<String, Object> getPopupReward();

    @XBridgeParamField(isGetter = true, keyPath = "rit", required = true)
    String getRit();

    @XBridgeParamField(isGetter = true, keyPath = "timestamp", required = true)
    Number getTimestamp();
}
