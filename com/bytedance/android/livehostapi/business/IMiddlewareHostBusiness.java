package com.bytedance.android.livehostapi.business;

import X.C0KK3;
import X.C14NK;
import X.C15B3;
import X.C15B4;
import X.C15BR;
import X.C954330apg;
import X.InterfaceC1448270ngM;
import X.InterfaceC1862307Ba;
import X.InterfaceC20519615Ax;
import X.InterfaceC20848416bP;
import X.InterfaceC631680OjL;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.moreliveentrance.LiveTabForceRefreshStyle;
import com.bytedance.android.live.base.model.video.SoloKtvPublishModel;
import com.bytedance.android.livehostapi.business.depend.elder.LiveElderModeConfig;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public interface IMiddlewareHostBusiness extends IService, C15BR {

    /* loaded from: classes27.dex */
    public interface AwemeCustomPureVideoPlayerView {
        View asView();

        void pauseVideoPlayer();

        void releaseVideoPlayer();

        void resumeVideoPlayer();

        void setCallback(AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback);

        void startVideoPlayer(Object obj, int i, int i2, long j);

        void stopVideoPlayer();
    }

    /* loaded from: classes22.dex */
    public interface AwemeQueryCallBack {
        void onBatchSuccess(HashMap<Long, Object> map);

        void onFailure(String str, String str2, String str3);

        void onSuccess(Object obj, long j);
    }

    /* loaded from: classes8.dex */
    public interface AwemeVideoPlayFragment {
        DialogFragment asDialogFragment();

        void setCallback(AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback);
    }

    /* loaded from: classes22.dex */
    public interface AwemeVideoPlayFragmentCallback {
        void onDismiss();

        void onPausePlay(String str, long j, String str2);

        void onPlayCompletedFirstTime(String str);

        void onPlayFailed(String str, String str2);

        void onPlaying(String str);

        void onRenderFirstFrame(String str);

        void onResumePlay(String str, String str2);

        void onShow();
    }

    /* loaded from: classes27.dex */
    public interface AwemeVideoPlayFragmentV2 {
        Fragment asFragment();

        void setCallback(AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback);

        void setPlayOnResume(boolean z);
    }

    boolean addPrivacyAgreeListener(C14NK c14nk);

    void appendBcmInfo(Map<String, Object> map, String str, Map<String, String> map2);

    void applyImageTemplateToLocal(String str, String str2, Map<String, String> map, C15B4 c15b4);

    void callRemoveRoom(String str);

    Boolean canShowPushPermissionGuide();

    void cancelVideoPublish(String str);

    int concatVideo(String[] strArr, String str);

    String createBtmId(String str, Object obj);

    Map<String, Object> createReportParams(String str, Object obj);

    LiveElderModeConfig elderModeConfig();

    void enterLiveChannel(Context context, Map<String, String> map, String str, Bundle bundle, boolean z, boolean z2, LiveTabForceRefreshStyle liveTabForceRefreshStyle);

    String getBtmIdByWidget(String str);

    String getCurrentUserAddress(Object obj, String str, int i);

    Map<String, String> getEcomExtraLogParams(String str, Map<String, String> map, View view);

    void getFollowStatusFromIMDB(String str, String str2, String str3, Function1<Pair<Integer, Integer>, Void> function1);

    InterfaceC1862307Ba getLiveLargeFontService();

    AwemeVideoPlayFragment getLivePureVideoPlayFragment(Object obj, Context context, long j, int i);

    AwemeVideoPlayFragmentV2 getLivePureVideoPlayFragmentV2(Object obj, int i, Context context, long j);

    AwemeCustomPureVideoPlayerView getLivePureVideoPlayerView(Context context, int i, int i2, long j);

    Pair<Integer, String> getLivePushOpenType();

    InterfaceC631680OjL getMsManager();

    DialogFragment getPoiSearchModalDialog(Context context, C954330apg c954330apg, InterfaceC1448270ngM interfaceC1448270ngM);

    List<BaseEmoji> getRecommendEmojiList();

    String getSourceBtmToken2Schema(View view, JSONObject jSONObject);

    JSONObject getTTWebViewPerfTiming(WebView webView);

    boolean hasCachedView(String str, int i);

    boolean hasCellularPermission();

    boolean isEnablePersonalRecommend();

    boolean isInAvCallFloatWindow();

    boolean isPadSplit();

    boolean isTTWebView();

    boolean isUserAgreePrivacyPolicy();

    void loadLynxSoLib(View view);

    Map<String, String> obtainEventParams(Map<String, String> map, View view);

    void onNetworkQualityChanged(int i, String str);

    void openAlbum(Activity activity, ArrayList<String> arrayList);

    void openEditAndPublishPage(C0KK3 c0kk3);

    void openSoloKtvSharePanel(Activity activity, Bundle bundle);

    ArrayList<JSONObject> parseIntent(Intent intent);

    void preloadTemplateResource(String str);

    Disposable queryAweme(long j, AwemeQueryCallBack awemeQueryCallBack);

    Disposable queryBatchAweme(List<Long> list, AwemeQueryCallBack awemeQueryCallBack);

    void registerCallStatusListener(InterfaceC20519615Ax interfaceC20519615Ax);

    void sendUrgeRequest(String str, List<String> list, String str2, Function1<String, Unit> function1);

    void setLinkMicFloatWindowState(boolean z);

    void showManagePoiDialog(Context context, boolean z, long j, DialogInterface.OnDismissListener onDismissListener);

    void soloKtvVideoSaveDraft(Context context, SoloKtvPublishModel soloKtvPublishModel, C15B3 c15b3);

    void soloKtvVideoSilentPublish(Context context, SoloKtvPublishModel soloKtvPublishModel, InterfaceC20848416bP interfaceC20848416bP);

    View tryGetPreLoadLiveLayouts(int i, String str, Activity activity, ViewGroup viewGroup, Boolean bool, Boolean bool2, LayoutInflater layoutInflater);

    void unregisterCallStatusListener(InterfaceC20519615Ax interfaceC20519615Ax);

    /* renamed from: com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness$-CC, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final /* synthetic */ class CC {
        public static String $default$getSourceBtmToken2Schema(IMiddlewareHostBusiness iMiddlewareHostBusiness, View view, JSONObject jSONObject) {
            return null;
        }

        public static JSONObject $default$getTTWebViewPerfTiming(IMiddlewareHostBusiness iMiddlewareHostBusiness, WebView webView) {
            return null;
        }

        public static boolean $default$isTTWebView(IMiddlewareHostBusiness iMiddlewareHostBusiness) {
            return false;
        }

        public static void $default$openAlbum(IMiddlewareHostBusiness iMiddlewareHostBusiness, Activity activity, ArrayList arrayList) {
        }

        public static ArrayList $default$parseIntent(IMiddlewareHostBusiness iMiddlewareHostBusiness, Intent intent) {
            return null;
        }

        public static void $default$updateLivePushOpen(IMiddlewareHostBusiness iMiddlewareHostBusiness, boolean z) {
        }
    }
}
