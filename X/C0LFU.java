package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0LFU, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0LFU extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "anchorInfo", nestedClassType = InterfaceC544020LFd.class, required = false)
    InterfaceC544020LFd getAnchorInfo();

    @XBridgeParamField(isGetter = true, keyPath = "clientKey", required = true)
    String getClientKey();

    @XBridgeParamField(isGetter = true, keyPath = "dailyParam", nestedClassType = InterfaceC544040LFf.class, required = false)
    InterfaceC544040LFf getDailyParam();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "downloadType", required = false)
    @XBridgeIntEnum(option = {1, 2})
    Number getDownloadType();

    @XBridgeParamField(isGetter = true, keyPath = "effectObject", nestedClassType = InterfaceC544100LFl.class, required = false)
    InterfaceC544100LFl getEffectObject();

    @XBridgeParamField(isGetter = true, keyPath = "feature", required = false)
    String getFeature();

    @XBridgeParamField(isGetter = true, keyPath = "mediaContent", nestedClassType = C0LFX.class, required = true)
    C0LFX getMediaContent();

    @XBridgeParamField(isGetter = true, keyPath = "microAppInfo", nestedClassType = InterfaceC544030LFe.class, required = false)
    InterfaceC544030LFe getMicroAppInfo();

    @XBridgeParamField(isGetter = true, keyPath = "musicParamObject", nestedClassType = InterfaceC544050LFg.class, required = false)
    InterfaceC544050LFg getMusicParamObject();

    @XBridgeParamField(isGetter = true, keyPath = "poiId", required = false)
    String getPoiId();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "privateStatus", required = false)
    @XBridgeIntEnum(option = {0, 1, 2})
    Number getPrivateStatus();

    @XBridgeParamField(isGetter = true, keyPath = "shareToPublish", required = false)
    Number getShareToPublish();

    @XBridgeParamField(isGetter = true, keyPath = "shareToType", required = true)
    Number getShareToType();

    @XBridgeParamField(isGetter = true, keyPath = "state", required = false)
    String getState();

    @XBridgeParamField(isGetter = true, keyPath = "stickersObject", nestedClassType = C0LFZ.class, required = false)
    C0LFZ getStickersObject();

    @XBridgeParamField(isGetter = true, keyPath = "titleObject", nestedClassType = InterfaceC544000LFb.class, required = false)
    InterfaceC544000LFb getTitleObject();
}
