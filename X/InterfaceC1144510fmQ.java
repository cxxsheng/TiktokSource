package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1144510fmQ extends XBaseResultModel {
    @XBridgeIntEnum(option = {-1, 0, 1, 2})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "ringerMode", required = true)
    Number getRingerMode();

    @XBridgeIntEnum(option = {-1, 0, 1, 2})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "ringerMode", required = true)
    void setRingerMode(Number number);
}
