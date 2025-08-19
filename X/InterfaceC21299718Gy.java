package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.18Gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21299718Gy extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "coverUri", required = false)
    String getCoverUri();

    @XBridgeParamField(isGetter = true, keyPath = "metaInfo", required = false)
    Map<String, Object> getMetaInfo();

    @XBridgeParamField(isGetter = true, keyPath = "vid", required = false)
    String getVid();

    @XBridgeParamField(isGetter = false, keyPath = "coverUri", required = false)
    void setCoverUri(String str);

    @XBridgeParamField(isGetter = false, keyPath = "metaInfo", required = false)
    void setMetaInfo(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "vid", required = false)
    void setVid(String str);
}
