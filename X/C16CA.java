package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import java.util.List;

/* renamed from: X.16CA, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16CA extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "channel_type", required = false)
    Number getChannel_type();

    @XBridgeParamField(isGetter = true, keyPath = "custom_hint", required = false)
    String getCustom_hint();

    @XBridgeParamField(isGetter = true, keyPath = "hide_history", required = true)
    boolean getHide_history();

    @XBridgeParamField(isGetter = true, keyPath = "hide_hot_city", required = true)
    boolean getHide_hot_city();

    @XBridgeParamField(isGetter = true, keyPath = "only_show_l2", required = true)
    boolean getOnly_show_l2();

    @XBridgeParamField(isGetter = true, keyPath = "quick_access_list", nestedClassType = C16CE.class, required = false)
    List<C16CE> getQuick_access_list();
}
