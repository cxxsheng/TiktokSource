package com.bytedance.android.livehostapi.platform;

import X.C0B8Z;
import X.C0ZNX;
import X.C1238990iEo;
import X.C13DO;
import X.C18BG;
import X.C18BH;
import X.C18BX;
import X.C917870Zss;
import X.InterfaceC20645315jk;
import X.InterfaceC300990BkE;
import X.InterfaceC453780Hk5;
import X.InterfaceC595302Ds;
import X.InterfaceC912410Zk4;
import X.InterfaceC912630ZkQ;
import X.InterfaceC917830Zso;
import X.InterfaceC940090aSi;
import X.InterfaceC952790anC;
import X.InterfaceC952800anD;
import X.InterfaceC952810anE;
import X.InterfaceC952820anF;
import X.InterfaceC952880anL;
import X.InterfaceC952890anM;
import X.InterfaceC952900anN;
import X.InterfaceC952910anO;
import X.InterfaceC970603k5;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.livehostapi.business.depend.livepreview.OpenLiveTakePageParams;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.chatroom.model.SimpleMediaInfo;
import com.bytedance.android.livesdk.end.EndingPageGuideCardInfo;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveFeedParamService;
import com.bytedance.bpea.basics.Cert;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface IHostAction extends IMiddlewareHostAction, IHostActionForSaas {
    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void addAppLogLiveListener(InterfaceC595302Ds interfaceC595302Ds, Set<String> set);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ Object addAudioModeChangedListener(AudioManager audioManager, InterfaceC453780Hk5 interfaceC453780Hk5);

    void addCommonEventListener(List<String> list);

    void addGroupMemberListForFans(String str, String str2, Long l, Long l2, int i, InterfaceC20645315jk interfaceC20645315jk);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void addLiveFeatureInterceptor(C18BX c18bx);

    void addLivePortraitChangeListener(InterfaceC952810anE interfaceC952810anE);

    /* synthetic */ void addLogLogicFeatureProvider(String str, InterfaceC952880anL interfaceC952880anL);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void addLogLogicFeatureProviders(Map<String, InterfaceC952880anL> map);

    Object addMuteStatusChangeListener(InterfaceC952910anO interfaceC952910anO);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ boolean addSequenceItemProvider(String str, InterfaceC917830Zso interfaceC917830Zso);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void addShuffleSequenceProvider(InterfaceC970603k5 interfaceC970603k5);

    void beginDoFrameBoost(String str);

    void bulletHandleSchema(Context context, Uri uri);

    void businessInHomeSideBar(String str, InterfaceC952900anN interfaceC952900anN);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ boolean canCreatePublicGroup();

    void checkAndInitSmartOHRServiceHolder();

    Boolean checkSubSchemeSecurity(Context context, String str);

    void checkoutNotification(Context context, String str, String str2, boolean z, int i, String str3, InterfaceC940090aSi<Boolean> interfaceC940090aSi);

    void clearGeckoFiles();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    void clearLiveBannerTag(String str);

    int concatVideo(String[] strArr, String str);

    void configForeNoticeResult(boolean z);

    void configGroupPortraits(String str, List<String> list);

    boolean containsPortraitKey(String str);

    void createGroupConversationForFans(List<Long> list, String str, InterfaceC20645315jk interfaceC20645315jk);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* bridge */ /* synthetic */ List createHostDefinedLynxBehavior(Context context, Object obj);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    void dismissInvitePanel();

    Observable<JSONObject> doActionWithToken(String str, String str2, String str3, JSONObject jSONObject);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* bridge */ /* synthetic */ List ecBehaviorAdd(Context context, String str);

    void endDoFrameBoost(String str);

    void enterRoom(Context context, Bundle bundle, Room room);

    void finishLivePlayActivity();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* bridge */ /* synthetic */ String generateSession(HashMap map);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* bridge */ /* synthetic */ Map getBizComponentFetchers();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ C0ZNX getColorWeakModelEffectInfo();

    ConcurrentHashMap<String, String> getCommonClientPortraits();

    List getCommonLynxBehaviorList();

    String getCurrentXtabChannel();

    LiveEndPageData getDynamicComponent(boolean z, EndingPageGuideCardInfo endingPageGuideCardInfo);

    List getECLynxBehaviorList();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ IMiddlewareHostAction.ILiveFeedFeatureProducer getFeedFeatureProducer();

    String getGeckoVersionsString();

    ConcurrentHashMap<String, String> getGroupPortraits(String str);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ int getInstalledVersion(String str);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ int getInstalledVersionInCurrentProcess(String str);

    int getLastHarRangeMostStatus(int i, boolean z);

    List<Integer> getLastHarRangeStatus(int i, boolean z);

    Map<String, Float> getLastHarResult();

    int getLastHarStatus();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ String getLiveDownloadSpeed(String str);

    ILiveFeedParamService getLiveFeedParamService();

    Long getLiveTabInstallTime();

    Long getLiveTabNearbyTime();

    long getMainFragmentCreateTimestamp();

    boolean getMuteStatus();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    String getNativeItem(String str);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    String getPortrait(String str);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    ConcurrentHashMap<String, String> getPortraits();

    Intent getScanQRIntent(Context context);

    ConcurrentHashMap<String, String> getServerPortraits();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ int getTabPosition(String str);

    int getVrGyroExperimentValue();

    void gotoAwemeDetailList(String str, Context context);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* bridge */ /* synthetic */ Uri handleLiveLynxPopupPrefetch(Context context, Uri uri, String str);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    boolean handleSchema(Context context, String str, Bundle bundle);

    boolean handleSchemaWithCallback(Context context, String str, JSONObject jSONObject, InterfaceC952800anD interfaceC952800anD);

    void initJato(Context context);

    void initLynxEnv();

    void initLynxHelium();

    void initSmartOHRServiceHolder();

    void installHook();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    boolean isGranted(Context context, String... strArr);

    boolean isHarServiceEnable();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ boolean isInTimingClosed();

    boolean isLightMode();

    boolean isLiveInPluginMode();

    boolean isLivePushPreloadInTask(C1238990iEo c1238990iEo);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ boolean isPersonalRecommendOn();

    boolean isSideBarPageInMain();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void markLocalCommand(Context context, String str);

    int mostUsedHand(boolean z);

    void notifyAppEnterBackgroundFromLive(boolean z);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* bridge */ /* synthetic */ void notifyECHalfPageStart(Uri uri, View view, Boolean bool);

    void onPitayaAppLogEvent(String str, JSONObject jSONObject);

    void onVsCollectStateChange(long j, long j2, boolean z);

    void openDetailFeed(Context context, Map<String, String> map);

    boolean openExternalUrl(Context context, String str, Uri uri);

    /* synthetic */ void openFansGroupManagePage(Context context, String str, boolean z, float f, boolean z2);

    void openFeedBack(String str, Context context);

    void openGroupChat(Context context, String str, boolean z, C18BH c18bh);

    void openLiveBrowser(String str, Bundle bundle, Context context);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    void openLiveLynx(String str, Bundle bundle, Context context);

    void openLiveTakePage(Context context, OpenLiveTakePageParams openLiveTakePageParams);

    void openMultiSelectPhotoLibraryForMultiLink(Activity activity, int i, int i2, int i3, String str, String str2);

    void openUserProfilePage(String str, Map<String, String> map);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    void portraitCenterServiceSetup();

    void preloadClass(String str);

    void putWatermarkInView(LifecycleOwner lifecycleOwner, View view);

    JSONObject queryBusinessInfo(String str);

    void registerEcAnnieLifeCallback(String str, CommonLifecycle commonLifecycle);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ boolean registerFeatureProducer(C13DO c13do);

    void registerHarServiceObserver(InterfaceC912410Zk4 interfaceC912410Zk4);

    void registerLivePushPreloadTaskListener(C1238990iEo c1238990iEo, InterfaceC952790anC interfaceC952790anC);

    void registerLynxPhotoSearchResult();

    boolean registerOHRServiceObserver(InterfaceC912630ZkQ interfaceC912630ZkQ);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void registerPublicGroupCreatePageCallback(C18BG c18bg);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void registerSmartClientFeatureProducer(InterfaceC300990BkE interfaceC300990BkE);

    /* synthetic */ void removeAppLogLiveListener(InterfaceC595302Ds interfaceC595302Ds);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void removeAudioModeChangedListener(AudioManager audioManager, Object obj);

    void removeCommonEventListener(List<String> list);

    /* synthetic */ void removeLiveFeatureInterceptor(C18BX c18bx);

    void removeLivePortraitChangeListener(InterfaceC952810anE interfaceC952810anE);

    /* synthetic */ void removeLogLogicFeatureProvider(String str);

    void removeMuteStatusChangeListener(Object obj);

    /* synthetic */ void removeSequenceItemProvider(InterfaceC917830Zso interfaceC917830Zso);

    /* synthetic */ void removeShuffleSequenceProvider(InterfaceC970603k5 interfaceC970603k5);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    void reportLiveBanner(String str, List<String> list);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void requestBlockGc(int i);

    void requestBlockJitCompile(boolean z);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void requestBlockJitGc(boolean z);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void requestPermissions(Activity activity, InterfaceC952820anF interfaceC952820anF, Cert cert, String... strArr);

    boolean runPackageByBusinessName(String str, String str2, C917870Zss c917870Zss, InterfaceC952890anM interfaceC952890anM);

    List<String> scanQrCode(Bitmap bitmap, boolean z, boolean z2, boolean z3);

    Single<List<SimpleMediaInfo>> selectMedia(Activity activity, String str, int i, int i2, int i3, String str2, int i4, ArrayList<String> arrayList, boolean z);

    void setDebugWebSocketUrl(String str);

    void setDexImageEnable(boolean z);

    void setGlobalMuteExternal(boolean z, boolean z2, String str);

    void showInnerPush(int i);

    void showInnerPush(int i, LiveCommonPushMessage liveCommonPushMessage, C0B8Z c0b8z);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    void showInvitePanel(Context context, IRoom iRoom, String str, String str2, String str3);

    Boolean showLitePage(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    void showLiveCommonInnerPush(LiveCommonPushMessage liveCommonPushMessage, C0B8Z c0b8z);

    void showLiveCommonInnerPush(LivePushInfo livePushInfo);

    void showLocationPermissionDialog(Activity activity, FragmentManager fragmentManager);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    void showStickyToast(Context context, String str, int i);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void startBlockGc(String str);

    void startChat(Context context, String str, int i, InterfaceC20645315jk interfaceC20645315jk);

    void startDexImageCollect(String str);

    void startDexImageCollect(String str, long j, boolean z);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    void startLive(Context context, long j, Bundle bundle);

    void startSmartOHRServiceHolder();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void startVBoost(int i, int i2);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void stopBlockGc(String str);

    void stopDexImageCollect(String str, boolean z);

    void stopSmartOHRServiceHolder();

    void switchToLiveTab(int i, String str);

    boolean triggerHarPredict();

    /* synthetic */ void unregisterFeatureProducer();

    void unregisterHarServiceObserver();

    void unregisterOHRServiceObserver();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    /* synthetic */ void unregisterPublicGroupCreatePageCallback(C18BG c18bg);

    void updateGeckoForAll();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    void webViewDownload(Activity activity, WebView webView, String str, String str2, String str3, String str4, long j, boolean z);
}
