package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0YEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC875060YEj extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme_id", required = false)
    String getAweme_id();

    @XBridgeParamField(isGetter = true, keyPath = "log", required = false)
    Map<String, Object> getLog();

    @XBridgeParamField(isGetter = true, keyPath = "pageParams", required = false)
    Map<String, Object> getPageParams();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = false)
    String getType();
}
