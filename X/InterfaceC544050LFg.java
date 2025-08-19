package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0LFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC544050LFg extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "musicId", required = true)
    String getMusicId();

    @XBridgeParamField(isGetter = true, keyPath = "start", required = false)
    Number getStart();
}
