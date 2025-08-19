package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;

@XBridgeResultModel
/* renamed from: X.0fCD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1122060fCD extends XBaseResultModel {
    @XBridgeIntEnum(option = {1, 0, -1, -2, -3, DownloadStatus.CANCELED})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "code", required = true)
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "msg", required = false)
    String getMsg();

    @XBridgeIntEnum(option = {1, 0, -1, -2, -3, DownloadStatus.CANCELED})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "code", required = true)
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "msg", required = false)
    void setMsg(String str);
}
