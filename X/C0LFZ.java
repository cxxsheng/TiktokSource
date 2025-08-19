package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.List;
import java.util.Map;

/* renamed from: X.0LFZ, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0LFZ extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "customStickers", required = false)
    List<Object> getCustomStickers();

    @XBridgeParamField(isGetter = true, keyPath = "hashtagStickers", required = false)
    List<Object> getHashtagStickers();

    @XBridgeParamField(isGetter = true, keyPath = "mentionStickers", required = false)
    List<Object> getMentionStickers();

    @XBridgeParamField(isGetter = true, keyPath = "poiSticker", required = false)
    Map<String, Object> getPoiSticker();

    @XBridgeParamField(isGetter = true, keyPath = "quickFlashSticker", required = false)
    Map<String, Object> getQuickFlashSticker();
}
