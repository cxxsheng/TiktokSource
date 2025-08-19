package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0cBs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1006530cBs extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "commonTransInfo", required = false)
    String getCommonTransInfo();

    @XBridgeParamField(isGetter = true, keyPath = "diamondTrackParams", required = false)
    String getDiamondTrackParams();

    @XBridgeParamField(isGetter = true, keyPath = "feedTrackParams", required = false)
    String getFeedTrackParams();

    @XBridgeParamField(isGetter = false, keyPath = "commonTransInfo", required = false)
    void setCommonTransInfo(String str);

    @XBridgeParamField(isGetter = false, keyPath = "diamondTrackParams", required = false)
    void setDiamondTrackParams(String str);

    @XBridgeParamField(isGetter = false, keyPath = "feedTrackParams", required = false)
    void setFeedTrackParams(String str);
}
