package com.bytedance.android.livehostapi.business;

import X.C07MI;
import X.C0B75;
import X.C0KK3;
import X.C1121580fBR;
import X.C1121590fBS;
import X.C1349140l6T;
import X.C14NK;
import X.C1585380rFV;
import X.C15B2;
import X.C15B3;
import X.C15B4;
import X.C15B5;
import X.C15B6;
import X.C15B7;
import X.C15B8;
import X.C15BF;
import X.C15BK;
import X.C15BM;
import X.C15BN;
import X.C15BO;
import X.C15BP;
import X.C15BQ;
import X.C15BS;
import X.C15BT;
import X.C15BU;
import X.C15BV;
import X.C15BW;
import X.C15BX;
import X.C15BY;
import X.C15C1;
import X.C1838850xqK;
import X.C20521815Bt;
import X.C20538015Hz;
import X.C925110a4Y;
import X.C954330apg;
import X.InterfaceC1093320eRr;
import X.InterfaceC1259680imB;
import X.InterfaceC1297820jlh;
import X.InterfaceC1318170kIW;
import X.InterfaceC1448270ngM;
import X.InterfaceC1579120r5P;
import X.InterfaceC1619006Fl;
import X.InterfaceC1780406rP;
import X.InterfaceC1862307Ba;
import X.InterfaceC20454714u6;
import X.InterfaceC20518715Ao;
import X.InterfaceC20520315Be;
import X.InterfaceC278830Apa;
import X.InterfaceC279630Aqs;
import X.InterfaceC281350Ate;
import X.InterfaceC701040RVb;
import X.InterfaceC808780VhJ;
import X.InterfaceC950970akG;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.moreliveentrance.LiveTabForceRefreshStyle;
import com.bytedance.android.live.base.model.multisearch.MultiSearchParams;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.jsbridge.base.CheckDesktopGuideCanShowResultModel;
import com.bytedance.android.live.browser.jsbridge.base.UgRequestShowDesktopGuideResultModel;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService;
import com.bytedance.android.livehostapi.business.depend.floatwindow.FloatWindowContext;
import com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankService;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.multitask.IIndependentTaskManager;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsClient;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsListener;
import com.bytedance.android.livesdkapi.model.SettingsExtraInfo;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public interface IHostBusiness extends IMiddlewareHostBusiness, IHostBusinessForSaas {

    /* renamed from: com.bytedance.android.livehostapi.business.IHostBusiness$-CC, reason: invalid class name */
    /* loaded from: classes23.dex */
    public final /* synthetic */ class CC {
        public static void $default$monitorPluginInvoke(IHostBusiness iHostBusiness, String str) {
        }

        public static void $default$showPaySuccessGuide(IHostBusiness iHostBusiness, Activity activity, Fragment fragment, boolean z) {
        }
    }

    /* loaded from: classes34.dex */
    public interface IFeedShareServiceForLive {
        int getFeedShareIconPosition(Room room);

        void openFeedShare(Context context, String str, long j, Boolean bool, InterfaceC1093320eRr interfaceC1093320eRr);
    }

    void addAnchorToPublishVideo(JsonObject jsonObject);

    void addPanelThreeDesktop(String str, String str2, String str3, String str4, String str5);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* synthetic */ boolean addPrivacyAgreeListener(C14NK c14nk);

    void addStickersWithModel(AppCompatActivity appCompatActivity, Sticker sticker, FrameLayout frameLayout, boolean z, boolean z2);

    void addTopicToPublish(JsonObject jsonObject);

    void addUgDesktopListener(String str, String str2, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* synthetic */ void appendBcmInfo(Map<String, Object> map, String str, Map<String, String> map2);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    void applyImageTemplateToLocal(String str, String str2, Map<String, String> map, C15B4 c15b4);

    void aquireCellularUISwitch();

    void broadcastPerfDowngrade(boolean z);

    int cachedViewCount(String str, int i, Context context);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    void callRemoveRoom(String str);

    void canShowDesktopGuide(String str, String str2, String str3, String str4, String str5, Function2<Boolean, String, Unit> function2);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* synthetic */ Boolean canShowPushPermissionGuide();

    void changeAntiAddictionStatus(Boolean bool, Boolean bool2);

    void checkAndPreCreateViewAtOnce(int i, String str, int i2, Context context, int i3, LayoutInflater layoutInflater);

    boolean checkIfAppWidgetInstalled(String str);

    void checkImportVideo(Context context, C20521815Bt c20521815Bt, C15B2 c15b2);

    boolean checkLynxPlugin();

    Boolean checkPadSplitEnterRoomRepeat(int i);

    Boolean checkStartInAvCallFloatWindow();

    Boolean checkWatchInAvCallFloatWindow();

    void clearPreloadViews(String str, Context context);

    void commitLiveLayouts(int i, Activity activity, String str, LifecycleOwner lifecycleOwner, LayoutInflater layoutInflater);

    void commitPreloadLiveLayoutsWithoutActivity(int i, String str, int i2, Context context, int i3, LayoutInflater layoutInflater);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    int concatVideo(String[] strArr, String str);

    ILiveWsClient connectWebsocket(Context context, String str, ILiveWsListener iLiveWsListener);

    ILiveWsClient connectWebsocket(Context context, String str, ILiveWsListener iLiveWsListener, Long l);

    String createJumpSourceBtmToken(String str);

    C15BX createLiveV2UserMask(Context context, LifecycleOwner lifecycleOwner, C15B7 c15b7, Object obj);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* synthetic */ Map<String, Object> createReportParams(String str, Object obj);

    byte[] decompressWithZstd(byte[] bArr, byte[] bArr2);

    void ecOpenSchema(Context context, String str, Bundle bundle);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    void enterLiveChannel(Context context, Map<String, String> map, String str, Bundle bundle, boolean z, boolean z2, LiveTabForceRefreshStyle liveTabForceRefreshStyle);

    void fetchLivePkFansGroupList();

    void finishAllActivities();

    boolean finishVideoRecordPage(Activity activity);

    void forceStopLiveMixRoom();

    InterfaceC1297820jlh getAssignUiModeDelegate(AppCompatActivity appCompatActivity, int i, int i2);

    String getBcmChainInfo();

    BaseStatefulMethod<C1121590fBS, CheckDesktopGuideCanShowResultModel> getCanShowMethod();

    Observable<List<Sticker>> getCategoryStickerList(String str);

    String getCurrentBcmChain();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    String getCurrentUserAddress(Object obj, String str, int i);

    String getDesktopParams();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* synthetic */ Map<String, String> getEcomExtraLogParams(String str, Map<String, String> map, View view);

    IFeedShareServiceForLive getFeedShareServiceForLive();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    void getFollowStatusFromIMDB(String str, String str2, String str3, Function1<Pair<Integer, Integer>, Void> function1);

    InterfaceC1579120r5P getHostIMService();

    /* bridge */ /* synthetic */ List getHostRejectControllerBusinessTypes();

    Object getHostSettings(String str, Object obj, SettingsExtraInfo settingsExtraInfo);

    /* synthetic */ Dialog getHotSpotDialog(Activity activity, boolean z, String str, String str2, InterfaceC1780406rP interfaceC1780406rP);

    IIndependentTaskManager getIndependentTaskManager();

    InterfaceC279630Aqs getLiveFeedCacheHelper();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    InterfaceC1862307Ba getLiveLargeFontService();

    InterfaceC278830Apa getLiveMinimizeService();

    /* synthetic */ InterfaceC1619006Fl getLiveMultiTabDepend();

    String getLivePoiId();

    String getLivePoiName();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView getLivePureVideoPlayerView(Context context, int i, int i2, long j);

    ILiveRecommendToFriendsService getLiveRecommendToFiendsService();

    C15BT getLiveRoomFragmentAdDelegate();

    InterfaceC281350Ate getLiveSmartClientManager();

    String getNeedPersonalRecommend();

    Room getNextFeedRoom();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    DialogFragment getPoiSearchModalDialog(Context context, C954330apg c954330apg, InterfaceC1448270ngM interfaceC1448270ngM);

    ILiveReRankService getReRankWebcastService();

    C15C1 getReminderStyle(C20538015Hz c20538015Hz);

    BaseStatefulMethod<C1121580fBR, UgRequestShowDesktopGuideResultModel> getRequestShowMethod();

    boolean getSceneNetPredict();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* bridge */ /* synthetic */ String getSourceBtmToken2Schema(View view, JSONObject jSONObject);

    Observable<List<String>> getStickerCategoryList();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* bridge */ /* synthetic */ JSONObject getTTWebViewPerfTiming(WebView webView);

    boolean getTabliveUnbindLiveInitOpt();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* synthetic */ boolean hasCachedView(String str, int i);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* synthetic */ boolean hasCellularPermission();

    boolean hasFloatWindowPermission();

    boolean hasLiveAppWidgetAdded(Context context);

    boolean hasLiveHistoryPermission();

    boolean hasPadContinus();

    boolean hasPadDevice();

    boolean hasPermissionLimite();

    void hideStickerView();

    boolean ignoreECWidgetFrequency();

    void initLiveModuleIfNeeded(AppCompatActivity appCompatActivity, String str);

    boolean isAppInGuestMode();

    boolean isDeepCleanDowngrade();

    boolean isDouyinPreInstall();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* synthetic */ boolean isEnablePersonalRecommend();

    boolean isEnableShowTeenageTip();

    boolean isFollowWidgetInstalledFromOtherApp(Function1<Boolean, Unit> function1);

    boolean isHitStickerRefactorExperiment();

    boolean isHotsoonR();

    boolean isLivePushOpen();

    boolean isSearchScreenshotBubbleMobOpen();

    boolean isShowStickerView();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* bridge */ /* synthetic */ boolean isTTWebView();

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* synthetic */ boolean isUserAgreePrivacyPolicy();

    boolean isUserMaskV2Style(int i);

    DialogFragment loadLiveSharePanel(Context context, ShareParams shareParams, Boolean bool, Boolean bool2, int i, InterfaceC20518715Ao interfaceC20518715Ao);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    void loadLynxSoLib(View view);

    void loadTemplate(String str, InterfaceC1259680imB interfaceC1259680imB);

    void markRemindEventShown(C20538015Hz c20538015Hz, C15C1 c15c1);

    void monitorPluginInvoke(String str);

    void notifyNewRoomFragment(int i);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* synthetic */ Map<String, String> obtainEventParams(Map<String, String> map, View view);

    void onDislikeRoom(long j);

    void onIMLiveRoomStatusChange(String str, int i);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    void onNetworkQualityChanged(int i, String str);

    void onUpdateHostIMProxy(InterfaceC20454714u6 interfaceC20454714u6);

    void openDefaultPermissionGuideDialog(Context context, String str);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* synthetic */ void openEditAndPublishPage(C0KK3 c0kk3);

    void openHostFansList(User user);

    void openLiveCommonVerifyActivity(Context context, Intent intent);

    void openLiveStickerRecordPage(Context context, Long l, String str, String str2);

    void openMultiSearchPage(Context context, MultiSearchParams multiSearchParams);

    void openNotifyEditPage(Activity activity, String str, C1349140l6T c1349140l6T);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    void openSoloKtvSharePanel(Activity activity, Bundle bundle);

    /* synthetic */ void openTaobaoApp(Context context, String str, C15BK c15bk);

    void openVideoDetailPage(String str, String str2);

    void postDeleteReportRoomEvent(String str);

    boolean preEnterRoomCheck(Context context, long j, Bundle bundle);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    void preloadTemplateResource(String str);

    void publishVideo(Context context, C20521815Bt c20521815Bt, C15B3 c15b3);

    void pushAnnouncementCard(Context context, ShareParams shareParams, ArrayList<C1838850xqK> arrayList, String str);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    Disposable queryBatchAweme(List<Long> list, IMiddlewareHostBusiness.AwemeQueryCallBack awemeQueryCallBack);

    void quickPublishVideo(Context context, C15BO c15bo, C15BM c15bm);

    void quickSaveVideoDraft(Context context, C15BO c15bo, C15B3 c15b3);

    void registerAntiAddictionObserver(LifecycleOwner lifecycleOwner, InterfaceC1318170kIW interfaceC1318170kIW);

    void registerBtmPage(Class<?> cls, String str);

    void registerLoginOrLogoutListener(C15BY c15by);

    void registerPushPermissionGuideTrigger(Fragment fragment);

    void registerTeenModeStatusListener(C15B8 c15b8);

    void releaseStickerView();

    void removePrivacyAgreeListener(C14NK c14nk);

    void removeStickerFilter(C15B6 c15b6);

    void reportAntiAddictionStayTime(Long l, String str, int i, C15C1 c15c1);

    void requestForShoppingAccess(Context context, String str);

    Observable<HashMap<String, Object>> requestMultiSearchPageData(Context context, Map<String, String> map);

    void requestPinWidget(Context context, String str);

    void resetPoiMemoryPoiDetailData();

    void saveSmoothCover(long j, List<String> list);

    void sendBackRoomCardEvent(boolean z, C925110a4Y c925110a4Y, boolean z2);

    void sendExitGuideButtonEvent(boolean z);

    void sendExitGuideSimilarEvent(boolean z);

    void setBcmPageParams(View view, Map<String, String> map);

    void setBcmParams(View view, String str, Long l);

    void setOnStickerGameStateChangeListener(C15BQ c15bq);

    void setPixelLoopDataAndUpdateUI(List<Pair<String, Boolean>> list, int i);

    void setPixelLoopLiveStickerPresenterProcessor(C15BV c15bv);

    void setSearchScrollPagingEnabled(Activity activity, boolean z);

    void setStickerFilter(C15B6 c15b6);

    void setStickerMobHelper(C15BP c15bp);

    void setVideoReshootClearListener(Context context, C15BN c15bn);

    void shareGenCode(Context context, ShareParams shareParams, InterfaceC20520315Be interfaceC20520315Be);

    void shareInviteMsg(Context context, ShareParams shareParams, List<C1585380rFV> list, C15B5 c15b5);

    Dialog showDialog(Context context, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, C15BS c15bs, CharSequence charSequence4, C15BS c15bs2, C15BU c15bu);

    /* synthetic */ DialogFragment showHashTagDialog(Activity activity, String str, C0B75 c0b75);

    void showLiveDisLikePopView(Room room, Context context, String str, String str2, String str3, Long l, Long l2, String str4);

    boolean showLongPressPanel(Context context, C07MI c07mi, Room room);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness, com.bytedance.android.livehostapi.business.IHostBusinessForSaas
    void showManagePoiDialog(Context context, boolean z, long j, DialogInterface.OnDismissListener onDismissListener);

    void showPaySuccessGuide(Activity activity, Fragment fragment, boolean z);

    void showPoiInfoDialogForAudience(Context context, String str, String str2, String str3);

    DialogFragment showRewardDetainmentDialog(Activity activity, String str, HashMap<String, String> map, Runnable runnable);

    void showStickerView(AppCompatActivity appCompatActivity, FragmentManager fragmentManager, String str, FrameLayout frameLayout, InterfaceC701040RVb interfaceC701040RVb);

    void showToutiaoFloatWindow(FloatWindowContext floatWindowContext, C15BW c15bw);

    void showUgLeaveDialog(String str, String str2, String str3, String str4, String str5, String str6);

    /* synthetic */ void showVcdContentGrant(FragmentActivity fragmentActivity, String str, String str2, InterfaceC808780VhJ interfaceC808780VhJ);

    /* synthetic */ void showVcdRelationshipGrant(FragmentActivity fragmentActivity, String str, String str2, InterfaceC808780VhJ interfaceC808780VhJ);

    DialogFragment showVsTopicDialog(Activity activity, String str, int i, boolean z, int i2, C0B75 c0b75);

    void startLightPublishActivity(Context context, Intent intent, C15BF c15bf);

    void startLivePublishActivity(Context context, Intent intent, InterfaceC950970akG interfaceC950970akG);

    Pair<Disposable, Observable<Map<String, Object>>> startScanPadDevice();

    void tryAddLiveAppWidget(Context context, boolean z);

    void tryAddLiveAppWidget(Context context, boolean z, String str);

    View tryGetLiveLayouts(int i, Activity activity, String str, ViewGroup viewGroup, Boolean bool, LayoutInflater layoutInflater);

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness
    /* synthetic */ View tryGetPreLoadLiveLayouts(int i, String str, Activity activity, ViewGroup viewGroup, Boolean bool, Boolean bool2, LayoutInflater layoutInflater);

    boolean tryOpenAdByOpenUrl(Context context, long j, String str, String str2);

    void tryToLocate(Cert cert);

    void unregisterPushPermissionGuideTrigger();

    void updateAppWidget(Context context, String str);

    void updateLivePushOpen();

    /* bridge */ /* synthetic */ void updateLivePushOpen(boolean z);

    void uploadAlogInternal(long j, long j2, String str);

    boolean usingVideoRecordFragment();

    boolean videoIsPublishable();
}
