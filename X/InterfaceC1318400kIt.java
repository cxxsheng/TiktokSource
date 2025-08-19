package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0kIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1318400kIt extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeId", required = false)
    String getAwemeId();

    @XBridgeParamField(isGetter = true, keyPath = "currentIndex", required = false)
    Number getCurrentIndex();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "reactId", required = false)
    String getReactId();

    @XBridgeParamField(isGetter = true, keyPath = "speciesId", required = false)
    String getSpeciesId();
}
