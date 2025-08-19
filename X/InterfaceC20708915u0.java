package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.15u0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20708915u0 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "commandPlaceholder", required = true)
    String getCommandPlaceholder();

    @XBridgeParamField(isGetter = true, keyPath = "enablePrefetch", required = false)
    Boolean getEnablePrefetch();

    @XBridgeParamField(isGetter = true, keyPath = "enablePreload", required = false)
    Boolean getEnablePreload();

    @XBridgeParamField(isGetter = true, keyPath = "imMsgContent", required = true)
    String getImMsgContent();

    @XBridgeParamField(isGetter = true, keyPath = "imMsgType", required = true)
    Number getImMsgType();

    @XBridgeParamField(isGetter = true, keyPath = "logExtra", required = false)
    String getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "longImageRequestQuery", required = true)
    String getLongImageRequestQuery();

    @XBridgeParamField(isGetter = true, keyPath = "longImageRequestUrl", required = true)
    String getLongImageRequestUrl();

    @XBridgeParamField(isGetter = true, keyPath = "longImageSchema", required = true)
    String getLongImageSchema();

    @XBridgeParamField(isGetter = true, keyPath = "qrCodeRequestParams", required = false)
    String getQrCodeRequestParams();

    @XBridgeParamField(isGetter = true, keyPath = "qrCodeSize", required = false)
    String getQrCodeSize();

    @XBridgeParamField(isGetter = true, keyPath = "shareId", required = true)
    String getShareId();

    @XBridgeParamField(isGetter = true, keyPath = "shareScene", required = true)
    String getShareScene();

    @XBridgeParamField(isGetter = true, keyPath = "shareSchemaType", required = true)
    Number getShareSchemaType();

    @XBridgeParamField(isGetter = true, keyPath = "shareThumbImage", required = true)
    String getShareThumbImage();

    @XBridgeParamField(isGetter = true, keyPath = "timeoutThreshold", required = false)
    Number getTimeoutThreshold();

    @XBridgeParamField(isGetter = true, keyPath = "isShowBuildImage", required = true)
    boolean isShowBuildImage();
}
