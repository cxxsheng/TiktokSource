package X;

import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.FeedBottomHotListBasePresenter;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.VideoHotListBottomViewPresenter$mobTrendingShow$1;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.VideoHotListBottomViewPresenter$sendHotInfoMob$1;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kMS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320610kMS extends FeedBottomHotListBasePresenter {
    public final boolean v;
    public HotListStruct w = new HotListStruct();
    public String x = "";

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.FeedBottomHotListBasePresenter
    public final int LJJIZ() {
        return R.color.Secondary;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.FeedBottomHotListBasePresenter
    public final String LJJIJLIJ() {
        return BottomBarName.TRENDING_PAGE.getNameValue();
    }

    public final String LJJJIL() {
        String footer;
        HotListStruct hotListStruct;
        HotListStruct hotListStruct2;
        String footer2;
        VideoItemParams videoItemParams = this.i;
        Intrinsics.checkNotNull(videoItemParams);
        if (videoItemParams.isInFlowFeed) {
            return "";
        }
        if (this.v) {
            Aweme aweme = this.g;
            if (aweme == null || (hotListStruct2 = aweme.getHotListStruct()) == null || (footer2 = hotListStruct2.getFooter()) == null) {
                return "";
            }
            return footer2;
        }
        Aweme aweme2 = this.g;
        if (aweme2 == null || (hotListStruct = aweme2.getHotListStruct()) == null || (footer = hotListStruct.getFooter()) == null) {
            footer = "";
        }
        if (TextUtils.isEmpty(footer)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" | ");
        sb.append(footer);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.FeedBottomHotListBasePresenter
    public final void LJJJ() {
        int type;
        HotListStruct hotListStruct;
        HotListStruct hotListStruct2;
        Aweme aweme = this.g;
        if (aweme != null && (hotListStruct2 = aweme.getHotListStruct()) != null) {
            type = hotListStruct2.getType();
        } else {
            type = 0;
        }
        if (type == 0) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new VideoHotListBottomViewPresenter$sendHotInfoMob$1(this, true, null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new VideoHotListBottomViewPresenter$mobTrendingShow$1(this, false, false, null), 3, null);
        }
        Aweme aweme2 = this.g;
        if (aweme2 == null || (hotListStruct = aweme2.getHotListStruct()) == null || hotListStruct.getType() != 9) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
            eventMapBuilderNewBuilder.appendParam("enter_method", "hot_search_board_guide");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_hot_search_board", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.VideoHotListBottomViewPresenter", "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.VideoHotListBottomViewPresenter", "mobClickImpl", "()V", "0");
        }
        if (Intrinsics.areEqual(this.h, "related_video_page")) {
            FragmentActivity fragmentActivityActivity = getQContext().activity();
            Intrinsics.checkNotNull(fragmentActivityActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ((C1700060uET) ViewModelProviders.of(fragmentActivityActivity).get(C1700060uET.class)).a.postValue(LJJIJLIJ());
        }
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.FeedBottomHotListBasePresenter
    public final void LJJJI() {
        int type;
        String aid;
        HotListStruct hotListStruct;
        HotListStruct hotListStruct2;
        HotListStruct hotListStruct3;
        HotListStruct hotListStruct4;
        Aweme aweme = this.g;
        boolean z = false;
        if (aweme != null && (hotListStruct4 = aweme.getHotListStruct()) != null && hotListStruct4.isLocalHot() && TextUtils.equals("homepage_fresh", this.h)) {
            return;
        }
        Aweme aweme2 = this.g;
        if (aweme2 != null && (hotListStruct3 = aweme2.getHotListStruct()) != null) {
            type = hotListStruct3.getType();
        } else {
            type = 0;
        }
        String authorUid = null;
        if (type != 0) {
            Aweme aweme3 = this.g;
            if (aweme3 != null && (hotListStruct = aweme3.getHotListStruct()) != null) {
                int type2 = hotListStruct.getType();
                if (type2 != 0 && type2 != 2 && type2 != 3) {
                    switch (type2) {
                    }
                    return;
                }
                Aweme aweme4 = this.g;
                if (aweme4 != null && (hotListStruct2 = aweme4.getHotListStruct()) != null && hotListStruct2.getType() == 12) {
                    z = true;
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new VideoHotListBottomViewPresenter$mobTrendingShow$1(this, true, z, null), 3, null);
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
            eventMapBuilderNewBuilder.appendParam("action_type", "show");
            Aweme aweme5 = this.g;
            if (aweme5 != null) {
                aid = aweme5.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            Aweme aweme6 = this.g;
            if (aweme6 != null) {
                authorUid = aweme6.getAuthorUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_search_board_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.VideoHotListBottomViewPresenter", "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.VideoHotListBottomViewPresenter", "mobShowRealImpl", "()V", "0");
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new VideoHotListBottomViewPresenter$sendHotInfoMob$1(this, false, null), 3, null);
    }

    public C1320610kMS(boolean z) {
        this.v = z;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.FeedBottomHotListBasePresenter
    public final void onClick(View view) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        super.onClick(view);
        if (this.w.getPatternType() == 2) {
            SmartRouter.buildRoute(getQContext().activity(), this.x).open();
            return;
        }
        IHotSpotFeedService.Companion.getClass();
        HotSpotParam hotSpotParamBuildParam = C1331610keC.LIZIZ.buildParam(this.w, this.h, this.g, this.x);
        if (hotSpotParamBuildParam == null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getQContext().activity(), this.x);
            smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.0kMQ
                @Override // com.bytedance.router.OpenResultCallback
                public final void onActionResult(Object obj) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onIntercept(String str) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMatched(String str) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMissed(String str) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onSuccess() {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onFail(String str, String str2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    C1320610kMS c1320610kMS = this.LIZ;
                    jSONObject.put(PushMessageHelper.ERROR_MESSAGE, String.valueOf(str2));
                    jSONObject.put("url", str);
                    jSONObject.put("yellow_bar_type", c1320610kMS.w.getType());
                    ApmAgent.monitorEvent("hotspot_yellow_bar_load_fail", jSONObject, null, null);
                }
            });
            smartRouteBuildRoute.open();
        } else {
            C1349370l6q.LIZIZ().LJI(getQContext().activity(), hotSpotParamBuildParam);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01ae  */
    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.FeedBottomHotListBasePresenter, X.AbstractC1320670kMY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(com.ss.android.ugc.aweme.kiwi.model.QModel r10) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1320610kMS.LJJIJIL(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
