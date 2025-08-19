package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0hhj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1218480hhj extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "animation", required = false)
    Boolean getAnimation();

    @XBridgeParamField(isGetter = true, keyPath = "fromFoldId", required = true)
    String getFromFoldId();

    @XBridgeParamField(isGetter = true, keyPath = "scrollToTop", required = false)
    Boolean getScrollToTop();

    @XBridgeParamField(isGetter = true, keyPath = "searchId", required = true)
    String getSearchId();

    @XBridgeParamField(isGetter = true, keyPath = "toFoldId", required = true)
    String getToFoldId();
}
