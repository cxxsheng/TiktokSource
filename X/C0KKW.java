package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KKW, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KKW extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "fileType", required = true)
    Number getFileType();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();

    @XBridgeParamField(isGetter = true, keyPath = "isLocal", required = true)
    boolean isLocal();
}
