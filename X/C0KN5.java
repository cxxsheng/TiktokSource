package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KN5, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KN5 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "poiDrafts", required = false)
    String getPoiDrafts();

    @XBridgeParamField(isGetter = false, keyPath = "poiDrafts", required = false)
    void setPoiDrafts(String str);
}
