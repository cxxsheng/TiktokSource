package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0cOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1014470cOg extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "autoReport", required = false)
    Boolean getAutoReport();

    @XBridgeParamField(isGetter = true, keyPath = "containerInitTime", required = true)
    Number getContainerInitTime();

    @XBridgeParamField(isGetter = true, keyPath = "extraTrackParams", required = false)
    Map<String, Object> getExtraTrackParams();

    @XBridgeParamField(isGetter = true, keyPath = "page", required = false)
    String getPage();
}
