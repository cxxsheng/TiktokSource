package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.1GRI, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1GRI extends XBaseResultModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0})
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "msg", required = true)
    String getMsg();

    @XBridgeParamField(isGetter = true, keyPath = "userInfo", nestedClassType = C1GRL.class, required = false)
    C1GRL getUserInfo();

    @XBridgeParamField(isGetter = true, keyPath = "isLogin", required = true)
    Boolean isLogin();

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0})
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "isLogin", required = true)
    void setLogin(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "msg", required = true)
    void setMsg(String str);

    @XBridgeParamField(isGetter = false, keyPath = "userInfo", nestedClassType = C1GRL.class, required = false)
    void setUserInfo(C1GRL c1grl);
}
