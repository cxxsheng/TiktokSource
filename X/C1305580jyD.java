package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jyD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305580jyD {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("delay_list")
    public final List<String> LIZIZ;

    @SerializedName("black_list")
    public final List<String> LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1305580jyD) {
            return CheckNpe.checkEqual(((C1305580jyD) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenColdLaunchDelayExp$DelayConfig:%s,%s,%s", LIZLLL());
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C1305580jyD() {
        this(false, CollectionsKt__CollectionsKt.mutableListOf("TeenAmeBaseFragment_fitsStatusBarOverlap", "TeenBaseFeedPanel_doAdaptation", "TeenBaseFeedPanel_fpsMonitor", "TeenBaseFeedViewHolder_bind", "TeenBaseFeedViewHolder_initView", "TeenFeedViewHolder_bind", "TeenFeedViewHolder_onViewHolderSelected_seekbar", "TeenFeedViewHolder_onViewHolderSelected_landscapePlayEntrance", "TeenFeedViewHolder_onViewHolderSelected_feedDescModule", "TeenFeedViewHolder_init", "TeenBaseFeedFragment_initQUIManager", "TeenPlayerImpl_startLoadProgressThumbRx", "TeenBaseFeedVideoMobComponent_initMobPresenter", "MainBottomTabView_init", "MainBottomTabView_setActivity_observeTopTabChangedIfNeeded", "MainBottomTabView_setTabs_TeenC2RecommendExp", "TeenMainFragment_onViewCreated", "TeenHomePageUmbrellaComponent_initActions", "TeenHomePageFragment_fitsStatusBarOverlap", "TeenHomePageFragment_initViewModel", "TeenHomePageFragment_onTeenModeSettingsResponse", "TeenHomePageFragment_onViewCreated", "TeenMainPageFragment_initViewModel_recommendTabSelectedEvent", "TeenMainPageFragment_initViewModel_recommendC2SelectedEvent", "TeenMainPageFragment_initViewModel_noticeTabRedDot", "TeenMainPageFragment_onTabSwitched", "TeenMainPageFragment_onViewCreated_accountTeenChangeListener", "TeenMainPageFragment_onViewCreated_discoverPopoverManager", "TeenMainPageFragment_onViewCreated_publishGuideHelper", "TeenMainFragmentProxy_initViewModel_updateEnterAweme", "TeenMainFragmentProxy_onViewCreated", "TeenMainPageFragmentUIInit_initViewAndTabs", "HomeTopColorHelper_changeColor", "TeenHomeTabPopoverGuideComponent_onViewCreated", "TeenMineTabPopoverGuideComponent_tryShowPopover", "TeenAwemeListFragment_initStatus", "TeenRecommendContainerFragment_initVisibilityChangeListener", "TeenRecommendContainerFragment_onViewCreated", "TeenRecommendFeedFragment_initVoiceSearch", "TeenSubscribeFeedFragment_initStatusView", "TeenSubscribeFeedFragment_onViewCreated", "TeenMainActivity_onResume", "TeenMainActivity_setStatusBarColor", "TeenProfileAuthorFragment_initViews", "ComplianceManager_tryMobComplianceSetting", "CompliancePresenter_getComplianceSetting"), CollectionsKt__CollectionsKt.mutableListOf("TeenMainPageFragmentUIInit_initViewAndTabs"));
    }

    public C1305580jyD(boolean z, List<String> delayList, List<String> blackList) {
        Intrinsics.checkNotNullParameter(delayList, "delayList");
        Intrinsics.checkNotNullParameter(blackList, "blackList");
        this.LIZ = z;
        this.LIZIZ = delayList;
        this.LIZJ = blackList;
    }
}
