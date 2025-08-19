package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0YWA, reason: invalid class name */
/* loaded from: classes15.dex */
public interface C0YWA extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "alasrc", required = false)
    String getAlasrc();

    @XBridgeParamField(isGetter = true, keyPath = "group_id", required = false)
    String getGroup_id();

    @XBridgeParamField(isGetter = true, keyPath = "keyword", required = false)
    String getKeyword();

    @XBridgeParamField(isGetter = true, keyPath = "log", required = false)
    Map<String, Object> getLog();
}
