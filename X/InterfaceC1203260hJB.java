package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0hJB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1203260hJB extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "inputPlaceholder", required = true)
    String getInputPlaceholder();

    @XBridgeParamField(isGetter = true, keyPath = "queryTemplate", required = true)
    String getQueryTemplate();

    @XBridgeParamField(isGetter = true, keyPath = "requirementList", nestedClassType = InterfaceC1203270hJC.class, required = true)
    List<InterfaceC1203270hJC> getRequirementList();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = true)
    String getTitle();

    @XBridgeParamField(isGetter = true, keyPath = "isDefault", required = true)
    boolean isDefault();
}
