package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;

@XBridgeResultModel
/* renamed from: X.0KHU, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KHU extends XBaseResultModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {2, 1, 0, -1, -2, -3, DownloadStatus.CANCELED})
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "msg", required = false)
    String getMsg();

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {2, 1, 0, -1, -2, -3, DownloadStatus.CANCELED})
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "msg", required = false)
    void setMsg(String str);
}
