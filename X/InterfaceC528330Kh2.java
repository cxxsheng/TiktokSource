package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0Kh2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC528330Kh2 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "videoID", required = true)
    String getVideoID();

    @XBridgeParamField(isGetter = false, keyPath = "videoID", required = true)
    void setVideoID(String str);
}
