package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.0KNF, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KNF extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "musicID", required = true)
    String getMusicID();

    @XBridgeParamField(isGetter = true, keyPath = "musicName", required = true)
    String getMusicName();
}
