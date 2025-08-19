package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import java.util.List;

/* renamed from: X.16Wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20829816Wf extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "name", required = true)
    String getName();

    @XBridgeParamField(isGetter = true, keyPath = "page", required = true)
    String getPage();

    @XBridgeParamField(isGetter = true, keyPath = "strategy", primitiveClassType = String.class, required = true)
    List<String> getStrategy();
}
