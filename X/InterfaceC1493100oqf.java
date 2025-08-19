package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0oqf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493100oqf extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "btmInfo", required = true)
    Map<String, Object> getBtmInfo();

    @XBridgeParamField(isGetter = false, keyPath = "btmInfo", required = true)
    void setBtmInfo(Map<String, ? extends Object> map);
}
