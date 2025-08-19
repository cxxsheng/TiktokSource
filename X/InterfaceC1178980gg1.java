package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0gg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1178980gg1 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "client_engine_extra", required = false)
    String getClientEngineExtra();

    @XBridgeParamField(isGetter = true, keyPath = "client_server_extra", required = false)
    String getClientServerExtra();

    @XBridgeParamField(isGetter = true, keyPath = "comment_panel_is_opened", required = false)
    Number getCommentPanelIsOpened();

    @XBridgeParamField(isGetter = true, keyPath = "deep_think", required = false)
    Number getDeepThink();

    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enter_method", required = false)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "enter_page", required = false)
    String getEnterPage();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_EXTRA, required = false)
    Map<String, Object> getExtra();

    @XBridgeParamField(isGetter = true, keyPath = "from", required = false)
    String getFrom();

    @XBridgeParamField(isGetter = true, keyPath = "gid", required = false)
    String getGid();

    @XBridgeParamField(isGetter = true, keyPath = "group_id", required = false)
    String getGroupId();

    @XBridgeParamField(isGetter = true, keyPath = "keyword", required = false)
    String getKeyword();

    @XBridgeParamField(isGetter = true, keyPath = "needBack2Origin", required = false)
    Number getNeedBack2Origin();

    @XBridgeParamField(isGetter = true, keyPath = "predict_id", required = false)
    String getPredictId();

    @XBridgeParamField(isGetter = true, keyPath = "predict_type", required = true)
    String getPredictType();

    @XBridgeParamField(isGetter = true, keyPath = "search_from", required = false)
    String getSearchFrom();

    @XBridgeParamField(isGetter = true, keyPath = "search_pass_params_struct", required = false)
    String getSearchPassParamsStruct();

    @XBridgeParamField(isGetter = true, keyPath = "search_style", required = false)
    String getSearchStyle();

    @XBridgeParamField(isGetter = true, keyPath = "search_word", required = true)
    String getSearchWord();

    @XBridgeParamField(isGetter = true, keyPath = "target_tab", required = false)
    String getTargetTab();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    String getType();
}
