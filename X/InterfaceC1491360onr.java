package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0onr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1491360onr extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "moreOptions", required = true)
    String getMoreOptions();

    @XBridgeParamField(isGetter = false, keyPath = "moreOptions", required = true)
    void setMoreOptions(String str);
}
