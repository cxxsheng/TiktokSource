package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.16M0, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16M0 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "goodsDetailExtraInfo", required = true)
    Map<String, Object> getGoodsDetailExtraInfo();

    @XBridgeParamField(isGetter = true, keyPath = "originQueries", required = true)
    Map<String, Object> getOriginQueries();

    @XBridgeParamField(isGetter = true, keyPath = "originSessionInfo", required = true)
    Map<String, Object> getOriginSessionInfo();

    @XBridgeParamField(isGetter = true, keyPath = "sessionChangeHistory", required = true)
    Map<String, Object> getSessionChangeHistory();

    @XBridgeParamField(isGetter = false, keyPath = "goodsDetailExtraInfo", required = true)
    void setGoodsDetailExtraInfo(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "originQueries", required = true)
    void setOriginQueries(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "originSessionInfo", required = true)
    void setOriginSessionInfo(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "sessionChangeHistory", required = true)
    void setSessionChangeHistory(Map<String, ? extends Object> map);
}
