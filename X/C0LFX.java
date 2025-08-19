package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;

/* renamed from: X.0LFX, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0LFX extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "musicId", required = false)
    String getMusicId();

    @XBridgeParamField(isGetter = true, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, primitiveClassType = String.class, required = false)
    List<String> getPath();

    @XBridgeParamField(isGetter = true, keyPath = "text", required = false)
    String getText();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    Number getType();

    @XBridgeParamField(isGetter = true, keyPath = "videoId", required = false)
    String getVideoId();
}
