package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516220K6f extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversation_short_id", required = true)
    String getConversationShortId();

    @XBridgeParamField(isGetter = true, keyPath = "ext", required = false)
    String getExt();

    @XBridgeParamField(isGetter = true, keyPath = "team_id", required = true)
    String getTeamId();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    String getType();
}
