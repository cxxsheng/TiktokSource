package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.0cR2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1015930cR2 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "normalParams", required = false)
    Map<String, Object> getNormalParams();

    @XBridgeParamField(isGetter = true, keyPath = "sourceParams", required = false)
    Map<String, Object> getSourceParams();
}
