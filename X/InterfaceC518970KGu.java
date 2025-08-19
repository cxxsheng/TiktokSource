package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC518970KGu extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeId", required = true)
    String getAwemeId();

    @XBridgeParamField(isGetter = true, keyPath = "lastModifiedTime", required = true)
    Number getLastModifiedTime();

    @XBridgeParamField(isGetter = true, keyPath = "playProgress", required = true)
    Number getPlayProgress();

    @XBridgeParamField(isGetter = false, keyPath = "awemeId", required = true)
    void setAwemeId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "lastModifiedTime", required = true)
    void setLastModifiedTime(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "playProgress", required = true)
    void setPlayProgress(Number number);
}
