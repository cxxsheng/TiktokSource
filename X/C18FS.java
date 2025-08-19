package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.18FS, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18FS extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "refer", required = true)
    String getRefer();

    @XBridgeParamField(isGetter = true, keyPath = "tag", required = true)
    String getTag();
}
