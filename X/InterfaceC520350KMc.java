package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.0KMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520350KMc extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "maxVideoCount", required = false)
    Number getMaxVideoCount();

    @XBridgeParamField(isGetter = true, keyPath = "maxVideoDuration", required = false)
    Number getMaxVideoDuration();

    @XBridgeParamField(isGetter = true, keyPath = "minVideoDuration", required = false)
    Number getMinVideoDuration();
}
