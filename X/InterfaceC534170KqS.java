package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC534170KqS extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cache_key", required = true)
    String getCacheKey();

    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "file_type", required = true)
    Number getFileType();

    @XBridgeParamField(isGetter = true, keyPath = "shoot_way", required = true)
    String getShootWay();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();
}
