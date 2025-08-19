package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* renamed from: X.0cKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1012150cKw extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweType", required = false)
    Number getAweType();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_CONTENT, required = false)
    String getContent();

    @XBridgeParamField(isGetter = true, keyPath = "coverURL", required = false)
    String getCoverURL();

    @XBridgeParamField(isGetter = true, keyPath = "desc", required = false)
    String getDesc();

    @XBridgeParamField(isGetter = true, keyPath = "imExtra", required = false)
    Map<String, Object> getImExtra();

    @XBridgeParamField(isGetter = true, keyPath = "imageURL", required = false)
    String getImageURL();

    @XBridgeParamField(isGetter = true, keyPath = "linkURL", required = false)
    String getLinkURL();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = false)
    String getSchema();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();
}
