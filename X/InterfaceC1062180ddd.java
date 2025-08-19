package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.List;

/* renamed from: X.0ddd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1062180ddd extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "defaultImageList", primitiveClassType = String.class, required = false)
    List<String> getDefaultImageList();

    @XBridgeParamField(isGetter = true, keyPath = "needForcedShowKeyboard", required = false)
    Boolean getNeedForcedShowKeyboard();
}
