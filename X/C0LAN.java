package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0LAN, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0LAN extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "anchor", nestedClassType = C0LAP.class, required = false)
    C0LAP getAnchor();

    @XBridgeParamField(isGetter = true, keyPath = "backgroundImageUrlList", primitiveClassType = String.class, required = false)
    List<String> getBackgroundImageUrlList();

    @XBridgeParamField(isGetter = true, keyPath = "contentSource", required = false)
    String getContentSource();

    @XBridgeParamField(isGetter = true, keyPath = "effectCategory", required = false)
    String getEffectCategory();

    @XBridgeParamField(isGetter = true, keyPath = "effectId", required = false)
    String getEffectId();

    @XBridgeParamField(isGetter = true, keyPath = "effectPanel", required = false)
    String getEffectPanel();

    @XBridgeParamField(isGetter = true, keyPath = "effectStyleIndex", required = false)
    String getEffectStyleIndex();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enterMethod", required = false)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "extraInfo", required = true)
    Map<String, Object> getExtraInfo();

    @XBridgeParamField(isGetter = true, keyPath = "hashTagStickerConfigs", required = false)
    String getHashTagStickerConfigs();

    @XBridgeParamField(isGetter = true, keyPath = "height", required = false)
    Number getHeight();

    @XBridgeParamField(isGetter = true, keyPath = "landingStrategy", nestedClassType = C0LAQ.class, required = false)
    C0LAQ getLandingStrategy();

    @XBridgeParamField(isGetter = true, keyPath = "musicDuration", required = false)
    Number getMusicDuration();

    @XBridgeParamField(isGetter = true, keyPath = "musicId", required = false)
    String getMusicId();

    @XBridgeParamField(isGetter = true, keyPath = "needImageIcon", required = false)
    Boolean getNeedImageIcon();

    @XBridgeParamField(isGetter = true, keyPath = "relatedReviewContent", required = false)
    String getRelatedReviewContent();

    @XBridgeParamField(isGetter = true, keyPath = "resourceUri", required = false)
    String getResourceUri();

    @XBridgeParamField(isGetter = true, keyPath = "shareFromKey", required = true)
    String getShareFromKey();

    @XBridgeParamField(isGetter = true, keyPath = "shareFromType", required = true)
    String getShareFromType();

    @XBridgeParamField(isGetter = true, keyPath = "shootEnterFrom", required = false)
    String getShootEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "stickerText", required = false)
    String getStickerText();

    @XBridgeParamField(isGetter = true, keyPath = "title1", required = false)
    String getTitle1();

    @XBridgeParamField(isGetter = true, keyPath = "title2", required = false)
    String getTitle2();

    @XBridgeParamField(isGetter = true, keyPath = "unmodifiablePublishParams", required = false)
    String getUnmodifiablePublishParams();

    @XBridgeParamField(isGetter = true, keyPath = "urlList", primitiveClassType = String.class, required = true)
    List<String> getUrlList();

    @XBridgeParamField(isGetter = true, keyPath = "useGradientBackground", required = true)
    boolean getUseGradientBackground();

    @XBridgeParamField(isGetter = true, keyPath = "width", required = false)
    Number getWidth();
}
