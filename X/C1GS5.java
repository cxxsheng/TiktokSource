package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.1GS5, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1GS5 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "action", required = true)
    Number getAction();

    @XBridgeParamField(isGetter = true, keyPath = "authorID", required = true)
    String getAuthorID();

    @XBridgeParamField(isGetter = true, keyPath = "canUpdateNotification", required = true)
    boolean getCanUpdateNotification();

    @XBridgeParamField(isGetter = true, keyPath = "coverURLModel", required = true)
    Map<String, Object> getCoverURLModel();

    @XBridgeParamField(isGetter = true, keyPath = "coverUrl", required = true)
    String getCoverUrl();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enterMethod", required = true)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "favoriteToastShow", required = true)
    boolean getFavoriteToastShow();

    @XBridgeParamField(isGetter = true, keyPath = "hasCollectsFolder", required = true)
    boolean getHasCollectsFolder();

    @XBridgeParamField(isGetter = true, keyPath = "hidden_notice_view", required = true)
    boolean getHiddenNoticeView();

    @XBridgeParamField(isGetter = true, keyPath = "itemID", required = true)
    String getItemID();

    @XBridgeParamField(isGetter = true, keyPath = "mustShowFavoriteToast", required = true)
    boolean getMustShowFavoriteToast();

    @XBridgeParamField(isGetter = true, keyPath = "need_present_long_press_guide", required = true)
    boolean getNeedPresentLongPressGuide();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    Number getType();

    @XBridgeParamField(isGetter = true, keyPath = "videoTime", required = true)
    Number getVideoTime();

    @XBridgeParamField(isGetter = true, keyPath = "is_recommend_collection", required = true)
    boolean isRecommendCollection();
}
