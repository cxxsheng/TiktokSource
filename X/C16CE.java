package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.16CE, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16CE extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "code", required = true)
    String getCode();

    @XBridgeParamField(isGetter = true, keyPath = "name", required = true)
    String getName();
}
