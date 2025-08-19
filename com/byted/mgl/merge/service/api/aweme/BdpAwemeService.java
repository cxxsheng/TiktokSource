package com.byted.mgl.merge.service.api.aweme;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthModel;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthPopupConfig;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionModel;
import com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.model.AwemeAccountInfo;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface BdpAwemeService extends IBdpService {

    public interface AuthResultCallBack {
        void onUserAuthorized(String str);

        void onUserDenied(boolean z);
    }

    /* loaded from: classes47.dex */
    public interface FetchBulletContentCallBack {
        void onFailed();

        void onSuccess(int i, Map<String, ?> map);
    }

    public interface FollowStatusListener {
        void onFollow(int i);
    }

    /* loaded from: classes48.dex */
    public interface GetAwemeAccountInfoListener {
        void onResponse(AwemeAccountInfo awemeAccountInfo);
    }

    public interface GetAwemeOfficialAccountInfoListener {
        void onResponse(AwemeOfficialAccountInfo awemeOfficialAccountInfo);
    }

    /* loaded from: classes43.dex */
    public interface IOperateSceneListener {
        void onResult(int i, String str);
    }

    /* loaded from: classes47.dex */
    public interface JoinFansGroupListener {
        void onError(int i, String str);

        void onSuccess(String str);
    }

    public interface JsEventCallback {
        void onReceiveJsEvent(String str, JSONObject jSONObject);
    }

    /* loaded from: classes14.dex */
    public interface UserInfoCallback {
        void onResult(String str, String str2, String str3);
    }

    void cacheShareScreenshotContent(String str, String str2, Bundle bundle);

    void checkFollowAwemeState(String str, String str2, FollowAwemeCallback followAwemeCallback);

    JSONArray fetchAwemeFriendsList(String str, int i);

    void fetchBulletContent(int i, int i2, Map<String, ?> map, FetchBulletContentCallBack fetchBulletContentCallBack);

    void followAwemeAccountWithOutJump(String str, String str2, int i, int i2, int i3, String str3, int i4, String str4, FollowStatusListener followStatusListener, String str5);

    void followDesignateAwemeUser(Activity activity, String str, FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback);

    void getAwemeAccountInfo(String str, String str2, GetAwemeAccountInfoListener getAwemeAccountInfoListener);

    void getAwemeOfficialAccountInfo(String str, String str2, GetAwemeOfficialAccountInfoListener getAwemeOfficialAccountInfoListener);

    boolean getChatGroupInfo(String str, GroupInfoCallback groupInfoCallback, BdpUserInfo bdpUserInfo);

    JSONObject getCjPaiInfo(Context context);

    String getGameDetailSchema(String str);

    boolean getIsNoNeedOpenSchemaMiddleActivity();

    String getMiniGameGiftIcon();

    String getMiniGameLoadingShow();

    int getPluginPreloadDelayOpt();

    void getUserInfo(String str, UserInfoCallback userInfoCallback);

    void handlePageEventListener(String str, boolean z, boolean z2, JsEventCallback jsEventCallback);

    void handlePageEventListenerInMainProcess(String str, boolean z, JsEventCallback jsEventCallback);

    boolean hasAwemeImpl();

    boolean hasPOILocationPermission(Context context);

    boolean isAwemeTeenMode();

    Boolean isColdBoot();

    boolean isNoNeedBdpTransferActivity();

    boolean isPad();

    boolean isSideMenuInMainPageSync();

    boolean isSupportAwemeAuthAbility();

    boolean joinChatGroup(Activity activity, String str, boolean z, JoinChatGroupCallback joinChatGroupCallback);

    boolean joinConversation(Map<String, String> map, JoinConversationCallback joinConversationCallback, Activity activity, BdpUserInfo bdpUserInfo);

    void joinFansGroup(boolean z, String str, String str2, String str3, boolean z2, JoinFansGroupListener joinFansGroupListener);

    void openAwemeUserProfile(Activity activity, String str, String str2, boolean z, boolean z2, OpenAwemeUserProfileCallback openAwemeUserProfileCallback);

    void openCardProfilePanel(Activity activity, String str, String str2, OnProfileCardOpenCallback onProfileCardOpenCallback);

    void openLiveAnchorPanel(Activity activity, String str, String str2, boolean z);

    void openSchema(Activity activity, String str, String str2, Function2<Boolean, String, Unit> function2, JSONObject jSONObject);

    void operateScene(String str, String str2, JSONObject jSONObject, IOperateSceneListener iOperateSceneListener);

    void rateAwemeOrder(Activity activity, String str, RateAwemeOrderCallback rateAwemeOrderCallback);

    void requestAuth(FragmentActivity fragmentActivity, String str, AuthResultCallBack authResultCallBack);

    void requestAuthCode(String str, List<String> list, String str2, RequestAuthCodeListener requestAuthCodeListener);

    void requestAuthScopeInfo(String str, AuthTickerRequestResult authTickerRequestResult, RequestAuthInfoListener requestAuthInfoListener);

    void requestAuthTicket(String str, List<String> list, RequestAuthTicketListener requestAuthTicketListener);

    void requestLynxPayment(Activity activity, String str, int i, String str2, String str3, String str4, RequestLynxPaymentCallback requestLynxPaymentCallback);

    void requestServerPermissions(Collection<String> collection, String str, String str2, Function1<MglServerPermissionModel, Unit> function1);

    void requestSubscribeServerPermissions(Collection<MglServerPermissionAuthModel> collection, String str, String str2, String str3, Function1<Boolean, Unit> function1);

    void sendAuthorLiveCastingPageChanged(String str, String str2);

    void sendPageEvent(String str, JSONObject jSONObject, boolean z);

    void sendPageEventInMainProcess(String str, JSONObject jSONObject);

    void setIsCanShowShareFlow(boolean z);

    void showAuth(FragmentActivity fragmentActivity, String str, AuthResultCallBack authResultCallBack);

    void showAuthDialog(Activity activity, MglServerPermissionAuthPopupConfig mglServerPermissionAuthPopupConfig, String str, String str2, Map<String, Object> map, OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener);

    void showAuthDialog(Activity activity, Collection<String> collection, String str, String str2, Map<String, Object> map, OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener);

    void showInvitePanel(Activity activity, HashMap<String, String> map, HashMap<String, String> map2, OnInvitePanelCallback onInvitePanelCallback);

    Boolean skipRealNameAuth();

    void tryShowEntranceBubble(String str, String str2, AwemeHomePageCaptionListener awemeHomePageCaptionListener);

    void tryShowEntranceCaption(String str, AwemeHomePageCaptionListener awemeHomePageCaptionListener);

    void tryShowEntranceGuideAnim(String str, String str2, AwemeHomePageSideBarEntryAnimListener awemeHomePageSideBarEntryAnimListener);

    boolean useMiniGameNewIcon();

    /* loaded from: classes40.dex */
    public enum IMUserMock {
        NICK_NAME("name"),
        AVATAR_SMALL("avatar_url"),
        SEC_UID("sec_uid"),
        IS_FRIEND("is_friend"),
        IS_FREQUENCY_CONTROL("is_frequency_control");

        public String value;

        public String value() {
            return this.value;
        }

        IMUserMock(String str) {
            this.value = str;
        }
    }

    public static class AuthTickerRequestResult {
        public final ScopesData normalScopesData;
        public final String ticket;

        public boolean canSkipConfirm() {
            return this.normalScopesData.canSkipConfirm;
        }

        public AuthTickerRequestResult(ScopesData scopesData, String str) {
            this.normalScopesData = scopesData;
            this.ticket = str;
        }
    }

    public static class ScopesData {
        public final boolean canSkipConfirm;
        public final List<String> scopeNames;

        public ScopesData(List<String> list, boolean z) {
            this.scopeNames = list;
            this.canSkipConfirm = z;
        }
    }

    /* loaded from: classes4.dex */
    public static class AwemeOfficialAccountInfo {
        public final String mAvatar;
        public final boolean mHasFollowed;
        public final String mName;

        public AwemeOfficialAccountInfo(String str, String str2, boolean z) {
            this.mName = str;
            this.mAvatar = str2;
            this.mHasFollowed = z;
        }
    }
}
