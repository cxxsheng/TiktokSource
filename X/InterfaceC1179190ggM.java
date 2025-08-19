package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0ggM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1179190ggM extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "clickMoreMethod", required = false)
    String getClickMoreMethod();

    @XBridgeParamField(isGetter = true, keyPath = "client_engine_extra", required = false)
    String getClientEngineExtra();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enterMethod", required = false)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    String getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "filter_selected", required = false)
    Map<String, Object> getFilterSelected();

    @XBridgeParamField(isGetter = true, keyPath = "group_id", required = false)
    String getGroupId();

    @XBridgeParamField(isGetter = true, keyPath = "keyword", required = false)
    String getKeyword();

    @XBridgeParamField(isGetter = true, keyPath = "last_search_doc_type", required = false)
    String getLastSearchDocType();

    @XBridgeParamField(isGetter = true, keyPath = "last_search_group_id", required = false)
    String getLastSearchGroupId();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "open_new_page", required = false)
    @XBridgeIntEnum(option = {0, 1})
    Number getOpenNewPage();

    @XBridgeParamField(isGetter = true, keyPath = "presearchID", required = false)
    String getPresearchID();

    @XBridgeParamField(isGetter = true, keyPath = "previewed_aweme_list", primitiveClassType = String.class, required = false)
    List<String> getPreviewedAwemeList();

    @XBridgeParamField(isGetter = true, keyPath = "query_id", required = false)
    String getQueryId();

    @XBridgeParamField(isGetter = true, keyPath = "searchFrom", required = false)
    Number getSearchFrom();

    @XBridgeParamField(isGetter = true, keyPath = "tokenType", required = false)
    String getTokenType();
}
