package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KMR, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KMR extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "materials", nestedClassType = C0KMU.class, required = false)
    List<C0KMU> getMaterials();

    @XBridgeParamField(isGetter = true, keyPath = "needSave", required = true)
    Boolean getNeedSave();

    @XBridgeStringEnum(option = {"images", "shoot", "record"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "selectedTab", required = false)
    String getSelectedTab();

    @XBridgeParamField(isGetter = false, keyPath = "materials", nestedClassType = C0KMU.class, required = false)
    void setMaterials(List<? extends C0KMU> list);

    @XBridgeParamField(isGetter = false, keyPath = "needSave", required = true)
    void setNeedSave(Boolean bool);

    @XBridgeStringEnum(option = {"images", "shoot", "record"})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "selectedTab", required = false)
    void setSelectedTab(String str);
}
