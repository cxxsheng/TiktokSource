package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0dcz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1061780dcz extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "commentModel", required = false)
    Map<String, Object> getCommentModel();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    Map<String, Object> getExtra();

    @XBridgeParamField(isGetter = false, keyPath = "commentModel", required = false)
    void setCommentModel(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    void setExtra(Map<String, ? extends Object> map);
}
