package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fCW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1122250fCW extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "item_id", required = true)
    String getItemId();

    @XBridgeParamField(isGetter = true, keyPath = "task_id", required = true)
    String getTaskId();

    @XBridgeParamField(isGetter = true, keyPath = "token", required = true)
    String getToken();

    @XBridgeParamField(isGetter = true, keyPath = "ug_id", required = true)
    String getUgId();
}
