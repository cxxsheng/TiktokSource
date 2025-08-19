package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.huawei.hms.kit.awareness.internal.hmscore.AwarenessInBean;
import com.tt.miniapp.change.DdlTimeType;

@XBridgeResultModel
/* renamed from: X.0VaW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC804570VaW extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = DdlTimeType.versionCode, required = false)
    Integer getVersionCode();

    @XBridgeParamField(isGetter = true, keyPath = AwarenessInBean.VERSION_NAME, required = false)
    String getVersionName();

    @XBridgeParamField(isGetter = false, keyPath = DdlTimeType.versionCode, required = false)
    void setVersionCode(Integer num);

    @XBridgeParamField(isGetter = false, keyPath = AwarenessInBean.VERSION_NAME, required = false)
    void setVersionName(String str);
}
