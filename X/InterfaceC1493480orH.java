package X;

import com.bytedance.ies.xbridge.annotation.DefaultType;
import com.bytedance.ies.xbridge.annotation.XBridgeDefaultValue;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0orH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1493480orH extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enterMethod", required = true)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "poiBundleKey", required = true)
    String getPoiBundleKey();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = false, type = DefaultType.BOOL), isGetter = true, keyPath = "shootReward", required = false)
    boolean getShootReward();
}
