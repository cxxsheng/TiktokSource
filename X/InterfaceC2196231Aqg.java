package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.1Aqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public interface InterfaceC2196231Aqg extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "author", required = true)
    String getAuthor();

    @XBridgeParamField(isGetter = true, keyPath = "et_params", required = true)
    Map<String, Object> getEtParams();

    @XBridgeParamField(isGetter = true, keyPath = "gd_label", required = true)
    String getGdLabel();

    @XBridgeParamField(isGetter = true, keyPath = "hit_strategy", required = true)
    Number getHitStrategy();

    @XBridgeParamField(isGetter = true, keyPath = "luna_sid", required = true)
    String getLunaSid();

    @XBridgeParamField(isGetter = true, keyPath = "medium_cover_urls", primitiveClassType = String.class, required = true)
    List<String> getMediumCoverUrls();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    String getScene();

    @XBridgeParamField(isGetter = true, keyPath = "song_title", required = true)
    String getSongTitle();

    @XBridgeParamField(isGetter = true, keyPath = "zlink_id", required = true)
    String getZlinkId();
}
