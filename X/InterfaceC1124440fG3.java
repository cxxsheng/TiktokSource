package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.0fG3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1124440fG3 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "hashString", required = false)
    String getHashString();

    @XBridgeParamField(isGetter = true, keyPath = "height", required = true)
    Number getHeight();

    @XBridgeParamField(isGetter = true, keyPath = "imageType", required = true)
    String getImageType();

    @XBridgeParamField(isGetter = true, keyPath = "uri", required = true)
    String getUri();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();

    @XBridgeParamField(isGetter = true, keyPath = "width", required = true)
    Number getWidth();
}
