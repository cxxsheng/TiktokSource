package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0xaf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1829140xaf extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "chatType", required = true)
    String getChatType();

    @XBridgeParamField(isGetter = true, keyPath = "cid", required = true)
    String getCid();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enterMethod", required = false)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "ext", required = false)
    String getExt();

    @XBridgeParamField(isGetter = true, keyPath = "sceneType", required = true)
    String getSceneType();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = false)
    String getSchema();

    @XBridgeParamField(isGetter = true, keyPath = "taskType", required = false)
    String getTaskType();
}
