package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KKS, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KKS extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "autoPlay", required = false)
    Boolean getAutoPlay();

    @XBridgeParamField(isGetter = true, keyPath = "buttonTitle", required = false)
    String getButtonTitle();

    @XBridgeParamField(isGetter = true, keyPath = "hideEditToolbar", required = false)
    Boolean getHideEditToolbar();

    @XBridgeParamField(isGetter = true, keyPath = "instances", nestedClassType = C0KKT.class, required = true)
    List<C0KKT> getInstances();

    @XBridgeParamField(isGetter = true, keyPath = "logParams", required = false)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = true, keyPath = "music", nestedClassType = C0KKV.class, required = false)
    C0KKV getMusic();

    @XBridgeParamField(isGetter = true, keyPath = "track", nestedClassType = C0KKQ.class, required = true)
    C0KKQ getTrack();
}
