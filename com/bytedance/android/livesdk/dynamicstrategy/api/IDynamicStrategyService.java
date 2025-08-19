package com.bytedance.android.livesdk.dynamicstrategy.api;

import X.C1594080rTX;
import X.C1619770s8y;
import X.C1619810s92;
import X.C1620000s9L;
import X.InterfaceC1620450sA4;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;

@ServiceLookup("com.bytedance.android.livesdk.dynamicstrategy.impl.DynamicStrategyService")
/* loaded from: classes25.dex */
public interface IDynamicStrategyService extends IService {
    IDynamicStrategyContext createLiveRoomStrategyContext(DataCenter dataCenter);

    Object executeExpress(String str, Map<String, ? extends Object> map);

    boolean executeScene(C1620000s9L c1620000s9L, Map<String, ? extends Object> map);

    C1594080rTX executeStrategy(InterfaceC1620450sA4 interfaceC1620450sA4, Map<String, ? extends Object> map);

    C1619770s8y getDynamicStrategyRule(String str);

    IBackendHandler getFeatureBackendHandler();

    IDynamicStrategyContext getGlobalStrategyContext();

    Map<String, C1619810s92> getMockFeature();

    void init();

    void mockFeature(C1619810s92 c1619810s92);

    C1620000s9L parseScene(String str);

    InterfaceC1620450sA4 parseStrategy(String str);

    InterfaceC1620450sA4 parseStrategyRule(C1619770s8y c1619770s8y);

    void sendNfaEvent(String str, Map<String, String> map);

    void updateDynamicStrategyInfo(boolean z);
}
