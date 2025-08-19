package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0oug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1495590oug extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeId", required = true)
    String getAwemeId();

    @XBridgeParamField(isGetter = true, keyPath = "clearUserInput", required = false)
    Boolean getClearUserInput();

    @XBridgeParamField(isGetter = true, keyPath = "hint", required = false)
    String getHint();

    @XBridgeParamField(isGetter = true, keyPath = "replyId", required = false)
    String getReplyId();

    @XBridgeParamField(isGetter = true, keyPath = "strategy", required = false)
    String getStrategy();
}
