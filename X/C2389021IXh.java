package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.DetailFeedService;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.model.PrivacySettingParam;
import com.ss.android.ugc.aweme.detail.model.QueryAwemeDetailParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2389021IXh implements DetailFeedService {
    public static final C2389021IXh LIZIZ = new C2389021IXh();
    public final /* synthetic */ DetailFeedService LIZ = DetailFeedServiceImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void enterShareEditPage(Context context, Aweme aweme, C542300L8n noticeData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(noticeData, "noticeData");
        this.LIZ.enterShareEditPage(context, aweme, noticeData);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void exitDislikeMode(Context context, boolean z) {
        this.LIZ.exitDislikeMode(context, z);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Class<? extends FragmentActivity> getDetailActivityClass() {
        return this.LIZ.getDetailActivityClass();
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean getIsAutoNext(Fragment fragment, Aweme aweme) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return this.LIZ.getIsAutoNext(fragment, aweme);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Boolean getIsRedBgInCollectView(Object obj) {
        return this.LIZ.getIsRedBgInCollectView(obj);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Object getPersonalBottomNavigation() {
        return this.LIZ.getPersonalBottomNavigation();
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Class<? extends Activity> getSingleTaskDetailActivity() {
        return this.LIZ.getSingleTaskDetailActivity();
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final String getTabNameInCollectView(Object obj) {
        return this.LIZ.getTabNameInCollectView(obj);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final int getTopBarLayoutId() {
        return this.LIZ.getTopBarLayoutId();
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Class<? extends FragmentActivity> getUltraDetailActivityClass() {
        return this.LIZ.getUltraDetailActivityClass();
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void handleFilterAwemeInDetail(ViewGroup viewGroup, Aweme aweme) {
        this.LIZ.handleFilterAwemeInDetail(viewGroup, aweme);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isBtnCollectView(Object obj) {
        return this.LIZ.isBtnCollectView(obj);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isCoinPendantDisabled(Activity activity) {
        return this.LIZ.isCoinPendantDisabled(activity);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isDetailActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.isDetailActivity(context);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isDetailActivity(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return this.LIZ.isDetailActivity(className);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isLiveDetailActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.isLiveDetailActivity(context);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isNeedInterceptShakePushInDetail() {
        return this.LIZ.isNeedInterceptShakePushInDetail();
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isTopSearchBarShown(Context context, String str) {
        return this.LIZ.isTopSearchBarShown(context, str);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean isVideoAnalyzeShown(FeedParam feedParam, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.isVideoAnalyzeShown(feedParam, aweme);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void launchActivityUseScaleAnimForLive(Activity activity, Bundle bundle, View view) {
        this.LIZ.launchActivityUseScaleAnimForLive(activity, bundle, view);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void launchDetailActivity(Context context, Bundle bundle, InterfaceC1296520jjb onDetailViewHolderExitListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(onDetailViewHolderExitListener, "onDetailViewHolderExitListener");
        this.LIZ.launchDetailActivity(context, bundle, onDetailViewHolderExitListener);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void moveBottomProgressBarView(View view, float f) {
        this.LIZ.moveBottomProgressBarView(view, f);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean preloadView(Activity activity, int i, int i2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.preloadView(activity, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Aweme queryAweme(String str, String str2) {
        return this.LIZ.queryAweme(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Aweme queryAweme(String str, String str2, int i, String tabIndex) {
        Intrinsics.checkNotNullParameter(tabIndex, "tabIndex");
        return this.LIZ.queryAweme(str, str2, i, tabIndex);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Aweme queryAweme(String str, String str2, int i, String tabIndex, boolean z, String awemeType, String sceneFrom) {
        Intrinsics.checkNotNullParameter(tabIndex, "tabIndex");
        Intrinsics.checkNotNullParameter(awemeType, "awemeType");
        Intrinsics.checkNotNullParameter(sceneFrom, "sceneFrom");
        return this.LIZ.queryAweme(str, str2, i, tabIndex, z, awemeType, sceneFrom);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Aweme queryAweme(String str, String awemeType, String originType) {
        Intrinsics.checkNotNullParameter(awemeType, "awemeType");
        Intrinsics.checkNotNullParameter(originType, "originType");
        return this.LIZ.queryAweme(str, awemeType, originType);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Aweme queryAweme(String str, String str2, boolean z) {
        return this.LIZ.queryAweme(str, str2, z);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final Aweme queryAwemeWithGroupId(String str, String str2, String str3) {
        return this.LIZ.queryAwemeWithGroupId(str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final BatchDetailList queryBatchAweme(QueryAwemeDetailParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZ.queryBatchAweme(param);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final BatchDetailList queryBatchAweme(String str, String str2, String str3, String str4) {
        return this.LIZ.queryBatchAweme(str, str2, str3, str4);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final BatchDetailList queryBatchAweme(String str, String str2, String str3, String str4, String str5) {
        return this.LIZ.queryBatchAweme(str, str2, str3, str4, str5);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final BatchDetailList queryBatchAweme(String str, String str2, String str3, String str4, boolean z) {
        return this.LIZ.queryBatchAweme(str, str2, str3, str4, z);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final BatchDetailList queryBatchAwemeWithMetaParams(String str, String str2, String str3, String str4, String str5) {
        return this.LIZ.queryBatchAwemeWithMetaParams(str, str2, str3, str4, str5);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final BatchDetailList queryBatchAwemeWithPushIds(String str, String str2, String str3, String str4, String str5) {
        return this.LIZ.queryBatchAwemeWithPushIds(str, str2, str3, str4, str5);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void setGeneratedId(int i) {
        this.LIZ.setGeneratedId(i);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void setReplayGeneratedId(int i) {
        this.LIZ.setReplayGeneratedId(i);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean shouldShowLabelInDetailPageAB() {
        return this.LIZ.shouldShowLabelInDetailPageAB();
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final boolean showCreatorAcademyCollectDialog() {
        return this.LIZ.showCreatorAcademyCollectDialog();
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void showPrivacySettingDialog(PrivacySettingParam privacySettingParam) {
        Intrinsics.checkNotNullParameter(privacySettingParam, "privacySettingParam");
        this.LIZ.showPrivacySettingDialog(privacySettingParam);
    }

    @Override // com.ss.android.ugc.aweme.DetailFeedService
    public final void trackDetailPageLaunch(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ.trackDetailPageLaunch(from);
    }
}
