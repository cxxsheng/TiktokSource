package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0fH6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1125090fH6 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "characterValues", required = true)
    Map<String, Object> getCharacterValues();

    @XBridgeParamField(isGetter = false, keyPath = "characterValues", required = true)
    void setCharacterValues(Map<String, ? extends Object> map);
}
