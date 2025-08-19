package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.01sN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC512401sN extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "biz_type", required = false)
    String getBizType();

    @XBridgeParamField(isGetter = true, keyPath = "channel", required = false)
    String getChannel();

    @XBridgeParamField(isGetter = true, keyPath = "entrance", required = false)
    String getEntrance();

    @XBridgeParamField(isGetter = true, keyPath = "intelligent_task_id", required = false)
    String getIntelligentTaskId();

    @XBridgeParamField(isGetter = true, keyPath = "session_id", required = true)
    Number getSessionId();

    @XBridgeParamField(isGetter = true, keyPath = "sub_biz_type", required = false)
    String getSubBizType();

    @XBridgeParamField(isGetter = true, keyPath = "task_id", required = false)
    String getTaskId();
}
