package com.bytedance.android.livehostapi.business.flavor.hotsoon;

import X.C14NT;
import X.InterfaceC1407950mdK;
import X.InterfaceC1408950mew;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface IHostShareForHS extends IService, InterfaceC1407950mdK {
    void getShortUrl(String str, InterfaceC1408950mew interfaceC1408950mew);

    JSONObject getTcActivitySettings();

    boolean isShareAvailable(String str, Activity activity);

    void promotion(Activity activity, ShareParams shareParams);

    void share(Activity activity, ShareParams shareParams, C14NT c14nt);

    void shareActivity(Context context, Map<String, Object> map, C14NT c14nt);

    void showReportDialog(Activity activity, ShareParams shareParams, String str);

    void showShareDialog(Activity activity, ShareParams shareParams, C14NT c14nt);
}
