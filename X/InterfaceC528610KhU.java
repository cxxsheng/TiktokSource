package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KhU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC528610KhU extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "convId", required = true)
    String getConvId();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "enterFrom", required = true)
    @XBridgeStringEnum(option = {"widget", "achievePage"})
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "stage", required = true)
    String getStage();

    @XBridgeIntEnum(option = {-1, 0, 1, 2})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "success", required = true)
    Number getSuccess();
}
