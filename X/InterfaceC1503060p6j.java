package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.0p6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1503060p6j extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "file", required = true)
    String getFile();

    @XBridgeParamField(isGetter = true, keyPath = "function", required = true)
    String getFunction();

    @XBridgeParamField(isGetter = true, keyPath = "line", required = true)
    Number getLine();
}
