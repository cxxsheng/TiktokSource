package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.uikit.base.IComponent;
import com.bytedance.router.interceptor.IInterceptor;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.lab.IDouLabService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.IPushFollowerCommentUtils;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.param.DiggControlParam;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.services.IPushSettingManager;
import com.ss.android.ugc.aweme.setting.services.ISettingService;
import com.ss.android.ugc.aweme.setting.services.IVerifyActionManager;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Imx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397761Imx implements ISettingService {
    public static final C2397761Imx LIZIZ = new C2397761Imx();
    public final /* synthetic */ ISettingService LIZ = SettingServiceImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void cachePushSettings(PushSettings pushSettings) {
        this.LIZ.cachePushSettings(pushSettings);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean canReadClipBoard() {
        return this.LIZ.canReadClipBoard();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void changeAlbumScanPermissionSettingTo(boolean z) {
        this.LIZ.changeAlbumScanPermissionSettingTo(z);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final Observable<BaseResponse> changeExifPermissionSettingTo(boolean z) {
        return this.LIZ.changeExifPermissionSettingTo(z);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean clipboardCloseDisplay() {
        return this.LIZ.clipboardCloseDisplay();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean clipboardNoDisplay() {
        return this.LIZ.clipboardNoDisplay();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean clipboardOpenDisplay() {
        return this.LIZ.clipboardOpenDisplay();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final ISettingControlItemDialog createSettingControlItemDialog(Activity activity, int i, List<ItemData> itemData, Integer num, DiggControlParam diggControlParam, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        return this.LIZ.createSettingControlItemDialog(activity, i, itemData, num, diggControlParam, str);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final PushSettings fetchUserSettings() {
        return this.LIZ.fetchUserSettings();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final C0XSN getActivityRouterUtils() {
        return this.LIZ.getActivityRouterUtils();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean getAlbumScanPermissionEnable() {
        return this.LIZ.getAlbumScanPermissionEnable();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final int getCollectPushEnable() {
        return this.LIZ.getCollectPushEnable();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final EffectInfo getColorEffectSettings() {
        return this.LIZ.getColorEffectSettings();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final int getCommentFollowThemeType() {
        return this.LIZ.getCommentFollowThemeType();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final String getCommunityGuidelinesSchema() {
        return this.LIZ.getCommunityGuidelinesSchema();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final Class<? extends Activity> getDiskManagerClass() {
        return this.LIZ.getDiskManagerClass();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final IDouLabService getDouLabService() {
        return this.LIZ.getDouLabService();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final Intent getDouYinSettingNewVersionActivityIntent(FragmentActivity fragmentActivity) {
        return this.LIZ.getDouYinSettingNewVersionActivityIntent(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final BottomSheetDialogFragment getEnableImGuideBottomSheet(ChatPermission chatPermission) {
        return this.LIZ.getEnableImGuideBottomSheet(chatPermission);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final String getFavoriteSettingText(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.getFavoriteSettingText(context);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final String getFavoriteSettingTitle(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.getFavoriteSettingTitle(context);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final String getHasHelpDeskEntranceSettingsUrl() {
        return this.LIZ.getHasHelpDeskEntranceSettingsUrl();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean getIMOfflinePushCheckStatus() {
        return this.LIZ.getIMOfflinePushCheckStatus();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final InterfaceC820910W2c getLoadingController() {
        return this.LIZ.getLoadingController();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final Dialog getLoadingStatusDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.getLoadingStatusDialog(context);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final IPushFollowerCommentUtils getPushFollowerCommentUtils() {
        return this.LIZ.getPushFollowerCommentUtils();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final PushSettings getPushSettingsCache() {
        return this.LIZ.getPushSettingsCache();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final IPushSettingManager getPushSettingsManager() {
        return this.LIZ.getPushSettingsManager();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void getQuickTeenSettingValue() {
        this.LIZ.getQuickTeenSettingValue();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final List<IInterceptor> getRouterInterceptors() {
        return this.LIZ.getRouterInterceptors();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final int getSearchSimilarSwitchStatus() {
        return this.LIZ.getSearchSimilarSwitchStatus();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final BottomSheetDialog getSettingControlItemDialog(Activity activity, int i, Integer num, DiggControlParam param, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZ.getSettingControlItemDialog(activity, i, null, param, "video_like_list");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void getSettingValue(Function1<? super C1465105he, Void> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.getSettingValue(callback);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final int getThemeSwitchShowValue() {
        return this.LIZ.getThemeSwitchShowValue();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final String getUserInfoStr() {
        return this.LIZ.getUserInfoStr();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final IVerifyActionManager getVerifyActionManager() {
        return this.LIZ.getVerifyActionManager();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean handleOuterTestScheme(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.handleOuterTestScheme(context, uri);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean hasFrequentlyVisitedPermission() {
        return this.LIZ.hasFrequentlyVisitedPermission();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean hasImageCommentSavedPermission() {
        return this.LIZ.hasImageCommentSavedPermission();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean hasViewHistoryPermission() {
        return this.LIZ.hasViewHistoryPermission();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean hasViewLiveHistoryPermission() {
        return this.LIZ.hasViewLiveHistoryPermission();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean isExifPermissionSwitchOn() {
        return this.LIZ.isExifPermissionSwitchOn();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean isIMOfflinePushOpen() {
        return this.LIZ.isIMOfflinePushOpen();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean isLoginAuthLoadingDialog(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        return this.LIZ.isLoginAuthLoadingDialog(dialog);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean isNotificationEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.isNotificationEnabled(context);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean isQuickTeenDialogOpen() {
        return this.LIZ.isQuickTeenDialogOpen();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean isUserWithPlayHistory() {
        return this.LIZ.isUserWithPlayHistory();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void landingFromSearch(IComponent iComponent, FrameLayout frameLayout, Intent intent) {
        this.LIZ.landingFromSearch(iComponent, frameLayout, intent);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void mobImPushDetailEvent(String str, boolean z) {
        this.LIZ.mobImPushDetailEvent("privacy_setting", z);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void mobPushEvent(String tag, boolean z, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.mobPushEvent(tag, z, "message");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void openDouPlus(Context context) {
        this.LIZ.openDouPlus(context);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void openShareBackFlowSettingDialog(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.openShareBackFlowSettingDialog(scene);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean openVideoHistoryNewPopWindow(Context context) {
        return this.LIZ.openVideoHistoryNewPopWindow(context);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final C2244551CmQ<C0G80<BaseResponse>, C0W6B> providePushSettingChangePresenter() {
        return this.LIZ.providePushSettingChangePresenter();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final C2244551CmQ<C0G80<PushSettings>, C0W5M> providePushSettingFetchPresenter() {
        return this.LIZ.providePushSettingFetchPresenter();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final C2244551CmQ<C0G80<BaseResponse>, C0W6N> provideShieldPresenter() {
        return this.LIZ.provideShieldPresenter();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void sendLikeVideoControlMobEvent(int i, int i2, String str) {
        this.LIZ.sendLikeVideoControlMobEvent(i, i2, "privacy_setting");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setCollectPushEnable(int i) {
        this.LIZ.setCollectPushEnable(i);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setIMOfflinePushValue(boolean z) {
        this.LIZ.setIMOfflinePushValue(z);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final BaseResponse setPushSettingItem(String field, int i) {
        Intrinsics.checkNotNullParameter(field, "field");
        return this.LIZ.setPushSettingItem(field, i);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setReplaceSeriesCover(int i) {
        this.LIZ.setReplaceSeriesCover(i);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setSearchSimilarSwitchValue(Context context, boolean z) {
        this.LIZ.setSearchSimilarSwitchValue(context, z);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setSeriesCoverUserDetected(int i) {
        this.LIZ.setSeriesCoverUserDetected(i);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final InterfaceC411460Fy1 setSettingChecker() {
        return this.LIZ.setSettingChecker();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final BaseResponse setSettings(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.setSettings(key, i);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setSimilarCommoditySwitchValue(Context context, boolean z) {
        this.LIZ.setSimilarCommoditySwitchValue(context, z);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void setState(boolean z) {
        this.LIZ.setState(false);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean shouldShowDouPlusEntry(User user) {
        return this.LIZ.shouldShowDouPlusEntry(user);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean shouldShowDouPlusHelper(User user) {
        return this.LIZ.shouldShowDouPlusHelper(user);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean shouldShowDouShopEntry(User user) {
        return this.LIZ.shouldShowDouShopEntry(user);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean shouldShowThemeSettingGuide() {
        return this.LIZ.shouldShowThemeSettingGuide();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final Dialog showNoticeSettingWhenChangeDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.showNoticeSettingWhenChangeDialog(context);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final Dialog showNoticeSettingWhenChangeDialog(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.showNoticeSettingWhenChangeDialog(context, str);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final boolean showOrNot() {
        return this.LIZ.showOrNot();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void showThemeSettingGuide(FragmentManager fragmentManager, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.showThemeSettingGuide(fragmentManager, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final DialogFragment showThemeSettingGuideByPopViewManager(FragmentManager fragmentManager, String str) {
        return this.LIZ.showThemeSettingGuideByPopViewManager(fragmentManager, "message");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void startScrollAnimation(IComponent iComponent, ViewGroup viewGroup, RelativeLayout relativeLayout, boolean z, String str, boolean z2) {
        this.LIZ.startScrollAnimation(iComponent, viewGroup, relativeLayout, z, str, z2);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final BaseResponse syncSearchMobileSwitchStatus(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return this.LIZ.syncSearchMobileSwitchStatus(i, from);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void updateImPushShowDetail(boolean z, View imPushShowDetailView) {
        Intrinsics.checkNotNullParameter(imPushShowDetailView, "imPushShowDetailView");
        this.LIZ.updateImPushShowDetail(z, imPushShowDetailView);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingService
    public final void updatePushSettingsCache(PushSettings pushSettings) {
        Intrinsics.checkNotNullParameter(pushSettings, "pushSettings");
        this.LIZ.updatePushSettingsCache(pushSettings);
    }
}
