package X;

import com.bytedance.ies.xbridge.annotation.DefaultType;
import com.bytedance.ies.xbridge.annotation.XBridgeDefaultValue;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0ott, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1495100ott extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeIdList", primitiveClassType = String.class, required = false)
    List<String> getAwemeIdList();

    @XBridgeParamField(isGetter = true, keyPath = "containerID", required = true)
    String getContainerID();

    @XBridgeParamField(isGetter = true, keyPath = "currentAwemeId", required = true)
    String getCurrentAwemeId();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(stringValue = "default", type = DefaultType.STRING), isGetter = true, keyPath = "domain", required = false)
    String getDomain();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "extraLog", required = false)
    Map<String, Object> getExtraLog();

    @XBridgeParamField(isGetter = true, keyPath = "extraParam", required = false)
    Map<String, Object> getExtraParam();

    @XBridgeParamField(isGetter = true, keyPath = "serverInnerJumpParams", required = false)
    String getServerInnerJumpParams();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "type", required = true)
    @XBridgeStringEnum(option = {"video_list", "single_video"})
    String getType();
}
