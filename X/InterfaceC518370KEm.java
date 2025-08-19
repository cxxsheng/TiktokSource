package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.0KEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC518370KEm extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    String getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "feDuration", required = true)
    Number getFeDuration();

    @XBridgeParamField(isGetter = true, keyPath = "group", required = true)
    String getGroup();

    @XBridgeParamField(isGetter = true, keyPath = "predefinePkgNum", required = true)
    Number getPredefinePkgNum();

    @XBridgeParamField(isGetter = true, keyPath = "predefinePkgs", required = true)
    String getPredefinePkgs();

    @XBridgeParamField(isGetter = true, keyPath = "predefineState", required = true)
    String getPredefineState();

    @XBridgeParamField(isGetter = true, keyPath = "schemaPkgNum", required = true)
    Number getSchemaPkgNum();

    @XBridgeParamField(isGetter = true, keyPath = "schemaPkgs", required = true)
    String getSchemaPkgs();

    @XBridgeParamField(isGetter = true, keyPath = "timeCull", required = true)
    String getTimeCull();
}
