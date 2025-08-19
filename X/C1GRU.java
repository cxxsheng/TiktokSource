package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.1GRU, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1GRU extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "androidUseHighQuality", required = false)
    Boolean getAndroidUseHighQuality();

    @XBridgeParamField(isGetter = true, keyPath = "btmId", required = false)
    String getBtmId();

    @XBridgeParamField(isGetter = true, keyPath = "btmPageId", required = false)
    String getBtmPageId();

    @XBridgeParamField(isGetter = true, keyPath = "descriptionList", primitiveClassType = String.class, required = false)
    List<String> getDescriptionList();

    @XBridgeParamField(isGetter = true, keyPath = "enableShield", required = false)
    Boolean getEnableShield();

    @XBridgeParamField(isGetter = true, keyPath = "images", primitiveClassType = String.class, required = true)
    List<String> getImages();

    @XBridgeParamField(isGetter = true, keyPath = "index", required = false)
    Number getIndex();

    @XBridgeParamField(isGetter = true, keyPath = "linkList", primitiveClassType = String.class, required = false)
    List<String> getLinkList();

    @XBridgeParamField(isGetter = true, keyPath = "logData", required = false)
    Map<String, Object> getLogData();

    @XBridgeParamField(isGetter = true, keyPath = "loop", required = false)
    Boolean getLoop();

    @XBridgeParamField(isGetter = true, keyPath = "openType", required = false)
    String getOpenType();

    @XBridgeParamField(isGetter = true, keyPath = "presentOverFullScreen", required = false)
    Boolean getPresentOverFullScreen();

    @XBridgeParamField(isGetter = true, keyPath = "showBackButton", required = false)
    Boolean getShowBackButton();

    @XBridgeParamField(isGetter = true, keyPath = "thumbImages", primitiveClassType = String.class, required = false)
    List<String> getThumbImages();
}
