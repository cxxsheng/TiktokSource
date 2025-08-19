package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0h1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1192440h1j extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "episodeID", required = true)
    String getEpisodeID();

    @XBridgeParamField(isGetter = true, keyPath = "highlights", required = true)
    List<Object> getHighlights();

    @XBridgeParamField(isGetter = true, keyPath = "index", required = true)
    Number getIndex();

    @XBridgeParamField(isGetter = true, keyPath = "logExtra", required = true)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "roomID", required = true)
    String getRoomID();

    @XBridgeParamField(isGetter = true, keyPath = "sessionid", required = true)
    String getSessionid();
}
