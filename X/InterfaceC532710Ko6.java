package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0Ko6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC532710Ko6 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "extractTime", required = true)
    Number getExtractTime();

    @XBridgeParamField(isGetter = true, keyPath = "videoPath", required = true)
    String getVideoPath();
}
