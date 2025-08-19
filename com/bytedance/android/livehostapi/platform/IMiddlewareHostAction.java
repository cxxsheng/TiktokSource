package com.bytedance.android.livehostapi.platform;

import X.C0B8Z;
import X.C0ZNX;
import X.C13DO;
import X.C18BG;
import X.C18BX;
import X.InterfaceC300990BkE;
import X.InterfaceC453780Hk5;
import X.InterfaceC595302Ds;
import X.InterfaceC917830Zso;
import X.InterfaceC952820anF;
import X.InterfaceC952880anL;
import X.InterfaceC970603k5;
import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.event.EndRoomReasonEvent;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.bpea.basics.Cert;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface IMiddlewareHostAction extends IService {

    /* loaded from: classes45.dex */
    public interface ILiveFeedFeatureProducer {
        JSONObject LIZ(String str, String str2, JSONObject jSONObject);

        String LIZIZ(String str, String str2);

        Number LIZJ(String str, String str2);

        Object getFeature(String str, String str2, JSONObject jSONObject);
    }

    public interface IMFansGroupManagerCallback {
        void onBackPressed(Object obj);
    }

    public interface IMFansGroupManagerClickCallback {
        void onLeftTitleClick(Object obj);
    }

    /* loaded from: classes25.dex */
    public interface LiveMatrixInviteCallback {
        void onResult(boolean z);
    }

    void addAppLogLiveListener(InterfaceC595302Ds interfaceC595302Ds, Set<String> set);

    Object addAudioModeChangedListener(AudioManager audioManager, InterfaceC453780Hk5 interfaceC453780Hk5);

    void addLiveFeatureInterceptor(C18BX c18bx);

    void addLogLogicFeatureProviders(Map<String, InterfaceC952880anL> map);

    boolean addSequenceItemProvider(String str, InterfaceC917830Zso interfaceC917830Zso);

    void addShuffleSequenceProvider(InterfaceC970603k5 interfaceC970603k5);

    boolean canCreatePublicGroup();

    void checkForUpdate();

    void clearLiveBannerTag(String str);

    List createHostDefinedLynxBehavior(Context context, Object obj);

    Object createRoomParamsProducer(String str, Object obj);

    void dismissInvitePanel();

    List<Object> ecBehaviorAdd(Context context, String str);

    String generateSession(HashMap<String, String> map);

    Map<String, Object> getBizComponentFetchers();

    C0ZNX getColorWeakModelEffectInfo();

    ILiveFeedFeatureProducer getFeedFeatureProducer();

    int getInstalledVersion(String str);

    int getInstalledVersionInCurrentProcess(String str);

    String getLiveDownloadSpeed(String str);

    JSONObject getLiveFeaturesFromSingleFeatureCenterService();

    String getNativeItem(String str);

    String getPortrait(String str);

    ConcurrentHashMap<String, String> getPortraits();

    int getTabPosition(String str);

    void gotoXtabChannel(String str, Context context, Map<String, String> map);

    void handleEndRoomReasonEvent(EndRoomReasonEvent endRoomReasonEvent);

    void handleFeedKickOut(long j);

    Uri handleLiveLynxPopupPrefetch(Context context, Uri uri, String str);

    boolean handleSchema(Context context, String str, Bundle bundle);

    boolean isGranted(Context context, String... strArr);

    boolean isInTimingClosed();

    Boolean isMultiTabAvailable();

    boolean isPersonalRecommendOn();

    void markLocalCommand(Context context, String str);

    void notifyECHalfPageStart(Uri uri, View view, Boolean bool);

    void openLiveLynx(String str, Bundle bundle, Context context);

    void portraitCenterServiceSetup();

    boolean registerFeatureProducer(C13DO c13do);

    void registerPublicGroupCreatePageCallback(C18BG c18bg);

    void registerSmartClientFeatureProducer(InterfaceC300990BkE interfaceC300990BkE);

    void removeAudioModeChangedListener(AudioManager audioManager, Object obj);

    void reportLiveBanner(String str, List<String> list);

    void requestBlockGc(int i);

    void requestBlockJitGc(boolean z);

    void requestPermissions(Activity activity, InterfaceC952820anF interfaceC952820anF, Cert cert, String... strArr);

    void searchIMFriend(String str, List<IBaseUser> list);

    void sendLiveMatrixInvitation(String str, String str2, String str3, LiveMatrixInviteCallback liveMatrixInviteCallback);

    void showInvitePanel(Context context, IRoom iRoom, String str, String str2, String str3);

    void showLiveCommonInnerPush(LiveCommonPushMessage liveCommonPushMessage, C0B8Z c0b8z);

    void showStickyToast(Context context, String str, int i);

    void startBlockGc(String str);

    DialogFragment startGroupManagerFragment(String str, String str2, IMFansGroupManagerCallback iMFansGroupManagerCallback, IMFansGroupManagerClickCallback iMFansGroupManagerClickCallback);

    void startLive(Context context, long j, Bundle bundle);

    void startVBoost(int i, int i2);

    void stopBlockGc(String str);

    void unregisterPublicGroupCreatePageCallback(C18BG c18bg);

    void webViewDownload(Activity activity, WebView webView, String str, String str2, String str3, String str4, long j, boolean z);

    /* renamed from: com.bytedance.android.livehostapi.platform.IMiddlewareHostAction$-CC, reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class CC {
        public static String $default$generateSession(IMiddlewareHostAction iMiddlewareHostAction, HashMap map) {
            return null;
        }

        public static Map $default$getBizComponentFetchers(IMiddlewareHostAction iMiddlewareHostAction) {
            return null;
        }

        public static Uri $default$handleLiveLynxPopupPrefetch(IMiddlewareHostAction iMiddlewareHostAction, Context context, Uri uri, String str) {
            return null;
        }

        public static boolean $default$isGranted(IMiddlewareHostAction iMiddlewareHostAction, Context context, String... strArr) {
            return false;
        }

        public static void $default$notifyECHalfPageStart(IMiddlewareHostAction iMiddlewareHostAction, Uri uri, View view, Boolean bool) {
        }

        public static List $default$ecBehaviorAdd(IMiddlewareHostAction iMiddlewareHostAction, Context context, String str) {
            return new LinkedList();
        }
    }
}
