package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0cUs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1018310cUs extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "currentSelect", required = false)
    Number getCurrentSelect();

    @XBridgeParamField(isGetter = true, keyPath = "list", primitiveClassType = String.class, required = true)
    List<String> getList();

    @XBridgeParamField(isGetter = true, keyPath = "multiSelect", primitiveClassType = Number.class, required = false)
    List<Number> getMultiSelect();

    @XBridgeParamField(isGetter = true, keyPath = "sheetType", required = false)
    Number getSheetType();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();
}
