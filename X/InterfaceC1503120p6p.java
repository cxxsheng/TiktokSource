package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0p6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1503120p6p extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "file", required = true)
    String getFile();

    @XBridgeParamField(isGetter = true, keyPath = "function", required = true)
    String getFunction();

    @XBridgeParamField(isGetter = true, keyPath = "line", required = true)
    Number getLine();
}
