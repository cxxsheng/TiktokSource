package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0VbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC805060VbJ extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "accessToken", required = false)
    String getAccessToken();

    @XBridgeParamField(isGetter = true, keyPath = "accessTokenSecret", required = false)
    String getAccessTokenSecret();

    @XBridgeParamField(isGetter = true, keyPath = "code", required = false)
    String getCode();

    @XBridgeParamField(isGetter = true, keyPath = "errorCode", required = false)
    Number getErrorCode();

    @XBridgeParamField(isGetter = true, keyPath = "expiresIn", required = false)
    String getExpiresIn();

    @XBridgeParamField(isGetter = true, keyPath = "openId", required = false)
    String getOpenId();

    @XBridgeParamField(isGetter = true, keyPath = "platform", required = false)
    String getPlatform();

    @XBridgeParamField(isGetter = true, keyPath = "platformAppId", required = false)
    String getPlatformAppId();

    @XBridgeParamField(isGetter = true, keyPath = "rawData", required = false)
    String getRawData();

    @XBridgeParamField(isGetter = false, keyPath = "accessToken", required = false)
    void setAccessToken(String str);

    @XBridgeParamField(isGetter = false, keyPath = "accessTokenSecret", required = false)
    void setAccessTokenSecret(String str);

    @XBridgeParamField(isGetter = false, keyPath = "code", required = false)
    void setCode(String str);

    @XBridgeParamField(isGetter = false, keyPath = "errorCode", required = false)
    void setErrorCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "expiresIn", required = false)
    void setExpiresIn(String str);

    @XBridgeParamField(isGetter = false, keyPath = "openId", required = false)
    void setOpenId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "platform", required = false)
    void setPlatform(String str);

    @XBridgeParamField(isGetter = false, keyPath = "platformAppId", required = false)
    void setPlatformAppId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "rawData", required = false)
    void setRawData(String str);
}
