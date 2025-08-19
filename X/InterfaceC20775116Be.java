package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.16Be, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20775116Be extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "localLifeFeatures", required = false)
    Map<String, Object> getLocalLifeFeatures();

    @XBridgeParamField(isGetter = true, keyPath = "solariaFeatures", required = false)
    Map<String, Object> getSolariaFeatures();

    @XBridgeParamField(isGetter = true, keyPath = "staticFeatures", required = false)
    Map<String, Object> getStaticFeatures();

    @XBridgeParamField(isGetter = false, keyPath = "localLifeFeatures", required = false)
    void setLocalLifeFeatures(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "solariaFeatures", required = false)
    void setSolariaFeatures(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "staticFeatures", required = false)
    void setStaticFeatures(Map<String, ? extends Object> map);
}
