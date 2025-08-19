package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.router.interceptor.IInterceptor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.profile.IProfileService;
import com.ss.android.ugc.aweme.profile.PostSerialType;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.center.EntryScene;
import com.ss.android.ugc.aweme.profile.center.IEntryItem;
import com.ss.android.ugc.aweme.profile.model.FollowBackGuideParams;
import com.ss.android.ugc.aweme.profile.model.NewUserCount;
import com.ss.android.ugc.aweme.profile.model.PanelParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.IUserPresenter;
import com.ss.android.ugc.aweme.profile.service.IAvatarService;
import com.ss.android.ugc.aweme.profile.ui.AwemeListFragment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.viewmodel.Resource;
import com.ss.ugc.aweme.CoverTopLeftCorner;
import com.ss.ugc.aweme.ProfileNewFollowerNotice;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Fk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19512111Fk implements IProfileService {
    public static final C19512111Fk LIZIZ = new C19512111Fk();
    public final /* synthetic */ IProfileService LIZ = ProfileServiceImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final Class<?> addProfileTabInMain() {
        return this.LIZ.addProfileTabInMain();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void appendCoreMobParam(String str, C03B7 eventParam, FeedParam feedParam, int i) {
        Intrinsics.checkNotNullParameter(eventParam, "eventParam");
        this.LIZ.appendCoreMobParam("", eventParam, feedParam, i);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final IAvatarService avatarService() {
        return this.LIZ.avatarService();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean canShowAwemeInWhiteList(Aweme aweme) {
        return this.LIZ.canShowAwemeInWhiteList(aweme);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void clearMarkJustFollowedFromFans() {
        this.LIZ.clearMarkJustFollowedFromFans();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC19284810Pz collectionFolderService() {
        return this.LIZ.collectionFolderService();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final Drawable createAlphaGradientDrawableV2(int i, int i2) {
        return this.LIZ.createAlphaGradientDrawableV2(i, i2);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    @Deprecated(message = "仅供老逻辑跳转DetailActivity使用，新逻辑请自己完成列表传递")
    public final AbstractC1023460cdB<Aweme, ?> createAwemeModel(List<? extends Aweme> list) {
        return this.LIZ.createAwemeModel(list);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final AbstractC1023460cdB<User, FollowerItemList> createFollowerFetchModel(String str, String str2) {
        return this.LIZ.createFollowerFetchModel(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC539640KzH createHeadUploadHelper(Activity activity, Fragment fragment, WeakHandler weakHandler, C0L02 c0l02) {
        return this.LIZ.createHeadUploadHelper(activity, fragment, weakHandler, c0l02);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final AbstractC194740110t createMoreSettingAdapter(Context context, List<? extends C19398410o7> items) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        return this.LIZ.createMoreSettingAdapter(context, items);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final C10VR createProfileMoreItemsAction(String viewType, C10VT helper, C19300110Vw moreItemContext) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(moreItemContext, "moreItemContext");
        return this.LIZ.createProfileMoreItemsAction(viewType, helper, moreItemContext);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void createProfileMoreListItems(List<String> viewList, ViewGroup container, C10VT helper, User user) {
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.LIZ.createProfileMoreListItems(viewList, container, helper, user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void createProfileMoreRectItems(List<String> viewList, ViewGroup container, C10VT helper, User user) {
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.LIZ.createProfileMoreRectItems(viewList, container, helper, user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final DialogFragment createProfileTabBatchDownloadFragment(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        return this.LIZ.createProfileTabBatchDownloadFragment(tabName);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final DialogFragment createProfileTabBatchManageFragment(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        return this.LIZ.createProfileTabBatchManageFragment(tabName);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final PublishCallback createPublishCallback() {
        return this.LIZ.createPublishCallback();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final AbstractC19405910pK createSearchIMUserViewHolder(LifecycleOwner owner, ViewGroup parent, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.LIZ.createSearchIMUserViewHolder(owner, parent, i, bundle);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC1571210qse createSelectCityPopWindow(Activity activity) {
        return this.LIZ.createSelectCityPopWindow(activity);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC1277160jEN createUpdateUserInfoTimeWatcher() {
        return this.LIZ.createUpdateUserInfoTimeWatcher();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean disableProfileVisitor() {
        return this.LIZ.disableProfileVisitor();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void doLandingToProfile(FragmentActivity activity, Intent intent, TabRouteConfig routeConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        this.LIZ.doLandingToProfile(activity, intent, routeConfig);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void downloadVideo(String str, Activity activity, String str2, Video video, Function1<? super String, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.downloadVideo(str, activity, "", video, function1, function0);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void ecomImEvent(String eventName, User user, String str, View view) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ.ecomImEvent(eventName, user, "middle_page", view);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final View fetchLayout(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.fetchLayout(context, i);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final C0VVC getAccountService() {
        return this.LIZ.getAccountService();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final BaseAdapter<Aweme> getAwemeAdapter(FragmentActivity fragmentActivity, boolean z, int i, InterfaceC1477705jg onAwemeClickListener, InterfaceC869940Xxl<? extends RecyclerView.ViewHolder> onViewAttachedToWindowListener, String str, String str2, boolean z2) {
        Intrinsics.checkNotNullParameter(onAwemeClickListener, "onAwemeClickListener");
        Intrinsics.checkNotNullParameter(onViewAttachedToWindowListener, "onViewAttachedToWindowListener");
        return this.LIZ.getAwemeAdapter(fragmentActivity, z, i, onAwemeClickListener, onViewAttachedToWindowListener, "", "", true);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC1091930ePc getAwemeApi() {
        return this.LIZ.getAwemeApi();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final AbstractC1023460cdB<Aweme, FeedItemList> getAwemeModel(AwemeListFragment.AwemeListCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return this.LIZ.getAwemeModel(category);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final AbstractC1023460cdB<Aweme, FeedItemList> getAwemeModel(List<? extends Aweme> list, String str, String str2, boolean z) {
        return this.LIZ.getAwemeModel(list, str, str2, false);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final AbstractC1023460cdB<Aweme, FeedItemList> getAwemeModel(List<? extends Aweme> list, String str, String str2, boolean z, String str3) {
        return this.LIZ.getAwemeModel(list, str, str2, true, str3);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final AbstractC1023460cdB<Aweme, FeedItemList> getAwemeModel(List<? extends Aweme> list, String str, String str2, boolean z, String str3, String str4) {
        return this.LIZ.getAwemeModel(list, str, str2, true, null, "17");
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC19302410Wt getBlockService() {
        return this.LIZ.getBlockService();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC19298310Ve getBlockUserPresenter(int i) {
        return this.LIZ.getBlockUserPresenter(i);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final String getBrowseRecordPermissionCommentPanelDesc() {
        return this.LIZ.getBrowseRecordPermissionCommentPanelDesc();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final String getBrowseRecordPermissionSwitchDesc() {
        return this.LIZ.getBrowseRecordPermissionSwitchDesc();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final IInterceptor getCardEntryRouterInterceptor() {
        return this.LIZ.getCardEntryRouterInterceptor();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final String getCollectViewTabName(Object obj) {
        return this.LIZ.getCollectViewTabName(obj);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final ImageRequest getCoverImageRequest(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.getCoverImageRequest(aweme);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final CoverTopLeftCorner getCoverTopLeftCorner(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.getCoverTopLeftCorner(aweme);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final IEntryItem getDefaultEntryItem(EntryScene scene, int i) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.getDefaultEntryItem(scene, i);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC801690VQe getEasySwitchAccountData(Function5<? super C806850VeC, ? super List<C806850VeC>, ? super Set<C801500VPl>, ? super Map<String, Triple<Long, Boolean, Integer>>, ? super Boolean, Unit> onDataUpdateListener) {
        Intrinsics.checkNotNullParameter(onDataUpdateListener, "onDataUpdateListener");
        return this.LIZ.getEasySwitchAccountData(onDataUpdateListener);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC1145930foi getEditAvatarNameDialogService() {
        return this.LIZ.getEditAvatarNameDialogService();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final RecyclerView.Adapter<?> getEnterpriseChallengeAdapter(boolean z, Activity activity, List<? extends Challenge> list, InterfaceC1350000l7r interfaceC1350000l7r) {
        return this.LIZ.getEnterpriseChallengeAdapter(false, activity, list, interfaceC1350000l7r);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final AbstractC856610XcG getFamiliarProfileGuideFillFlowTask(String tag, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.LIZ.getFamiliarProfileGuideFillFlowTask(tag, str, str2, z);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final QUIModule getFeedBottomCollectModule() {
        return this.LIZ.getFeedBottomCollectModule();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final QIPresenter getFeedCollectPresenter(InterfaceC792710UwU interfaceC792710UwU) {
        return this.LIZ.getFeedCollectPresenter(interfaceC792710UwU);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final AbstractC19287710Rc getFireFoxFragment() {
        return this.LIZ.getFireFoxFragment();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final int getFollowFromPre(Object obj) {
        return this.LIZ.getFollowFromPre(obj);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final ProfileNewFollowerNotice getFollowerNotice() {
        return this.LIZ.getFollowerNotice();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final AbstractC856610XcG getIMProfileGuideFillFlowTask(String str, String str2, String str3, boolean z) {
        return this.LIZ.getIMProfileGuideFillFlowTask("notice_tab", "message", "enter_homepage_message", true);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC853830XUs getIProfileDotManager() {
        return this.LIZ.getIProfileDotManager();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final int getLastFollowerCount(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return this.LIZ.getLastFollowerCount(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final int getLastFollowingCount(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return this.LIZ.getLastFollowingCount(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final int getLastNewHtsGreetCount(User user) {
        return this.LIZ.getLastNewHtsGreetCount(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final int getLastNewVisitorCount(User user) {
        return this.LIZ.getLastNewVisitorCount(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final BaseComponentGroup<? extends ViewModel> getMFProfileComponentGroup() {
        return this.LIZ.getMFProfileComponentGroup();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final BaseComponent<? extends ViewModel> getMPFPreloadProfileComponent() {
        return this.LIZ.getMPFPreloadProfileComponent();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final BaseComponentGroup<? extends ViewModel> getMPFProfileComponentGroup() {
        return this.LIZ.getMPFProfileComponentGroup();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final BaseComponent<? extends ViewModel> getMPFProfileDotComponent() {
        return this.LIZ.getMPFProfileDotComponent();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final BaseComponent<? extends ViewModel> getMPFProfileTabClickComponent() {
        return this.LIZ.getMPFProfileTabClickComponent();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC1017790cU2 getMainActivityProfileAsyncInflater(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.getMainActivityProfileAsyncInflater(activity);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final int getMainTopLeftScanShadowDarkImageResource() {
        return this.LIZ.getMainTopLeftScanShadowDarkImageResource();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final int getMainTopLeftScanShadowImageResource() {
        return this.LIZ.getMainTopLeftScanShadowImageResource();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final int getMessageProfile() {
        return this.LIZ.getMessageProfile();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final QIPresenter getMusicCardCollectPresenter() {
        return this.LIZ.getMusicCardCollectPresenter();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC19266010It getOrderCenterManager() {
        return this.LIZ.getOrderCenterManager();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final String getPcGuideSchema() {
        return this.LIZ.getPcGuideSchema();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final List<Aweme> getPostCacheFeedItemList() {
        return this.LIZ.getPostCacheFeedItemList();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final PostSerialType getPostCacheSerialType() {
        return this.LIZ.getPostCacheSerialType();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final Fragment getPostCollectInfoFragment(Aweme aweme, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return this.LIZ.getPostCollectInfoFragment(aweme, bundle);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final C1052850dOa getPostLocalStoreType() {
        return this.LIZ.getPostLocalStoreType();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final LegoTask getPreloadProfileClass() {
        return this.LIZ.getPreloadProfileClass();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC803270VWg getProfileApi() {
        return this.LIZ.getProfileApi();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final Intent getProfileCollectionPageIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.getProfileCollectionPageIntent(context);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final List<BaseComponent<ViewModel>> getProfileComponents() {
        return this.LIZ.getProfileComponents();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC1975107hi getProfileExperiment() {
        return this.LIZ.getProfileExperiment();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final C0XZE getProfileLargeFontModeUtil() {
        return this.LIZ.getProfileLargeFontModeUtil();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final C1052850dOa getProfileLocalStoreType() {
        return this.LIZ.getProfileLocalStoreType();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC19299710Vs getProfileMoreItemViewModel(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return this.LIZ.getProfileMoreItemViewModel(fragment);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final Class<? extends CommonPageFragment> getProfilePageClass() {
        return this.LIZ.getProfilePageClass();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final int getProfilePopupLocationDrawable() {
        return this.LIZ.getProfilePopupLocationDrawable();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final AbstractC1023460cdB<Aweme, FeedItemList> getProfilePostAwemeModel(String str, String str2, boolean z, int i) {
        return this.LIZ.getProfilePostAwemeModel(str, str2, z, i);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC19396510no getProfilePreloadManager() {
        return this.LIZ.getProfilePreloadManager();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC414170G5s getProfilePushSettingManager() {
        return this.LIZ.getProfilePushSettingManager();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final IInterceptor getProfileSchemaInterceptor() {
        return this.LIZ.getProfileSchemaInterceptor();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC20341614br getProfileSyncHelper() {
        return this.LIZ.getProfileSyncHelper();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final View getProfileTabEmptyStatusView(Context context, User user) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.getProfileTabEmptyStatusView(context, user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final IInterceptor getProfileUserActivityPreloadInterceptor() {
        return this.LIZ.getProfileUserActivityPreloadInterceptor();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC2264241Dd5 getProfileWeakPostAbility() {
        return this.LIZ.getProfileWeakPostAbility();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC5697023w getProfileYellowPointUtils() {
        return this.LIZ.getProfileYellowPointUtils();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final Object getPushSettingCallback() {
        return this.LIZ.getPushSettingCallback();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final C10GO getQuickCollectPopupWindowHorizontal(PanelParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZ.getQuickCollectPopupWindowHorizontal(param);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final C10GO getQuickCollectPopupWindowVertical(PanelParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZ.getQuickCollectPopupWindowVertical(param);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC2264181Dcz getRecordAbility() {
        return this.LIZ.getRecordAbility();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final int getSetCoverActionIconResId(Aweme aweme, NewFaceSticker newFaceSticker) {
        return this.LIZ.getSetCoverActionIconResId(aweme, null);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final String getTabNameByType(int i) {
        return this.LIZ.getTabNameByType(0);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final View getUserInfoBelowHeadView(Context context, int i, User user) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.getUserInfoBelowHeadView(context, i, user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC19331810dN getUserProfileTaskManager() {
        return this.LIZ.getUserProfileTaskManager();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean handleScannedUserProfileUrl(String qrCode, RenamedArrayMap<String, Object> paramsMap) {
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        return this.LIZ.handleScannedUserProfileUrl(qrCode, paramsMap);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isBrowseRecordBarrageEnabled() {
        return this.LIZ.isBrowseRecordBarrageEnabled();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isDouyinOfficialEffectArtist(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return this.LIZ.isDouyinOfficialEffectArtist(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isEffectArtist(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return this.LIZ.isEffectArtist(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isEnableProfileEmptyStatusUIOptExp() {
        return this.LIZ.isEnableProfileEmptyStatusUIOptExp();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isFollowerCountNotAvailable(User user) {
        return this.LIZ.isFollowerCountNotAvailable(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isFollowerNoticeExperimentEnable() {
        return this.LIZ.isFollowerNoticeExperimentEnable();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isFollowingCountNotAvailable(User user) {
        return this.LIZ.isFollowingCountNotAvailable(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isFromGeneralSearchOutflow(Object obj) {
        return this.LIZ.isFromGeneralSearchOutflow(obj);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isInMainPageProfile(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.isInMainPageProfile(activity);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isInstalledCardEntry(int i, User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return this.LIZ.isInstalledCardEntry(i, user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isLandingToProfile(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return this.LIZ.isLandingToProfile(intent);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isMyProfileFragment(Object obj) {
        return this.LIZ.isMyProfileFragment(obj);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isProfileFeedBottomCollectView(Object obj) {
        return this.LIZ.isProfileFeedBottomCollectView(obj);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isProfileTabShowing() {
        return this.LIZ.isProfileTabShowing();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isShootDraftMixed() {
        return this.LIZ.isShootDraftMixed();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isShowUpdateUserInfoDialog(boolean z) {
        return this.LIZ.isShowUpdateUserInfoDialog(z);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isShownCardEntry(int i, User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return this.LIZ.isShownCardEntry(14, user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isSlideSceneRequestOptEnable() {
        return this.LIZ.isSlideSceneRequestOptEnable();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isUnwatchedCollectionVideo(Aweme aweme) {
        return this.LIZ.isUnwatchedCollectionVideo(aweme);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean isUserProfileActivity(Object obj) {
        return this.LIZ.isUserProfileActivity(obj);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void jumpToAvatarWithoutView(Activity from, Bundle bundle) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ.jumpToAvatarWithoutView(from, bundle);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void loadImageFromGeckoAsyncForProfile(String str, String str2, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.loadImageFromGeckoAsyncForProfile("profile", "visitor_func_off.png", view);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void loadPostCacheFile() {
        this.LIZ.loadPostCacheFile();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void markFamiliarRecommendInterest() {
        this.LIZ.markFamiliarRecommendInterest();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void markFollowerNoticeRead(String str, String str2) {
        this.LIZ.markFollowerNoticeRead(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void markJustFollowedFromFans(String str) {
        this.LIZ.markJustFollowedFromFans(str);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void markJustFollowedFromVideo(Aweme aweme, String str) {
        this.LIZ.markJustFollowedFromVideo(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void markPostTabSerialStyleGuideShown() {
        this.LIZ.markPostTabSerialStyleGuideShown();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final C1BT8 mateGuideService() {
        return this.LIZ.mateGuideService();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void mobFollowFromRecommendCard(Aweme aweme, String str, String str2, int i, long j, String str3, String str4) {
        this.LIZ.mobFollowFromRecommendCard(aweme, str, str2, i, j, str3, str4);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean multiAccountReverseCloseEntrance() {
        return this.LIZ.multiAccountReverseCloseEntrance();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean multiAccountReverseCloseEntrance2() {
        return this.LIZ.multiAccountReverseCloseEntrance2();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean needCloudGameUIPreload() {
        return this.LIZ.needCloudGameUIPreload();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean needCollectsInfoWhenCollect() {
        return this.LIZ.needCollectsInfoWhenCollect();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean needLikeToCollectBtn(Aweme aweme, FeedParam param) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZ.needLikeToCollectBtn(aweme, param);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean needOpenCollectFolderPageBySchema(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.LIZ.needOpenCollectFolderPageBySchema(uri);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean needRedirectToCollectionPage(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.LIZ.needRedirectToCollectionPage(uri);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean needShowAddMateButton(User user) {
        return this.LIZ.needShowAddMateButton(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean needShowCompleteProfileGuideBar() {
        return this.LIZ.needShowCompleteProfileGuideBar();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC2201201Ayh newAvatarPresenter() {
        return this.LIZ.newAvatarPresenter();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final DialogFragment newProfileEditLocationFragmentInstance(String str, String str2, Function1<? super String, Unit> onLocationSelected) {
        Intrinsics.checkNotNullParameter(onLocationSelected, "onLocationSelected");
        return this.LIZ.newProfileEditLocationFragmentInstance("", str2, onLocationSelected);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC19362810iN newProfileTagLayoutManager(LinearLayout profileTagContainer, int i, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(profileTagContainer, "profileTagContainer");
        return this.LIZ.newProfileTagLayoutManager(profileTagContainer, i, z, z2, z3);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final IUserPresenter newUserPresenter() {
        return this.LIZ.newUserPresenter();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void notifyUserTabChange(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ.notifyUserTabChange(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void onFeedItemUnselected() {
        this.LIZ.onFeedItemUnselected();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void onMyProfileFragmentBottomTabClick(Object obj, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.onMyProfileFragmentBottomTabClick(obj, activity);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void openEcomImPage(View view, User user) {
        this.LIZ.openEcomImPage(view, user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC2330151G2w parseProfileLocationWrapperV3(Context context, List<C1327980kYL> location) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.LIZ.parseProfileLocationWrapperV3(context, location);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void preloadEcomMyProfile(Function1<? super Unit, Unit> preloadConfig) {
        Intrinsics.checkNotNullParameter(preloadConfig, "preloadConfig");
        this.LIZ.preloadEcomMyProfile(preloadConfig);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void preloadMyProfile(FragmentActivity fragmentActivity) {
        this.LIZ.preloadMyProfile(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void preloadProfile(FragmentActivity activity, String pageName) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ.preloadProfile(activity, pageName);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final List<Class<?>> preloadProfileClass() {
        return this.LIZ.preloadProfileClass();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final FeedItemList preloadUserPostList(String str, String str2, int i, String str3) {
        return this.LIZ.preloadUserPostList(str, str2, i, str3);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void preloadView(FragmentActivity fragmentActivity) {
        this.LIZ.preloadView(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final C10DZ profileOutExpService() {
        return this.LIZ.profileOutExpService();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void profilePostAwemeSendRequest(BaseListPresenter<AbstractC1023460cdB<Aweme, FeedItemList>> baseListPresenter, int i, String str, int i2, String str2) {
        this.LIZ.profilePostAwemeSendRequest(baseListPresenter, 1, str, i2, str2);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean profileVisitorSwitchAutoOff(User user) {
        return this.LIZ.profileVisitorSwitchAutoOff(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void queryProfileResponseWithDoubleId(Handler handler, String str, String str2, String str3, int i, int i2) {
        this.LIZ.queryProfileResponseWithDoubleId(handler, str, str2, null, i, -1);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void queryProfileWithId(Handler handler, String str, int i) {
        this.LIZ.queryProfileWithId(handler, str, 0);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final User queryUser(String url, boolean z, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.LIZ.queryUser(url, false, null);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void recordAnchorAction(String aid, int i, int i2) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ.recordAnchorAction(aid, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void recordLiveComponentAction(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ.recordLiveComponentAction(eventName, map);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void recoverCurStatusBarFontColor(Activity activity) {
        this.LIZ.recoverCurStatusBarFontColor(activity);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void refreshUserProfile(Integer num) {
        this.LIZ.refreshUserProfile(num);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final List<Class<? extends IDLXBridgeMethod>> registerProfileModuleXBridge() {
        return this.LIZ.registerProfileModuleXBridge();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void removeFollower(LifecycleOwner lifecycleOwner, String str, String str2, Consumer<BaseResponse> onNext, Consumer<Throwable> onError) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.LIZ.removeFollower(lifecycleOwner, str, str2, onNext, onError);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void removeFollowerDelegate(LifecycleOwner lifecycleOwner, User user, Consumer<BaseResponse> onNext, Consumer<Throwable> onError) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.LIZ.removeFollowerDelegate(lifecycleOwner, user, onNext, onError);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void reportPandaMonitorOnBackground(boolean z) {
        this.LIZ.reportPandaMonitorOnBackground(true);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void requestNewUserCount(MutableLiveData<Resource<NewUserCount>> mNewUserCountData, int i) {
        Intrinsics.checkNotNullParameter(mNewUserCountData, "mNewUserCountData");
        this.LIZ.requestNewUserCount(mNewUserCountData, 1);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void sendUrgeRequest(String uid, List<String> urgeType, String scene, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(urgeType, "urgeType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.sendUrgeRequest(uid, urgeType, scene, function1);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void showBigCollectAni(View view, Aweme aweme, Activity activity) {
        this.LIZ.showBigCollectAni(view, aweme, activity);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void showBlockSeeMeDialog(Context context, User user, WeakHandler weakHandler, DialogInterface.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener, String enterFrom, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(weakHandler, "weakHandler");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.showBlockSeeMeDialog(context, user, weakHandler, null, null, enterFrom, 3);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void showBlockSeeMeDialogForCustom(Context context, User user, WeakHandler weakHandler, DialogInterface.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener, C10WS requestPara) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(weakHandler, "weakHandler");
        Intrinsics.checkNotNullParameter(requestPara, "requestPara");
        this.LIZ.showBlockSeeMeDialogForCustom(context, user, weakHandler, null, null, requestPara);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void showCancelFollowPrivateAccountDialog(Context context, Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.showCancelFollowPrivateAccountDialog(context, callback);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void showFollowBackDialog(FollowBackGuideParams followBackGuideParams) {
        Intrinsics.checkNotNullParameter(followBackGuideParams, "followBackGuideParams");
        this.LIZ.showFollowBackDialog(followBackGuideParams);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean showProfileVisitorSwitch(User user, boolean z) {
        return this.LIZ.showProfileVisitorSwitch(user, z);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean showRemindUserCompleteProfileDialogAfterFollow(Context context, String str, String str2, User user, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        return this.LIZ.showRemindUserCompleteProfileDialogAfterFollow(context, str, "follow", user, i);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void showSearchSchoolDialog(Activity activity, InterfaceC19396310nm interfaceC19396310nm, String str) {
        this.LIZ.showSearchSchoolDialog(activity, interfaceC19396310nm, str);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void showUpdateUserDialogIfNeeded(Activity activity, InterfaceC2201201Ayh interfaceC2201201Ayh, Fragment fragment, boolean z) {
        this.LIZ.showUpdateUserDialogIfNeeded(activity, interfaceC2201201Ayh, null, false);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final Observable<String> startChooseAvatar(FragmentActivity activity, String targetDir) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(targetDir, "targetDir");
        return this.LIZ.startChooseAvatar(activity, targetDir);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void storeNewHtsGreetCount(User user, int i) {
        this.LIZ.storeNewHtsGreetCount(user, 0);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void storeNewVisitorCount(User user, int i) {
        this.LIZ.storeNewVisitorCount(user, 0);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void storePostSerialType(PostSerialType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.storePostSerialType(type);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final InterfaceC2253061D0j storyTabService() {
        return this.LIZ.storyTabService();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean supportDarkMode() {
        return this.LIZ.supportDarkMode();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void syncAwemeItemToManager(FeedItemList data, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.syncAwemeItemToManager(data, false, 38, i2);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void syncDetailFeedWithProfile(String uid, String startAwemeId, List<Aweme> list, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(startAwemeId, "startAwemeId");
        this.LIZ.syncDetailFeedWithProfile(uid, startAwemeId, null, 6);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void toProfilePageFragment(Object obj, boolean z, String str) {
        this.LIZ.toProfilePageFragment(obj, z, str);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void tryReportCountMismatch(String eventName, String str, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ.tryReportCountMismatch(eventName, "enter_second_page", i, i2, true);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void updateLocalCollectFolderCache(List<FavoritesFolderInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ.updateLocalCollectFolderCache(list);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void updateProfileActivityEntranceVisibility(Fragment current) {
        Intrinsics.checkNotNullParameter(current, "current");
        this.LIZ.updateProfileActivityEntranceVisibility(current);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final Single<BaseResponse> updateSettingItem(String field, int i) {
        Intrinsics.checkNotNullParameter(field, "field");
        return this.LIZ.updateSettingItem(field, i);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void updateTabLock(Fragment fragment, int i, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ.updateTabLock(fragment, 38, z);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final void userConfirmPrivacyDialog() {
        this.LIZ.userConfirmPrivacyDialog();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final String userUrl(String str, String str2, String str3, int i) {
        return this.LIZ.userUrl(str, str2, null, 0);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public final boolean willShowTab(User user, int i) {
        return this.LIZ.willShowTab(user, i);
    }
}
