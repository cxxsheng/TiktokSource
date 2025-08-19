package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeSocialGoldServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GPY, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GPY implements ISocialGoldService {
    public static final C1GPY LIZIZ = new C1GPY();
    public final /* synthetic */ ISocialGoldService LIZ;

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void actualShowCoin(String aid, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ.actualShowCoin(aid, i);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void aidBind(String str) {
        this.LIZ.aidBind(str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void awemeTaskBundleMark(Bundle sharePackageExtras, Bundle extras) {
        Intrinsics.checkNotNullParameter(sharePackageExtras, "sharePackageExtras");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZ.awemeTaskBundleMark(sharePackageExtras, extras);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void awemeTaskBundleMark(Aweme aweme, Bundle extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZ.awemeTaskBundleMark(aweme, extras);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean bigTextSizeOpen() {
        return this.LIZ.bigTextSizeOpen();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void cancelGuideAnim(View view, View view2) {
        this.LIZ.cancelGuideAnim(view, view2);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final float feedScale() {
        return this.LIZ.feedScale();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean frequencyShowPopover() {
        return this.LIZ.frequencyShowPopover();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final int getAnchorAwardCount() {
        return this.LIZ.getAnchorAwardCount();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final View getRemindView(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.getRemindView(context, i);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final String getTaskKey() {
        return this.LIZ.getTaskKey();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean hasTaskInfo() {
        return this.LIZ.hasTaskInfo();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean intervalNumFilter(String str) {
        return this.LIZ.intervalNumFilter(str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean isFeedShareDecoupleOptEnable() {
        return this.LIZ.isFeedShareDecoupleOptEnable();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean isShowedInBottom(String str) {
        return this.LIZ.isShowedInBottom(str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean isTaskDoing(String str) {
        return this.LIZ.isTaskDoing(str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void logRemindForTest(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        this.LIZ.logRemindForTest(str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean noTaskBottomInfoAfterInit() {
        return this.LIZ.noTaskBottomInfoAfterInit();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void onGoldBottomClick(Context context, Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.onGoldBottomClick(context, aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void onQuickShareClick(Aweme aweme) {
        this.LIZ.onQuickShareClick(aweme);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean pageEnable(String str) {
        return this.LIZ.pageEnable(str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void sendMessageBundleMark(Bundle sharePackageExtras, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(sharePackageExtras, "sharePackageExtras");
        this.LIZ.sendMessageBundleMark(sharePackageExtras, map);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void setShareTaskInfo(C1GPR c1gpr) {
        this.LIZ.setShareTaskInfo(c1gpr);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean showDyliteSocialGold(Bundle bundle) {
        return this.LIZ.showDyliteSocialGold(bundle);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void startGuideAnim(View view, View view2, Function0<Unit> function0) {
        this.LIZ.startGuideAnim(view, view2, function0);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final QLiveData<C1355760lH9> taskLiveDate() {
        return this.LIZ.taskLiveDate();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void tryAwardShare(Bundle sharePackageExtras, String str, Aweme aweme, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(sharePackageExtras, "sharePackageExtras");
        this.LIZ.tryAwardShare(sharePackageExtras, str, aweme, str2, str3, str4);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final void tryShowEntrance(Aweme aweme, String str) {
        this.LIZ.tryShowEntrance(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.socialgold.ISocialGoldService
    public final boolean tryShowFirstGuidePopover(Activity activity, String aid, String popoverText, Long l) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(popoverText, "popoverText");
        return this.LIZ.tryShowFirstGuidePopover(activity, aid, popoverText, l);
    }

    public C1GPY() {
        ISocialGoldService iSocialGoldServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialGoldService.class, false);
        if (serviceFromMap != null) {
            iSocialGoldServiceLIZ = (ISocialGoldService) serviceFromMap;
        } else {
            iSocialGoldServiceLIZ = DowngradeSocialGoldServiceImpl.LIZ();
        }
        this.LIZ = iSocialGoldServiceLIZ;
    }
}
