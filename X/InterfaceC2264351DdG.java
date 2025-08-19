package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.1DdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2264351DdG extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "animate_type", required = true)
    String getAnimateType();

    @XBridgeParamField(isGetter = true, keyPath = "animate_url", nestedClassType = InterfaceC2264361DdH.class, required = true)
    InterfaceC2264361DdH getAnimateUrl();

    @XBridgeParamField(isGetter = true, keyPath = "c_short_id", required = false)
    String getCShortId();

    @XBridgeParamField(isGetter = true, keyPath = "conversation_type", required = true)
    Number getConversationType();

    @XBridgeParamField(isGetter = true, keyPath = "display_name", required = true)
    String getDisplayName();

    @XBridgeParamField(isGetter = true, keyPath = "height", required = true)
    Number getHeight();

    @XBridgeParamField(isGetter = true, keyPath = "id", required = true)
    String getId();

    @XBridgeParamField(isGetter = true, keyPath = "mob_ext", required = true)
    Map<String, Object> getMobExt();

    @XBridgeParamField(isGetter = true, keyPath = "static_type", required = true)
    String getStaticType();

    @XBridgeParamField(isGetter = true, keyPath = "static_url", nestedClassType = InterfaceC2264371DdI.class, required = true)
    InterfaceC2264371DdI getStaticUrl();

    @XBridgeParamField(isGetter = true, keyPath = "sticker_type", required = true)
    Number getStickerType();

    @XBridgeParamField(isGetter = true, keyPath = "to_user_id", required = false)
    String getToUserId();

    @XBridgeParamField(isGetter = true, keyPath = "width", required = true)
    Number getWidth();
}
