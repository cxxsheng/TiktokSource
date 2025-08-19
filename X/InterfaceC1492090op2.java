package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0op2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1492090op2 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "authorUid", required = true)
    String getAuthorUid();

    @XBridgeParamField(isGetter = true, keyPath = "awemeType", required = true)
    Number getAwemeType();

    @XBridgeParamField(isGetter = true, keyPath = "cid", required = true)
    String getCid();

    @XBridgeParamField(isGetter = true, keyPath = "roomID", required = true)
    String getRoomID();
}
