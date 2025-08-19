package com.bytedance.android.livehostapi.business.flavor.dylite;

import X.C14NT;
import X.C1585380rFV;
import X.InterfaceC1407950mdK;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface IHostShareForDylite extends IService, InterfaceC1407950mdK {
    String getIMContactConversationId(C1585380rFV c1585380rFV);

    JSONObject getTcActivitySettings();

    boolean isShareAvailable(String str, Activity activity);

    void share(Activity activity, ShareParams shareParams, C14NT c14nt);

    void shareActivity(Context context, Map<String, Object> map, C14NT c14nt);

    void shareLive(Context context, C1585380rFV c1585380rFV, ShareParams shareParams, C14NT c14nt);

    void showReportDialog(Activity activity, ShareParams shareParams, String str);

    void showShareDialog(Activity activity, ShareParams shareParams, C14NT c14nt);
}
