package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.List;

/* renamed from: X.0dd0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1061790dd0 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "lynxData", required = false)
    String getLynxData();

    @XBridgeParamField(isGetter = true, keyPath = "lynxSchema", required = false)
    String getLynxSchema();

    @XBridgeParamField(isGetter = true, keyPath = "media", nestedClassType = InterfaceC1061840dd5.class, required = false)
    List<InterfaceC1061840dd5> getMedia();
}
