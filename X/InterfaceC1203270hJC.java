package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0hJC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1203270hJC extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "detailList", nestedClassType = InterfaceC1203290hJE.class, required = true)
    List<InterfaceC1203290hJE> getDetailList();

    @XBridgeParamField(isGetter = true, keyPath = "queryTemplate", required = true)
    String getQueryTemplate();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = true)
    String getTitle();
}
