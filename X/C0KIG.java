package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KIG, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KIG extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "assetId", required = false)
    String getAssetId();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "fileType", required = false)
    @XBridgeIntEnum(option = {1, 2})
    Number getFileType();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = false)
    String getUrl();
}
