package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.01u1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC522601u1 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "eventType", required = true)
    String getEventType();

    @XBridgeParamField(isGetter = true, keyPath = "feedbackId", required = false)
    String getFeedbackId();

    @XBridgeParamField(isGetter = true, keyPath = "mediaFiles", nestedClassType = InterfaceC522701u2.class, required = false)
    List<InterfaceC522701u2> getMediaFiles();

    @XBridgeParamField(isGetter = true, keyPath = "postId", required = false)
    String getPostId();
}
