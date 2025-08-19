package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Deprecated;

/* renamed from: X.0JWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC497690JWy {
    void bindMobile(Activity activity, String str, Bundle bundle, C0JXP c0jxp);

    boolean bindServiceIsisToutiaoBind();

    boolean canSetGeoFencing();

    int getAccountLogoutConstant();

    Intent getAuthorizeActivityStartIntent(AppCompatActivity appCompatActivity);

    void getCrossPlatformActivity(AppCompatActivity appCompatActivity);

    User getCurUser();

    String getCurrentSecUserID();

    C0TIK getCurrentUser();

    String getCurrentUserID();

    boolean getIsPublishSyncToToutiaoCache();

    void getOriginalStandardActivity(AppCompatActivity appCompatActivity, String str);

    String getSDKVersion();

    String getSessionKey();

    int getSyncTTCache();

    String getUserTTToken();

    boolean getVideoSyncOpenSyncCache();

    String getXTTToken();

    boolean isBindToutiao();

    boolean isChildrenMode();

    boolean isEActivityUser();

    @Deprecated(message = "工具线内部收敛到CreativeLoginDSL")
    boolean isLogin();

    boolean isNewUser();

    boolean isOverSeaUser();

    boolean isSecret();

    boolean isTeenModeOn();

    @Deprecated(message = "工具线内部收敛到CreativeLoginDSL")
    void login(Context context, String str, String str2, Bundle bundle, InterfaceC497820JXl interfaceC497820JXl);

    boolean needBindPhone();

    void openSyncToutiaoSwitch(AppCompatActivity appCompatActivity);

    void openSyncToutiaoSwitchNotToast(Context context);

    void outOpenSyncToutiaoSwitchNotToast(Context context);

    C0TIK queryUser(String str, String str2);

    void registerLoginOrLogoutListener(InterfaceC500130Jce interfaceC500130Jce);

    void setAuthorzieBindResultNull();

    void setIsOldUser(boolean z);

    void setIsPublishSyncToToutiaoCache(boolean z);

    void setVideoSyncOpenSyncCache(boolean z);

    boolean shouldSyncToToutiao();

    void unregisterLoginOrLogoutListener(InterfaceC500130Jce interfaceC500130Jce);

    void updateCurHideSearch(boolean z);

    void userServiceQueryUser();
}
