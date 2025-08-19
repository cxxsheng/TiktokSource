package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0otp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1495060otp extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "count", required = false)
    Number getCount();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "keyword", required = true)
    String getKeyword();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    Number getType();
}
