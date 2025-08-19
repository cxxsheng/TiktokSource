package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KKD, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KKD extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "bottomNextTitle", required = false)
    String getBottomNextTitle();

    @XBridgeParamField(isGetter = true, keyPath = "editMode", nestedClassType = C0KJU.class, required = false)
    C0KJU getEditMode();

    @XBridgeParamField(isGetter = true, keyPath = "selectControl", nestedClassType = InterfaceC519550KJa.class, required = false)
    InterfaceC519550KJa getSelectControl();

    @XBridgeParamField(isGetter = true, keyPath = "selectState", required = false)
    Number getSelectState();

    @XBridgeParamField(isGetter = true, keyPath = "supportLivePhoto", required = false)
    Boolean getSupportLivePhoto();
}
