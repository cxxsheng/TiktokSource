package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.01rj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC508401rj extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "anchor_index", required = false)
    Number getAnchorIndex();

    @XBridgeParamField(isGetter = true, keyPath = "anchor_tag", required = false)
    String getAnchorTag();
}
