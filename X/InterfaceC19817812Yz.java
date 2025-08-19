package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.12Yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19817812Yz extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "appId", required = false)
    String getAppId();

    @XBridgeParamField(isGetter = true, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, required = false)
    String getPath();

    @XBridgeParamField(isGetter = true, keyPath = "query", required = false)
    Map<String, Object> getQuery();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = false)
    String getSchema();

    @XBridgeParamField(isGetter = true, keyPath = "versionType", required = false)
    String getVersionType();
}
