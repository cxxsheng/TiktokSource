package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.18O7, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18O7 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "initial_index", required = false)
    Number getInitialIndex();

    @XBridgeParamField(isGetter = true, keyPath = "media", required = false)
    Map<String, Object> getMedia();

    @XBridgeIntEnum(option = {0, 1, 2})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "music_type", required = false)
    Number getMusicType();

    @XBridgeParamField(isGetter = true, keyPath = "music_extra", required = false)
    Map<String, Object> getMusic_extra();

    @XBridgeParamField(isGetter = true, keyPath = "music_id", required = false)
    String getMusic_id();

    @XBridgeParamField(isGetter = true, keyPath = "open_with_music_id", required = false)
    String getOpenWithMusicId();

    @XBridgeParamField(isGetter = true, keyPath = "playlist_id", required = false)
    String getPlaylistId();

    @XBridgeParamField(isGetter = true, keyPath = "playlist_media", required = false)
    List<Object> getPlaylistMedia();
}
