package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0oyf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1498060oyf extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "conversationID", required = true)
    String getConversationID();

    @XBridgeParamField(isGetter = true, keyPath = "defaultSelectUserList", primitiveClassType = String.class, required = true)
    List<String> getDefaultSelectUserList();

    @XBridgeParamField(isGetter = true, keyPath = "doNotHideMyself", required = true)
    boolean getDoNotHideMyself();

    @XBridgeParamField(isGetter = true, keyPath = "filterUserList", primitiveClassType = String.class, required = true)
    List<String> getFilterUserList();

    @XBridgeParamField(isGetter = true, keyPath = "maxSelectCount", required = false)
    Number getMaxSelectCount();

    @XBridgeParamField(isGetter = true, keyPath = "maximumSelectToast", required = false)
    String getMaximumSelectToast();

    @XBridgeParamField(isGetter = true, keyPath = "panelTitle", required = true)
    String getPanelTitle();

    @XBridgeParamField(isGetter = true, keyPath = "shouldShowAllButton", required = true)
    boolean getShouldShowAllButton();

    @XBridgeParamField(isGetter = true, keyPath = "trackParams", required = true)
    Map<String, Object> getTrackParams();

    @XBridgeParamField(isGetter = true, keyPath = "unselectReason", required = true)
    String getUnselectReason();

    @XBridgeParamField(isGetter = true, keyPath = "isDisplayMyselfSuffix", required = true)
    boolean isDisplayMyselfSuffix();

    @XBridgeParamField(isGetter = true, keyPath = "isMultiSelect", required = true)
    boolean isMultiSelect();
}
