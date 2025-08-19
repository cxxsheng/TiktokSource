package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0K6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516290K6m extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "maxCount", required = false)
    Number getMaxCount();

    @XBridgeParamField(isGetter = true, keyPath = "maxPhotoCount", required = false)
    Number getMaxPhotoCount();

    @XBridgeParamField(isGetter = true, keyPath = "supportAlbum", required = true)
    boolean getSupportAlbum();
}
