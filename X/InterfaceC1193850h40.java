package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0h40, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1193850h40 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "businessParams", required = false)
    Map<String, Object> getBusinessParams();

    @XBridgeParamField(isGetter = true, keyPath = "commentInfo", required = true)
    Map<String, Object> getCommentInfo();

    @XBridgeParamField(isGetter = true, keyPath = "logExtra", required = false)
    Map<String, Object> getLogExtra();
}
