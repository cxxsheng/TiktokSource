package com.bytedance.android.livehostapi.business.flavor.douyin;

import X.C14NT;
import X.C1585380rFV;
import X.InterfaceC1407950mdK;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface IHostShareForDouyin extends IService, InterfaceC1407950mdK {
    String getIMContactConversationId(C1585380rFV c1585380rFV);

    void getQrCodeFromUrl(int i, String str, String str2, Function1<String, Unit> function1);

    void getQrCodeInfo(int i, String str, Function1<String, Unit> function1);

    JSONObject getTcActivitySettings();

    boolean isShareAvailable(String str, Activity activity);

    void share(Activity activity, ShareParams shareParams, C14NT c14nt);

    void shareActivity(Context context, Map<String, Object> map, C14NT c14nt);

    void shareLive(Context context, C1585380rFV c1585380rFV, ShareParams shareParams, C14NT c14nt);

    void shareText2FansGroup(String str, String str2);

    void shareVideo2FansGroups(List<String> list, List<String> list2, Function1<String, Unit> function1);

    void showReportDialog(Activity activity, ShareParams shareParams, String str);

    void showShareDialog(Activity activity, ShareParams shareParams, C14NT c14nt);
}
