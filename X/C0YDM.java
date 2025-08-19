package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0YDM, reason: invalid class name */
/* loaded from: classes15.dex */
public interface C0YDM extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme_index", required = false)
    Number getAwemeIndex();

    @XBridgeParamField(isGetter = true, keyPath = "block_innerdata_callback", required = false)
    Boolean getBlockInnerdataCallback();

    @XBridgeParamField(isGetter = true, keyPath = "card_rank", required = false)
    Number getCardRank();

    @XBridgeParamField(isGetter = true, keyPath = "combinate_card_feed", required = false)
    Boolean getCombinateCardFeed();

    @XBridgeParamField(isGetter = true, keyPath = "extra_params", required = false)
    Map<String, Object> getExtraParams();

    @XBridgeParamField(isGetter = true, keyPath = "id_list", primitiveClassType = Number.class, required = false)
    List<Number> getIdList();

    @XBridgeParamField(isGetter = true, keyPath = "load_more_info", required = false)
    Object getLoadMoreInfo();

    @XBridgeParamField(isGetter = true, keyPath = "load_search_result", required = false)
    Number getLoadSearchResult();

    @XBridgeParamField(isGetter = true, keyPath = "loadmore", required = false)
    Boolean getLoadmore();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "mix_id", required = false)
    String getMixId();

    @XBridgeParamField(isGetter = true, keyPath = "page_feed", required = false)
    Boolean getPageFeed();

    @XBridgeParamField(isGetter = true, keyPath = "router_params", required = false)
    Map<String, Object> getRouterParams();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = Scene.SCENE_SERVICE, required = false)
    @XBridgeStringEnum(option = {"discuss", "ecom_live", "ecom_photo", "experience", "general", "general_scan", "goods", "hashtag", "live", "long_video", "music", "new_product", "poi", "search_inner_rerank", MiPushMessage.KEY_TOPIC, "user", UGCMonitor.TYPE_VIDEO})
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "sessionid", required = false)
    String getSessionid();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "type", required = false)
    @XBridgeStringEnum(option = {"ad_mix", "avatar", "commentary_replay", "ecom_live", "ecom_photo", "general", "goods", "hotspot", "long_video", "mix", "new_product", UGCMonitor.TYPE_PHOTO, "playlet", "poi_food", "prop", "replay", MiPushMessage.KEY_TOPIC, "vs"})
    String getType();

    @XBridgeParamField(isGetter = true, keyPath = "is_unshare_player_manager", required = false)
    Boolean isUnsharePlayerManager();
}
