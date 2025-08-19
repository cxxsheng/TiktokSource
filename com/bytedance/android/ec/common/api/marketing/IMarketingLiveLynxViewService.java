package com.bytedance.android.ec.common.api.marketing;

import X.C0OCT;
import android.app.Activity;
import android.view.View;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IMarketingLiveLynxViewService {
    IMarketingLiveLynxViewService createLynxComponent(Activity activity, String str, C0OCT c0oct);

    View getKitView();

    View getView();

    void release();

    void renderTemplate(String str, Map<String, ? extends Object> map);

    void sendJSEvent(String str, Object obj);

    void updateGlobalProps(Map<String, ? extends Object> map);
}
