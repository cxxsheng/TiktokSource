package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0K6A, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K6A extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "backTitle", required = false)
    String getBackTitle();

    @XBridgeParamField(isGetter = true, keyPath = "editAfterShoot", required = true)
    boolean getEditAfterShoot();

    @XBridgeParamField(isGetter = true, keyPath = "saveButtonTitle", required = false)
    String getSaveButtonTitle();
}
