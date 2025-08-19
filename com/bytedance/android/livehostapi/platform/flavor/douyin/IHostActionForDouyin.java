package com.bytedance.android.livehostapi.platform.flavor.douyin;

import X.C0ZNX;
import X.C18BX;
import X.C917870Zss;
import X.InterfaceC20645315jk;
import X.InterfaceC912630ZkQ;
import X.InterfaceC952800anD;
import X.InterfaceC952810anE;
import X.InterfaceC952890anM;
import X.InterfaceC970603k5;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.webkit.WebView;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.end.EndingPageGuideCardInfo;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface IHostActionForDouyin extends IService {
    void addCommonEventListener(List<String> list);

    void addGroupMemberListForFans(String str, String str2, Long l, Long l2, int i, InterfaceC20645315jk interfaceC20645315jk);

    void addLiveFeatureInterceptor(C18BX c18bx);

    void addLivePortraitChangeListener(InterfaceC952810anE interfaceC952810anE);

    void addShuffleSequenceProvider(InterfaceC970603k5 interfaceC970603k5);

    void checkAndInitSmartOHRServiceHolder();

    void checkForUpdate();

    void checkoutNotification(Context context, String str, String str2, boolean z, int i, String str3, Runnable runnable);

    int concatVideo(String[] strArr, String str);

    void configForeNoticeResult(boolean z);

    void configGroupPortraits(String str, List<String> list);

    boolean containsPortraitKey(String str);

    void createGroupConversationForFans(List<Long> list, InterfaceC20645315jk interfaceC20645315jk);

    void dismissInvitePanel();

    void finishLivePlayActivity();

    C0ZNX getColorWeakModelEffectInfo();

    ConcurrentHashMap<String, String> getCommonClientPortraits();

    LiveEndPageData getDynamicComponent(boolean z, EndingPageGuideCardInfo endingPageGuideCardInfo);

    String getFeatureSequence();

    ConcurrentHashMap<String, String> getGroupPortraits(String str);

    int getLastHarRangeMostStatus(int i, boolean z);

    List<Integer> getLastHarRangeStatus(int i, boolean z);

    Map<String, Float> getLastHarResult();

    int getLastHarStatus();

    boolean getMuteStatus();

    String getPortrait(String str, Object obj);

    ConcurrentHashMap<String, String> getPortraits();

    ConcurrentHashMap<String, String> getServerPortraits();

    void handleFeedKickOut(long j);

    boolean handleSchema(Context context, String str, Bundle bundle);

    boolean handleSchemaWithCallback(Context context, String str, JSONObject jSONObject, InterfaceC952800anD interfaceC952800anD);

    void initJato(Context context);

    void initLynxEnv();

    void initLynxHelium();

    void initSmartOHRServiceHolder();

    boolean isHarServiceEnable();

    boolean isLiveInPluginMode();

    void onPitayaAppLogEvent(String str, JSONObject jSONObject);

    void onVsCollectStateChange(long j, long j2, boolean z);

    void openFeedBack(String str, Context context);

    void openLiveBrowser(String str, Bundle bundle, Context context);

    void openLiveLynx(String str, Bundle bundle, Context context);

    void openLiveSchema(Context context, String str, Bundle bundle);

    void openUserProfilePage(long j, Map<String, String> map);

    void portraitCenterServiceSetup();

    void preloadClass(String str);

    JSONObject queryBusinessInfo(String str);

    boolean registerOHRServiceObserver(InterfaceC912630ZkQ interfaceC912630ZkQ);

    void removeCommonEventListener(List<String> list);

    void removeLiveFeatureInterceptor(C18BX c18bx);

    void removeLivePortraitChangeListener(InterfaceC952810anE interfaceC952810anE);

    void removeShuffleSequenceProvider(InterfaceC970603k5 interfaceC970603k5);

    void requestBlockGc(int i);

    void requestBlockJitGc(boolean z);

    boolean runPackageByBusinessName(String str, String str2, C917870Zss c917870Zss, InterfaceC952890anM interfaceC952890anM);

    List<String> scanQrCode(Bitmap bitmap, boolean z, boolean z2, boolean z3);

    void setDebugWebSocketUrl(String str);

    void setDexImageEnable(boolean z);

    void showInvitePanel(Context context, Room room, String str, String str2, String str3);

    void showStickyToast(Context context, String str, int i);

    void startChat(Context context, String str, int i, InterfaceC20645315jk interfaceC20645315jk);

    void startDexImageCollect(String str);

    void startDexImageCollect(String str, long j, boolean z);

    void startDynamic(Context context, long j, Bundle bundle);

    DialogFragment startGroupManagerFragment(String str, String str2, IMiddlewareHostAction.IMFansGroupManagerCallback iMFansGroupManagerCallback);

    void startLive(Context context, long j, Bundle bundle);

    void startSmartOHRServiceHolder();

    void startVBoost(int i, int i2);

    void stopDexImageCollect(String str, boolean z);

    void stopSmartOHRServiceHolder();

    boolean triggerHarPredict();

    void unregisterOHRServiceObserver();

    void webViewDownload(Activity activity, WebView webView, String str, String str2, String str3, String str4, long j, boolean z);
}
