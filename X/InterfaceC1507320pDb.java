package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0pDb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1507320pDb extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "add_btm_chain", required = false)
    Boolean getAddBtmChain();

    @XBridgeParamField(isGetter = true, keyPath = "btm", required = false)
    String getBtm();

    @XBridgeParamField(isGetter = true, keyPath = "chain_length", required = false)
    Number getChainLength();

    @XBridgeParamField(isGetter = true, keyPath = "enter_new_page", required = false)
    Boolean getEnterNewPage();

    @XBridgeParamField(isGetter = true, keyPath = "eventName", required = true)
    String getEventName();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = true)
    Map<String, Object> getParams();
}
