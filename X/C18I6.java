package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.18I6, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18I6 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "coldLaunchTime", required = true)
    String getColdLaunchTime();

    @XBridgeParamField(isGetter = false, keyPath = "coldLaunchTime", required = true)
    void setColdLaunchTime(String str);
}
