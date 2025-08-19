package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.List;
import java.util.Map;

/* renamed from: X.0KKX, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KKX extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "aiErase", required = false)
    Map<String, Object> getAiErase();

    @XBridgeParamField(isGetter = true, keyPath = "bottomNextTitle", required = false)
    String getBottomNextTitle();

    @XBridgeParamField(isGetter = true, keyPath = "brush", required = false)
    Map<String, Object> getBrush();

    @XBridgeParamField(isGetter = true, keyPath = "crop", required = false)
    Map<String, Object> getCrop();

    @XBridgeParamField(isGetter = true, keyPath = "instances", nestedClassType = C0KJP.class, required = false)
    List<C0KJP> getInstances();

    @XBridgeParamField(isGetter = true, keyPath = "textSticker", required = false)
    Map<String, Object> getTextSticker();

    @XBridgeParamField(isGetter = true, keyPath = "toolbar", nestedClassType = C0KJR.class, required = false)
    C0KJR getToolbar();
}
