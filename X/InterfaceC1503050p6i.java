package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0p6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1503050p6i extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "codePosition", nestedClassType = InterfaceC1503060p6j.class, required = true)
    InterfaceC1503060p6j getCodePosition();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "level", required = true)
    @XBridgeStringEnum(option = {"debug", "error", "info", "verbose", "warn"})
    String getLevel();

    @XBridgeParamField(isGetter = true, keyPath = "message", required = true)
    String getMessage();

    @XBridgeParamField(isGetter = true, keyPath = "tag", required = true)
    String getTag();
}
