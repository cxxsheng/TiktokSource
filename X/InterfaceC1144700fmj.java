package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fmj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1144700fmj extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "log_id", required = false)
    String getLogId();

    @XBridgeParamField(isGetter = true, keyPath = "pitaya_trace_id", required = false)
    String getPitayaTraceId();

    @XBridgeParamField(isGetter = true, keyPath = "is_pitaya_pull", required = false)
    String isPitayaPull();

    @XBridgeParamField(isGetter = false, keyPath = "log_id", required = false)
    void setLogId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "is_pitaya_pull", required = false)
    void setPitayaPull(String str);

    @XBridgeParamField(isGetter = false, keyPath = "pitaya_trace_id", required = false)
    void setPitayaTraceId(String str);
}
