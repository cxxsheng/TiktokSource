package X;

import com.bytedance.ies.xbridge.annotation.DefaultType;
import com.bytedance.ies.xbridge.annotation.XBridgeDefaultValue;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0onj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1491280onj extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "extra_params", required = false)
    Map<String, Object> getExtraParams();

    @XBridgeParamField(isGetter = true, keyPath = "index", required = false)
    Number getIndex();

    @XBridgeParamField(isGetter = true, keyPath = "media_id", required = false)
    String getMediaId();

    @XBridgeParamField(isGetter = true, keyPath = "page_data", required = false)
    Map<String, Object> getPageData();

    @XBridgeParamField(isGetter = true, keyPath = "scene_type", required = true)
    Number getSceneType();

    @XBridgeParamField(isGetter = true, keyPath = "should_show_page_indicator", required = false)
    Boolean getShouldShowPageIndicator();

    @XBridgeParamField(isGetter = true, keyPath = "should_show_scroll_guide", required = false)
    Boolean getShouldShowScrollGuide();

    @XBridgeParamField(isGetter = true, keyPath = "track_data", required = false)
    Map<String, Object> getTrackData();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(stringValue = "0", type = DefaultType.STRING), isGetter = true, keyPath = "video_style", required = false)
    Number getVideoStyle();
}
