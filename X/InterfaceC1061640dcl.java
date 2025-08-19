package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.0dcl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1061640dcl extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "customTrackParams", required = false)
    Map<String, Object> getCustomTrackParams();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enterMethod", required = true)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "groupID", required = true)
    String getGroupID();

    @XBridgeParamField(isGetter = true, keyPath = "previousPage", required = false)
    String getPreviousPage();
}
