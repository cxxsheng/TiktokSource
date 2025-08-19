package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.16cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20858016cx extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cid", required = false)
    String getCid();

    @XBridgeParamField(isGetter = true, keyPath = "fileName", required = true)
    String getFileName();

    @XBridgeParamField(isGetter = true, keyPath = "fileSize", required = true)
    String getFileSize();

    @XBridgeParamField(isGetter = true, keyPath = "fileType", required = true)
    String getFileType();

    @XBridgeParamField(isGetter = true, keyPath = "iconUrl", required = false)
    String getIconUrl();

    @XBridgeParamField(isGetter = true, keyPath = "msgId", required = false)
    String getMsgId();

    @XBridgeParamField(isGetter = true, keyPath = "uri", required = true)
    String getUri();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();
}
