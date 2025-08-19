package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.0KIX, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KIX extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "coreTrackParams", required = false)
    Map<String, Object> getCoreTrackParams();

    @XBridgeParamField(isGetter = true, keyPath = "initialScene", required = true)
    Number getInitialScene();

    @XBridgeParamField(isGetter = true, keyPath = "needCoverBase64", required = false)
    Boolean getNeedCoverBase64();

    @XBridgeParamField(isGetter = true, keyPath = "needExifInfo", required = false)
    Boolean getNeedExifInfo();

    @XBridgeParamField(isGetter = true, keyPath = "reactId", required = true)
    String getReactId();

    @XBridgeParamField(isGetter = true, keyPath = "shootWay", required = true)
    String getShootWay();
}
