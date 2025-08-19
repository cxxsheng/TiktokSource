package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.16BR, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16BR extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme_id", required = false)
    String getAwemeId();

    @XBridgeParamField(isGetter = true, keyPath = "aweme_list", required = false)
    String getAwemeList();

    @XBridgeIntEnum(option = {0, 1})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "disable_like_item", required = false)
    Number getDisableLikeItem();

    @XBridgeIntEnum(option = {0, 1})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "disable_slider_poi_detail", required = false)
    Number getDisableSliderPoiDetail();

    @XBridgeParamField(isGetter = true, keyPath = "extra_params", required = false)
    Object getExtraParams();

    @XBridgeParamField(isGetter = true, keyPath = "index", required = false)
    Number getIndex();

    @XBridgeParamField(isGetter = true, keyPath = "initial_count", required = false)
    Number getInitialCount();

    @XBridgeParamField(isGetter = true, keyPath = "initial_cursor", required = false)
    Number getInitialCursor();

    @XBridgeParamField(isGetter = true, keyPath = "initial_time", required = false)
    Number getInitialTime();

    @XBridgeParamField(isGetter = true, keyPath = "page_count", required = false)
    Number getPageCount();

    @XBridgeParamField(isGetter = true, keyPath = "poi_feed_track_params_config", required = false)
    String getPoiFeedTrackParams();

    @XBridgeParamField(isGetter = true, keyPath = "poi_id", required = false)
    String getPoiId();

    @XBridgeParamField(isGetter = true, keyPath = "poi_info", required = false)
    String getPoiInfo();

    @XBridgeParamField(isGetter = true, keyPath = "react_id", required = false)
    String getReactId();

    @XBridgeParamField(isGetter = true, keyPath = "scene_type", required = false)
    Number getSceneType();

    @XBridgeParamField(isGetter = true, keyPath = "session_id", required = false)
    String getSessionId();

    @XBridgeParamField(isGetter = true, keyPath = "tracker_data", required = false)
    Object getTrackerData();

    @XBridgeParamField(isGetter = true, keyPath = "video_count", required = false)
    Number getVideoCount();

    @XBridgeParamField(isGetter = true, keyPath = "video_style", required = false)
    Number getVideoStyle();
}
