package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0KLW, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KLW extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "urlList", nestedClassType = C0KLS.class, required = true)
    List<C0KLS> getUrlList();
}
