package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0p92, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1504490p92 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "videoInfo", nestedClassType = InterfaceC1504520p95.class, required = true)
    InterfaceC1504520p95 getVideoInfo();

    @XBridgeParamField(isGetter = false, keyPath = "videoInfo", nestedClassType = InterfaceC1504520p95.class, required = true)
    void setVideoInfo(InterfaceC1504520p95 interfaceC1504520p95);
}
