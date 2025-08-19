package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.15uY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20712315uY extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awe_type", required = false)
    String getAweType();

    @XBridgeParamField(isGetter = true, keyPath = "command_share_params", required = true)
    Map<String, Object> getCommandShareParams();

    @XBridgeParamField(isGetter = true, keyPath = "desc", required = true)
    String getDesc();

    @XBridgeParamField(isGetter = true, keyPath = "extra_data", required = false)
    Map<String, Object> getExtraData();

    @XBridgeParamField(isGetter = true, keyPath = "im_extra", required = true)
    Map<String, Object> getImExtra();

    @XBridgeParamField(isGetter = true, keyPath = "image", required = true)
    String getImage();

    @XBridgeParamField(isGetter = true, keyPath = "innerUrl", required = true)
    String getInnerUrl();

    @XBridgeParamField(isGetter = true, keyPath = "qrcode_share_info", required = true)
    Map<String, Object> getQrcodeShareInfo();

    @XBridgeParamField(isGetter = true, keyPath = "report_url", required = false)
    String getReportUrl();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = true)
    String getTitle();

    @XBridgeParamField(isGetter = true, keyPath = "trace_session_id", required = true)
    String getTraceSessionId();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();
}
