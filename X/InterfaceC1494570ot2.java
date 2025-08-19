package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0ot2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1494570ot2 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "videoUrl", required = true)
    String getVideoUrl();

    @XBridgeParamField(isGetter = false, keyPath = "videoUrl", required = true)
    void setVideoUrl(String str);
}
