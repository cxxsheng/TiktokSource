package com.bytedance.android.live.browser;

import X.AbstractC1419370mvk;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.live.base.IService;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import java.util.Map;

/* loaded from: classes25.dex */
public interface ISaaSBrowserService extends IService {
    AbstractC1419370mvk getExternalMethodFactory();

    Map<String, BaseStatefulMethod.Provider> provideDefaultStatefulMethods(JsBridge2 jsBridge2, RegisterPolicy registerPolicy);
}
