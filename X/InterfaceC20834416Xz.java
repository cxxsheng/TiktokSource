package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeResultModel
/* renamed from: X.16Xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20834416Xz extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "autoASR", required = false)
    String getAutoASR();

    @XBridgeParamField(isGetter = true, keyPath = "customVideoURI", required = false)
    String getCustomVideoURI();

    @XBridgeParamField(isGetter = true, keyPath = "defaultVideoURI", required = false)
    String getDefaultVideoURI();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();

    @XBridgeParamField(isGetter = true, keyPath = "isImageAlbumStyle", required = false)
    Number isImageAlbumStyle();

    @XBridgeParamField(isGetter = false, keyPath = "autoASR", required = false)
    void setAutoASR(String str);

    @XBridgeParamField(isGetter = false, keyPath = "customVideoURI", required = false)
    void setCustomVideoURI(String str);

    @XBridgeParamField(isGetter = false, keyPath = "defaultVideoURI", required = false)
    void setDefaultVideoURI(String str);

    @XBridgeParamField(isGetter = false, keyPath = "isImageAlbumStyle", required = false)
    void setImageAlbumStyle(Number number);

    @XBridgeParamField(isGetter = false, keyPath = MiPushMessage.KEY_TITLE, required = false)
    void setTitle(String str);
}
