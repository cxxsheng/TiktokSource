package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0de0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1062410de0 extends XBaseResultModel {
    @XBridgeStringEnum(option = {"confirm", "mask"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "closeMethod", required = true)
    String getCloseMethod();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = true)
    Map<String, Object> getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "resultText", required = true)
    String getResultText();

    @XBridgeStringEnum(option = {"confirm", "mask"})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "closeMethod", required = true)
    void setCloseMethod(String str);

    @XBridgeParamField(isGetter = false, keyPath = MiPushMessage.KEY_EXTRA, required = true)
    void setExtra(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "resultText", required = true)
    void setResultText(String str);
}
