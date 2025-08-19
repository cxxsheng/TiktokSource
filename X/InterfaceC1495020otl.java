package X;

import com.bytedance.ies.xbridge.annotation.DefaultType;
import com.bytedance.ies.xbridge.annotation.XBridgeDefaultValue;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0otl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1495020otl extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "blockGroupList", primitiveClassType = Number.class, required = false)
    List<Number> getBlockGroupList();

    @XBridgeParamField(isGetter = true, keyPath = "count", required = false)
    Number getCount();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(stringValue = "0", type = DefaultType.STRING), isGetter = true, keyPath = "dataType", required = false)
    Number getDataType();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "groupCategory", primitiveClassType = Number.class, required = false)
    List<Number> getGroupCategory();

    @XBridgeParamField(isGetter = true, keyPath = "groupMinCount", required = false)
    Number getGroupMinCount();

    @XBridgeParamField(isGetter = true, keyPath = "sceneType", required = false)
    String getSceneType();
}
