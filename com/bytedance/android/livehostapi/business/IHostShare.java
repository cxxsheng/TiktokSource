package com.bytedance.android.livehostapi.business;

import X.C1419090mvI;
import X.C14NT;
import X.C1585380rFV;
import X.InterfaceC1259104pW;
import X.InterfaceC1407950mdK;
import X.InterfaceC1408950mew;
import X.InterfaceC20731915xi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.shareinter.LiveIMSharePostscriptConfig;
import com.bytedance.android.livehostapi.business.shareinter.LiveIMShareTitleWithConListConfig;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface IHostShare extends IService, InterfaceC1407950mdK, IHostShareForSaas {
    void addExternalDataSource(List<C1419090mvI> list);

    void addShareContactsListComponent(LiveIMShareTitleWithConListConfig liveIMShareTitleWithConListConfig);

    InterfaceC1259104pW addSharePostscriptComponent(LiveIMSharePostscriptConfig liveIMSharePostscriptConfig);

    void cacheMob(Context context, Map map);

    boolean directJsbShare(Context context, JSONObject jSONObject, InterfaceC20731915xi interfaceC20731915xi);

    boolean enableFilterBusinessAccount();

    C1585380rFV getContactUserById(String str);

    String getIMContactConversationId(C1585380rFV c1585380rFV);

    Bitmap getPublishCover();

    void getQrCodeFromUrl(int i, String str, String str2, Function1<String, Unit> function1);

    void getQrCodeInfo(int i, String str, Function1<String, Unit> function1);

    View getQuickRecordWatermark(Context context, String str);

    View getQuickShotWatermark(Context context, String str);

    Pair<Boolean, String> getSharePanelMoreText();

    void getShortUrl(String str, InterfaceC1408950mew interfaceC1408950mew);

    JSONObject getTcActivitySettings();

    Map<String, String> getToUserConversationId(C1585380rFV c1585380rFV);

    boolean isNightMode();

    boolean isShareAvailable(String str, Activity activity);

    void promotion(Activity activity, ShareParams shareParams);

    void removeExternalDataSource(List<Integer> list);

    void share(Activity activity, ShareParams shareParams, C14NT c14nt);

    void shareActivity(Context context, Map<String, Object> map, C14NT c14nt);

    void shareDirect(Activity activity, ShareParams shareParams, C14NT c14nt);

    void shareLive(Context context, C1585380rFV c1585380rFV, ShareParams shareParams, C14NT c14nt);

    void shareText2FansGroup(String str, String str2);

    void shareVideo2FansGroups(List<String> list, List<String> list2, Function1<String, Unit> function1);

    void showNewShareDialog(Activity activity, ShareParams shareParams, C14NT c14nt);

    void showReportDialog(Activity activity, ShareParams shareParams, String str);

    void showShareDialog(Activity activity, ShareParams shareParams, C14NT c14nt);
}
