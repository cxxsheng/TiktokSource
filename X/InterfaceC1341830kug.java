package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0kug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1341830kug extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeList", required = true)
    List<Object> getAwemeList();

    @XBridgeParamField(isGetter = true, keyPath = "bizParams", nestedClassType = InterfaceC1341840kuh.class, required = false)
    InterfaceC1341840kuh getBizParams();

    @XBridgeParamField(isGetter = true, keyPath = "currentAwemeID", required = false)
    String getCurrentAwemeID();

    @XBridgeParamField(isGetter = true, keyPath = "detailExtensionKey", required = false)
    String getDetailExtensionKey();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "logExtra", required = false)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "shootActivityMobJSON", required = false)
    Map<String, Object> getShootActivityMobJSON();
}
