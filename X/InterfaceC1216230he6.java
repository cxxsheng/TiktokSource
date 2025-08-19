package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0he6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1216230he6 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "playback_time", required = false)
    Number getPlayback_time();

    @XBridgeParamField(isGetter = false, keyPath = "playback_time", required = false)
    void setPlayback_time(Number number);
}
