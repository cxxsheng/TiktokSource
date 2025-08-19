package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520680KNj extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "assetId", required = true)
    String getAssetId();

    @XBridgeParamField(isGetter = true, keyPath = "enableCompress", required = false)
    Number getEnableCompress();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "fileType", required = true)
    @XBridgeIntEnum(option = {1, 2})
    Number getFileType();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();
}
