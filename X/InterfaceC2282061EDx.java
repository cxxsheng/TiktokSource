package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.1EDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2282061EDx extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "activityID", required = true)
    String getActivityID();

    @XBridgeParamField(isGetter = true, keyPath = "aspectRatio", required = true)
    Number getAspectRatio();

    @XBridgeParamField(isGetter = true, keyPath = "metaSongID", required = true)
    String getMetaSongID();

    @XBridgeParamField(isGetter = true, keyPath = "schemaUrl", required = true)
    String getSchemaUrl();

    @XBridgeParamField(isGetter = true, keyPath = "tagUrlDark", required = true)
    String getTagUrlDark();

    @XBridgeParamField(isGetter = true, keyPath = "tagUrlLight", required = true)
    String getTagUrlLight();

    @XBridgeParamField(isGetter = false, keyPath = "activityID", required = true)
    void setActivityID(String str);

    @XBridgeParamField(isGetter = false, keyPath = "aspectRatio", required = true)
    void setAspectRatio(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "metaSongID", required = true)
    void setMetaSongID(String str);

    @XBridgeParamField(isGetter = false, keyPath = "schemaUrl", required = true)
    void setSchemaUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "tagUrlDark", required = true)
    void setTagUrlDark(String str);

    @XBridgeParamField(isGetter = false, keyPath = "tagUrlLight", required = true)
    void setTagUrlLight(String str);
}
