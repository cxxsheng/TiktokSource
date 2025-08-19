package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.15tU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20705715tU extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "actionList", primitiveClassType = String.class, required = true)
    List<String> getActionList();

    @XBridgeParamField(isGetter = true, keyPath = "bcmChain", required = false)
    String getBcmChain();

    @XBridgeParamField(isGetter = true, keyPath = "beforeShareExtra", required = false)
    String getBeforeShareExtra();

    @XBridgeParamField(isGetter = true, keyPath = "beforeShareRequestParams", required = true)
    String getBeforeShareRequestParams();

    @XBridgeParamField(isGetter = true, keyPath = "channelList", primitiveClassType = String.class, required = true)
    List<String> getChannelList();

    @XBridgeParamField(isGetter = true, keyPath = "detailUrl", required = false)
    String getDetailUrl();

    @XBridgeParamField(isGetter = true, keyPath = "ecomShareTrackParams", required = true)
    String getEcomShareTrackParams();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "goToAppWithoutDialog", required = true)
    boolean getGoToAppWithoutDialog();

    @XBridgeParamField(isGetter = true, keyPath = "imCover", required = false)
    String getImCover();

    @XBridgeParamField(isGetter = true, keyPath = "imExtra", required = false)
    String getImExtra();

    @XBridgeParamField(isGetter = true, keyPath = "innerUrl", required = false)
    String getInnerUrl();

    @XBridgeParamField(isGetter = true, keyPath = "needBeforeShare", required = true)
    boolean getNeedBeforeShare();

    @XBridgeParamField(isGetter = true, keyPath = "needBeforeShareCache", required = false)
    Boolean getNeedBeforeShareCache();

    @XBridgeParamField(isGetter = true, keyPath = "objectId", required = true)
    String getObjectId();

    @XBridgeParamField(isGetter = true, keyPath = "panelType", required = true)
    String getPanelType();

    @XBridgeParamField(isGetter = true, keyPath = "qrExtra", required = true)
    String getQrExtra();

    @XBridgeParamField(isGetter = true, keyPath = "requestPage", required = true)
    Number getRequestPage();

    @XBridgeParamField(isGetter = true, keyPath = "shareScene", required = true)
    String getShareScene();

    @XBridgeParamField(isGetter = true, keyPath = "shareTemplate", required = false)
    String getShareTemplate();

    @XBridgeParamField(isGetter = true, keyPath = "shareUrl", required = false)
    String getShareUrl();

    @XBridgeParamField(isGetter = true, keyPath = "shoppingLynxQrJsonData", required = false)
    String getShoppingLynxQrJsonData();

    @XBridgeParamField(isGetter = true, keyPath = "shoppingLynxQrUrl", required = false)
    String getShoppingLynxQrUrl();

    @XBridgeParamField(isGetter = true, keyPath = "shoppingPosterJsonData", required = false)
    String getShoppingPosterJsonData();

    @XBridgeParamField(isGetter = true, keyPath = "shoppingPosterLynxUrl", required = false)
    String getShoppingPosterLynxUrl();

    @XBridgeParamField(isGetter = true, keyPath = "tokenExtra", required = true)
    String getTokenExtra();
}
