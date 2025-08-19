package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0K5R, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K5R extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "errorCode", required = false)
    Number getErrorCode();

    @XBridgeParamField(isGetter = true, keyPath = "errorMsg", required = false)
    String getErrorMsg();

    @XBridgeParamField(isGetter = true, keyPath = "musicId", required = false)
    String getMusicId();

    @XBridgeParamField(isGetter = true, keyPath = "respInstances", nestedClassType = C0K5X.class, required = false)
    List<C0K5X> getRespInstances();

    @XBridgeParamField(isGetter = false, keyPath = "errorCode", required = false)
    void setErrorCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "errorMsg", required = false)
    void setErrorMsg(String str);

    @XBridgeParamField(isGetter = false, keyPath = "musicId", required = false)
    void setMusicId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "respInstances", nestedClassType = C0K5X.class, required = false)
    void setRespInstances(List<? extends C0K5X> list);
}
