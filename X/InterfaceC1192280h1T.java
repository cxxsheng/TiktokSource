package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0h1T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1192280h1T extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "downloadInfo", required = true)
    Map<String, Object> getDownloadInfo();
}
