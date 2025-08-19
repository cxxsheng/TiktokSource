package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.0kuh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1341840kuh extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "flashMobID", required = false)
    String getFlashMobID();

    @XBridgeParamField(isGetter = true, keyPath = "interestPoint", required = false)
    String getInterestPoint();

    @XBridgeParamField(isGetter = true, keyPath = "musicID", required = false)
    String getMusicID();

    @XBridgeParamField(isGetter = true, keyPath = "propInfo", required = false)
    Map<String, Object> getPropInfo();
}
