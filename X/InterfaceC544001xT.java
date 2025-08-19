package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.01xT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC544001xT extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme", required = true)
    String getAweme();

    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enter_method", required = true)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    Map<String, Object> getExtra();
}
