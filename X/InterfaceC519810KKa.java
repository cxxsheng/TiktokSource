package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0KKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC519810KKa extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "done_reward_info", required = false)
    Map<String, Object> getDoneRewardInfo();

    @XBridgeStringEnum(option = {"0", ProfileManager.VERSION, GeckoXAdapter.INVALID_BUCKET_ID})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "status", required = false)
    String getStatus();

    @XBridgeParamField(isGetter = false, keyPath = "done_reward_info", required = false)
    void setDoneRewardInfo(Map<String, ? extends Object> map);

    @XBridgeStringEnum(option = {"0", ProfileManager.VERSION, GeckoXAdapter.INVALID_BUCKET_ID})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "status", required = false)
    void setStatus(String str);
}
