package com.bytedance.android.ec.common.impl.marketing;

import X.C0OCN;
import X.C0OCT;
import android.app.Activity;
import android.view.View;
import com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECMarketingHybridLiveLynxViewService implements IMarketingLiveLynxViewService {
    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public View getKitView() {
        return null;
    }

    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public View getView() {
        return null;
    }

    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public void release() {
    }

    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public void renderTemplate(String url, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public void sendJSEvent(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public void updateGlobalProps(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService
    public IMarketingLiveLynxViewService createLynxComponent(Activity activity, String url, C0OCT callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0OCN c0ocn = new C0OCN();
        c0ocn.createLynxComponent(activity, url, callback);
        return c0ocn;
    }
}
