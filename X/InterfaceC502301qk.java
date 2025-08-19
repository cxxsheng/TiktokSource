package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.coremedia.iso.boxes.UserBox;

@XBridgeParamModel
/* renamed from: X.01qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC502301qk extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = UserBox.TYPE, required = true)
    String getUuid();
}
