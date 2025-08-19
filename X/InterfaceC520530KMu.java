package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520530KMu extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "editPageToast", required = false)
    String getEditPageToast();

    @XBridgeParamField(isGetter = true, keyPath = "hideEditToolbar", required = false)
    Boolean getHideEditToolbar();

    @XBridgeParamField(isGetter = true, keyPath = "logParams", required = true)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = true, keyPath = "useOpenCreation", required = false)
    Boolean getUseOpenCreation();

    @XBridgeParamField(isGetter = true, keyPath = "isSelectCard", required = false)
    Boolean isSelectCard();

    @XBridgeParamField(isGetter = true, keyPath = "isUseImageEdit", required = false)
    Boolean isUseImageEdit();
}
