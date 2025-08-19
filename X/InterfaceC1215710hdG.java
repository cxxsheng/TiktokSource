package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.0hdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1215710hdG extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "animate_url", required = true)
    Map<String, Object> getAnimate_url();

    @XBridgeParamField(isGetter = true, keyPath = "id", required = true)
    Number getId();

    @XBridgeParamField(isGetter = true, keyPath = "static_url", required = true)
    Map<String, Object> getStatic_url();

    @XBridgeParamField(isGetter = true, keyPath = "sticker_type", required = true)
    Number getSticker_type();
}
