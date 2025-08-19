package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0kzh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1344940kzh extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "anchorId", required = false)
    String getAnchorId();

    @XBridgeParamField(isGetter = true, keyPath = "hotSpotSentence", required = false)
    String getHotSpotSentence();

    @XBridgeParamField(isGetter = true, keyPath = "logParams", required = false)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = true, keyPath = "musicId", required = false)
    String getMusicId();

    @XBridgeParamField(isGetter = true, keyPath = "sentence", required = false)
    String getSentence();

    @XBridgeParamField(isGetter = true, keyPath = "stickerId", required = false)
    String getStickerId();

    @XBridgeParamField(isGetter = true, keyPath = "tokenType", required = false)
    String getTokenType();

    @XBridgeParamField(isGetter = true, keyPath = "isAiEffect", required = false)
    Boolean isAiEffect();

    @XBridgeParamField(isGetter = true, keyPath = "isImageTextTemplate", required = false)
    Boolean isImageTextTemplate();
}
