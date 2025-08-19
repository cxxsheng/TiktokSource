package X;

import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.base.event.EndRoomReasonEvent;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livehostapi.business.depend.livepreview.OpenLiveTakePageParams;
import com.bytedance.android.livehostapi.business.depend.notification.NotificationData;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostActionForSaas;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.chatroom.model.SimpleMediaInfo;
import com.bytedance.android.livesdk.end.EndingPageGuideCardInfo;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveFeedParamService;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0anH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C952840anH implements IHostAction {
    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void addAppLogLiveListener(InterfaceC595302Ds interfaceC595302Ds, Set<String> set) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public Object addAudioModeChangedListener(AudioManager audioManager, InterfaceC453780Hk5 interfaceC453780Hk5) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void addCommonEventListener(List<String> list) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void addGroupMemberListForFans(String str, String str2, Long l, Long l2, int i, InterfaceC20645315jk interfaceC20645315jk) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void addLiveFeatureInterceptor(C18BX c18bx) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void addLivePortraitChangeListener(InterfaceC952810anE interfaceC952810anE) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void addLogLogicFeatureProvider(String str, InterfaceC952880anL interfaceC952880anL) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void addLogLogicFeatureProviders(Map<String, InterfaceC952880anL> map) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public Object addMuteStatusChangeListener(InterfaceC952910anO interfaceC952910anO) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public boolean addSequenceItemProvider(String str, InterfaceC917830Zso interfaceC917830Zso) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void addShuffleSequenceProvider(InterfaceC970603k5 interfaceC970603k5) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void beginDoFrameBoost(String str) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void bulletHandleSchema(Context context, Uri uri) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void businessInHomeSideBar(String str, InterfaceC952900anN interfaceC952900anN) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public boolean canCreatePublicGroup() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void checkAndInitSmartOHRServiceHolder() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void checkForUpdate() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void checkoutNotification(Context context, String str, String str2, boolean z, int i, String str3, InterfaceC940090aSi<Boolean> interfaceC940090aSi) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public final void clearGeckoFiles() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void clearLiveBannerTag(String str) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public int concatVideo(String[] strArr, String str) {
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void configForeNoticeResult(boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void configGroupPortraits(String str, List<String> list) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public boolean containsPortraitKey(String str) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void createGroupConversationForFans(List<Long> list, String str, InterfaceC20645315jk interfaceC20645315jk) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public Object createRoomParamsProducer(String str, Object obj) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void dismissInvitePanel() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public Observable<JSONObject> doActionWithToken(String str, String str2, String str3, JSONObject jSONObject) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ void doActionWithToken(String str, String str2, String str3, JSONObject jSONObject, InterfaceC278990Apq interfaceC278990Apq) {
        interfaceC278990Apq.onFailed(new IllegalStateException("no impl"));
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void endDoFrameBoost(String str) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void enterRoom(Context context, Bundle bundle, Room room) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void finishLivePlayActivity() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public String generateSession(HashMap<String, String> map) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ InterfaceC952850anI getBeautyValueChangeService() {
        IHostActionForSaas.CC.$default$getBeautyValueChangeService(this);
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public Map<String, Object> getBizComponentFetchers() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public C0ZNX getColorWeakModelEffectInfo() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public ConcurrentHashMap<String, String> getCommonClientPortraits() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public List getCommonLynxBehaviorList() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public String getCurrentXtabChannel() {
        return "";
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public LiveEndPageData getDynamicComponent(boolean z, EndingPageGuideCardInfo endingPageGuideCardInfo) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public List getECLynxBehaviorList() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public IMiddlewareHostAction.ILiveFeedFeatureProducer getFeedFeatureProducer() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public final String getGeckoVersionsString() {
        return "";
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public ConcurrentHashMap<String, String> getGroupPortraits(String str) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ Activity[] getHostActivityStack() {
        return IHostActionForSaas.CC.$default$getHostActivityStack(this);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public int getInstalledVersion(String str) {
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public int getInstalledVersionInCurrentProcess(String str) {
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public int getLastHarRangeMostStatus(int i, boolean z) {
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public List<Integer> getLastHarRangeStatus(int i, boolean z) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public Map<String, Float> getLastHarResult() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public int getLastHarStatus() {
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public String getLiveDownloadSpeed(String str) {
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public JSONObject getLiveFeaturesFromSingleFeatureCenterService() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public ILiveFeedParamService getLiveFeedParamService() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ Notification getLivePlayNotification(NotificationData notificationData, Context context) {
        return IHostActionForSaas.CC.$default$getLivePlayNotification(this, notificationData, context);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public long getMainFragmentCreateTimestamp() {
        return 0L;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public boolean getMuteStatus() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public String getNativeItem(String str) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public String getPortrait(String str) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public ConcurrentHashMap<String, String> getPortraits() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public ConcurrentHashMap<String, String> getServerPortraits() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public int getTabPosition(String str) {
        return -1;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public int getVrGyroExperimentValue() {
        return -1;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void gotoAwemeDetailList(String str, Context context) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void gotoXtabChannel(String str, Context context, Map<String, String> map) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void handleEndRoomReasonEvent(EndRoomReasonEvent endRoomReasonEvent) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void handleFeedKickOut(long j) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public Uri handleLiveLynxPopupPrefetch(Context context, Uri uri, String str) {
        return uri;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public boolean handleSchema(Context context, String str, Bundle bundle) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public boolean handleSchemaWithCallback(Context context, String str, JSONObject jSONObject, InterfaceC952800anD interfaceC952800anD) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void initJato(Context context) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void initLynxEnv() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void initLynxHelium() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void initSmartOHRServiceHolder() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public final void installHook() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public boolean isGranted(Context context, String... strArr) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ boolean isGreyMode() {
        return IHostActionForSaas.CC.$default$isGreyMode(this);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public boolean isHarServiceEnable() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public boolean isInTimingClosed() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public boolean isLightMode() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public boolean isLiveInPluginMode() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public boolean isLivePushPreloadInTask(C1238990iEo c1238990iEo) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public boolean isPersonalRecommendOn() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public boolean isSideBarPageInMain() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void markLocalCommand(Context context, String str) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public int mostUsedHand(boolean z) {
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void notifyAppEnterBackgroundFromLive(boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void notifyECHalfPageStart(Uri uri, View view, Boolean bool) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void onPitayaAppLogEvent(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void onVsCollectStateChange(long j, long j2, boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void openDetailFeed(Context context, Map<String, String> map) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ void openDouyinProfilePage(String str, Map map) {
        IHostActionForSaas.CC.$default$openDouyinProfilePage(this, str, map);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public final boolean openExternalUrl(Context context, String str, Uri uri) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void openFansGroupManagePage(Context context, String str, boolean z, float f, boolean z2) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void openFeedBack(String str, Context context) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void openGroupChat(Context context, String str, boolean z, C18BH c18bh) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void openLiveBrowser(String str, Bundle bundle, Context context) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void openLiveLynx(String str, Bundle bundle, Context context) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void openLiveTakePage(Context context, OpenLiveTakePageParams openLiveTakePageParams) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ boolean openMarket(Context context, String str) {
        return IHostActionForSaas.CC.$default$openMarket(this, context, str);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void openMultiSelectPhotoLibraryForMultiLink(Activity activity, int i, int i2, int i3, String str, String str2) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ void openSignActivity(Context context, Intent intent) {
        IHostActionForSaas.CC.$default$openSignActivity(this, context, intent);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public void openUserProfilePage(String str, Map<String, String> map) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ void popTuringVerifyViewForJSB(Context context, String str, InterfaceC952860anJ interfaceC952860anJ) {
        IHostActionForSaas.CC.$default$popTuringVerifyViewForJSB(this, context, str, null);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void portraitCenterServiceSetup() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void preloadClass(String str) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void putWatermarkInView(LifecycleOwner lifecycleOwner, View view) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public JSONObject queryBusinessInfo(String str) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void registerEcAnnieLifeCallback(String str, CommonLifecycle commonLifecycle) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public boolean registerFeatureProducer(C13DO c13do) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void registerHarServiceObserver(InterfaceC912410Zk4 interfaceC912410Zk4) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void registerLivePushPreloadTaskListener(C1238990iEo c1238990iEo, InterfaceC952790anC interfaceC952790anC) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void registerLynxPhotoSearchResult() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public boolean registerOHRServiceObserver(InterfaceC912630ZkQ interfaceC912630ZkQ) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void registerPublicGroupCreatePageCallback(C18BG c18bg) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void registerSmartClientFeatureProducer(InterfaceC300990BkE interfaceC300990BkE) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void removeAppLogLiveListener(InterfaceC595302Ds interfaceC595302Ds) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void removeAudioModeChangedListener(AudioManager audioManager, Object obj) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void removeCommonEventListener(List<String> list) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void removeLiveFeatureInterceptor(C18BX c18bx) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void removeLivePortraitChangeListener(InterfaceC952810anE interfaceC952810anE) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void removeLogLogicFeatureProvider(String str) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void removeMuteStatusChangeListener(Object obj) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void removeSequenceItemProvider(InterfaceC917830Zso interfaceC917830Zso) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void removeShuffleSequenceProvider(InterfaceC970603k5 interfaceC970603k5) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void reportLiveBanner(String str, List<String> list) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ void reportTask(int i, int i2, String str, int i3) {
        IHostActionForSaas.CC.$default$reportTask(this, i, i2, str, i3);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void requestBlockGc(int i) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ void requestBlockGc(Context context, int i) {
        IHostActionForSaas.CC.$default$requestBlockGc(this, context, i);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void requestBlockJitCompile(boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void requestBlockJitGc(boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void requestPermissions(Activity activity, InterfaceC952820anF interfaceC952820anF, Cert cert, String... strArr) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public boolean runPackageByBusinessName(String str, String str2, C917870Zss c917870Zss, InterfaceC952890anM interfaceC952890anM) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public List<String> scanQrCode(Bitmap bitmap, boolean z, boolean z2, boolean z3) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void searchIMFriend(String str, List<IBaseUser> list) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public Single<List<SimpleMediaInfo>> selectMedia(Activity activity, String str, int i, int i2, int i3, String str2, int i4, ArrayList<String> arrayList, boolean z) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void sendLiveMatrixInvitation(String str, String str2, String str3, IMiddlewareHostAction.LiveMatrixInviteCallback liveMatrixInviteCallback) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void setDebugWebSocketUrl(String str) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void setDexImageEnable(boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void setGlobalMuteExternal(boolean z, boolean z2, String str) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void showInnerPush(int i) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void showInnerPush(int i, LiveCommonPushMessage liveCommonPushMessage, C0B8Z c0b8z) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void showInvitePanel(Context context, IRoom iRoom, String str, String str2, String str3) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void showLiveCommonInnerPush(LiveCommonPushMessage liveCommonPushMessage, C0B8Z c0b8z) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void showLiveCommonInnerPush(LivePushInfo livePushInfo) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public final void showLocationPermissionDialog(Activity activity, FragmentManager fragmentManager) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void showStickyToast(Context context, String str, int i) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void startBlockGc(String str) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ void startBroadcast(Context context, Bundle bundle) {
        IHostActionForSaas.CC.$default$startBroadcast(this, context, bundle);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void startChat(Context context, String str, int i, InterfaceC20645315jk interfaceC20645315jk) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void startDexImageCollect(String str) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void startDexImageCollect(String str, long j, boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ void startFeed(Context context, String str) {
        IHostActionForSaas.CC.$default$startFeed(this, context, str);
    }

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public DialogFragment startGroupManagerFragment(String str, String str2, IMiddlewareHostAction.IMFansGroupManagerCallback iMFansGroupManagerCallback, IMiddlewareHostAction.IMFansGroupManagerClickCallback iMFansGroupManagerClickCallback) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void startLive(Context context, long j, Bundle bundle) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostActionForSaas
    public final /* synthetic */ void startQrScanCode(Context context, boolean z, boolean z2, InterfaceC952870anK interfaceC952870anK) {
        IHostActionForSaas.CC.$default$startQrScanCode(this, context, z, z2, null);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void startSmartOHRServiceHolder() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void startVBoost(int i, int i2) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void stopBlockGc(String str) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void stopDexImageCollect(String str, boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void stopSmartOHRServiceHolder() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public final void switchToLiveTab(int i, String str) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public boolean triggerHarPredict() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void unregisterFeatureProducer() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void unregisterHarServiceObserver() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public void unregisterOHRServiceObserver() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void unregisterPublicGroupCreatePageCallback(C18BG c18bg) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public final void updateGeckoForAll() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public void webViewDownload(Activity activity, WebView webView, String str, String str2, String str3, String str4, long j, boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public Boolean isMultiTabAvailable() {
        return Boolean.FALSE;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public Long getLiveTabInstallTime() {
        return -1L;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public Long getLiveTabNearbyTime() {
        return -1L;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public final Intent getScanQRIntent(Context context) {
        return new Intent();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public Boolean checkSubSchemeSecurity(Context context, String str) {
        return Boolean.TRUE;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public /* bridge */ /* synthetic */ List createHostDefinedLynxBehavior(Context context, Object obj) {
        return Collections.emptyList();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction, com.bytedance.android.livehostapi.platform.IMiddlewareHostAction
    public List<Object> ecBehaviorAdd(Context context, String str) {
        return new LinkedList();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostAction
    public Boolean showLitePage(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle) {
        return Boolean.FALSE;
    }
}
