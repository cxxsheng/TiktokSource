package com.bytedance.android.livehostapi.platform.flavor.xt;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import java.util.Map;

/* loaded from: classes.dex */
public interface IHostActionForXT extends IService {
    boolean handleSchema(Context context, String str, Bundle bundle);

    void initLynxEnv();

    void installHook();

    void openFeedBack(String str, Context context);

    void openLiveBrowser(String str, Bundle bundle, Context context);

    void openLiveLynx(String str, Bundle bundle, Context context);

    void openUserProfilePage(long j, Map<String, String> map);

    void startLive(Context context, long j, Bundle bundle);

    void switchToLiveTab(int i, String str);
}
