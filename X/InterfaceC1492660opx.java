package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0opx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1492660opx extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "userInfoDict", required = true)
    Map<String, Object> getUserInfoDict();

    @XBridgeParamField(isGetter = false, keyPath = "userInfoDict", required = true)
    void setUserInfoDict(Map<String, ? extends Object> map);
}
