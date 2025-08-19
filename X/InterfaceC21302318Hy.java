package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.18Hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21302318Hy extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "animationPath", required = true)
    String getAnimationPath();

    @XBridgeParamField(isGetter = false, keyPath = "animationPath", required = true)
    void setAnimationPath(String str);
}
