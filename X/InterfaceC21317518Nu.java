package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.18Nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21317518Nu extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "ad_alias_position", required = true)
    String getAdAliasPosition();

    @XBridgeParamField(isGetter = true, keyPath = "ad_rit", required = true)
    String getAdRit();

    @XBridgeParamField(isGetter = true, keyPath = "task_key", required = true)
    String getTaskKey();
}
