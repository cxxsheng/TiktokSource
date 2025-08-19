package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0gfg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1178770gfg extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "address_panel_schema", required = false)
    String getAddressPanelSchema();

    @XBridgeParamField(isGetter = true, keyPath = "clickMoreMethod", required = false)
    String getClickMoreMethod();

    @XBridgeParamField(isGetter = true, keyPath = "client_engine_extra", required = false)
    String getClientEngineExtra();

    @XBridgeParamField(isGetter = true, keyPath = "client_server_extra", required = false)
    String getClientServerExtra();

    @XBridgeParamField(isGetter = true, keyPath = "client_server_params", required = false)
    String getClientServerParams();

    @XBridgeParamField(isGetter = true, keyPath = "client_server_pass_for_once", required = false)
    String getClientServerPassForOnce();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enterMethod", required = false)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "extra_info", required = false)
    Map<String, Object> getExtraInfo();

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

    @XBridgeIntEnum(option = {0, 1})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "open_new_page", required = false)
    Number getOpenNewPage();

    @XBridgeParamField(isGetter = true, keyPath = "presearchID", required = false)
    String getPresearchID();

    @XBridgeParamField(isGetter = true, keyPath = "previewed_aweme_list", primitiveClassType = String.class, required = false)
    List<String> getPreviewedAwemeList();

    @XBridgeParamField(isGetter = true, keyPath = "query_id", required = false)
    String getQueryId();

    @XBridgeParamField(isGetter = true, keyPath = "searchFrom", required = false)
    Number getSearchFrom();

    @XBridgeParamField(isGetter = true, keyPath = "search_hybrid_info", required = false)
    Map<String, Object> getSearchHybridInfo();

    @XBridgeParamField(isGetter = true, keyPath = "search_pass_params_struct", required = false)
    String getSearchPassParamsStruct();

    @XBridgeParamField(isGetter = true, keyPath = "searchScene", required = false)
    String getSearchScene();

    @XBridgeParamField(isGetter = true, keyPath = "tabType", required = false)
    String getTabType();

    @XBridgeParamField(isGetter = true, keyPath = "target_poi_id", required = false)
    String getTargetPoiId();

    @XBridgeParamField(isGetter = true, keyPath = "tokenType", required = false)
    String getTokenType();

    @XBridgeParamField(isGetter = true, keyPath = "trans_event_extra", required = false)
    String getTransEventExtra();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "type", required = false)
    @XBridgeStringEnum(option = {"ai", "discuss", "experience", "general", "goods", "hashtag", "image", "live", "music", "poi", "synthesis", "user", UGCMonitor.TYPE_VIDEO})
    String getType();
}
