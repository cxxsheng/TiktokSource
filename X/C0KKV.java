package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KKV, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KKV extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "musicId", required = false)
    String getMusicId();

    @XBridgeParamField(isGetter = true, keyPath = "showComponent", required = false)
    Boolean getShowComponent();
}
