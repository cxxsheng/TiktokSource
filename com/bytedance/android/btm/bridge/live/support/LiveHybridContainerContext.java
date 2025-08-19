package com.bytedance.android.btm.bridge.live.support;

import X.C1226520huh;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.bridge.IHybridContainerContext;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;

/* loaded from: classes26.dex */
public final class LiveHybridContainerContext implements IHybridContainerContext {
    @Override // com.bytedance.android.btm.bridge.IHybridContainerContext
    public String getHybridContainerType(XContextProviderFactory xContextProviderFactory) {
        if (obtainView(xContextProviderFactory) != null) {
            return "live";
        }
        return "unkown";
    }

    @Override // com.bytedance.android.btm.bridge.IHybridContainerContext
    public String getPageUrl(XContextProviderFactory xContextProviderFactory) {
        CallContext callContext = (CallContext) xContextProviderFactory.provideInstance(CallContext.class);
        if (callContext != null) {
            return callContext.getUrl();
        }
        return null;
    }

    @Override // com.bytedance.android.btm.bridge.IHybridContainerContext
    public View obtainView(XContextProviderFactory xContextProviderFactory) {
        Activity activityLIZ;
        Window window;
        CallContext callContext = (CallContext) xContextProviderFactory.provideInstance(CallContext.class);
        if (callContext != null && callContext.getHybridView() != null) {
            return callContext.getHybridView();
        }
        Context context = (Context) xContextProviderFactory.provideInstance(Context.class);
        if (context != null && (activityLIZ = C1226520huh.LIZ(context)) != null && (window = activityLIZ.getWindow()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        return null;
    }
}
