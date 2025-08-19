package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0ddj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1062240ddj extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme", required = true)
    Map<String, Object> getAweme();

    @XBridgeParamField(isGetter = true, keyPath = UGCMonitor.EVENT_COMMENT, required = true)
    Map<String, Object> getComment();

    @XBridgeParamField(isGetter = true, keyPath = "enterMethod", required = true)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = true)
    Map<String, Object> getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "forceOpenReply", required = true)
    boolean getForceOpenReply();

    @XBridgeParamField(isGetter = true, keyPath = "previousPage", required = true)
    String getPreviousPage();
}
