package X;

import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.pageparam.HeaderParam;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.challenge.viewmodel.ChallengeDetailViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0kcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1330450kcK extends DetailAwemeListFragment implements InterfaceC1330880kd1 {
    public static final /* synthetic */ int T = 0;

    /* renamed from: O, reason: collision with root package name */
    public ChallengeDetailParam f3205O;
    public C883730Yeu P;
    public boolean Q = true;
    public final RunnableC883740Yev R = new Runnable() { // from class: X.0Yev
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C883730Yeu c883730Yeu;
            if (this.a.isViewValid() && (c883730Yeu = this.a.P) != null) {
                if (!CollectionUtils.isEmpty(c883730Yeu.LIZIZ)) {
                    Iterator<ScrollStateObserver> it = c883730Yeu.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LJJIIJ(0);
                    }
                }
                c883730Yeu.LIZ();
                c883730Yeu.LIZIZ();
            }
        }
    };
    public String S = "";

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final boolean NV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/challenge/ui/ChallengeDetailAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChallengeDetailAwemeListFragment";
    }

    @Override // X.InterfaceC1330880kd1
    public String getTitle() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC1330760kcp
    public boolean Ul() {
        return !isCommerce();
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final boolean zV() {
        return !isCommerce();
    }

    public final ChallengeDetailParam PV() {
        ChallengeDetailParam challengeDetailParam = this.f3205O;
        if (challengeDetailParam != null) {
            return challengeDetailParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mChallengeDetailParam");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final View createEmptyView() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d062f, this.p, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C883730Yeu c883730Yeu = this.P;
        if (c883730Yeu != null) {
            c883730Yeu.LIZIZ.clear();
        }
        RecyclerView recyclerView = this.o;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_removeCallbacks(recyclerView, this.R);
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.Q) {
            RecyclerView recyclerView = this.o;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_postDelayed(recyclerView, this.R, 1500L);
            }
            this.Q = false;
            return;
        }
        RecyclerView recyclerView2 = this.o;
        if (recyclerView2 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(recyclerView2, this.R);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public DetailAwemeListFragment.DetailAwemeListProvider vV() {
        DetailAwemeListFragment.DetailAwemeListProvider detailAwemeListProvider = this.M;
        if (detailAwemeListProvider == null) {
            return new ChallengeDetailDouyinAwemeListProvider(PV());
        }
        Intrinsics.checkNotNull(detailAwemeListProvider);
        return detailAwemeListProvider;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final void initData() {
        FragmentActivity fragmentActivity;
        super.initData();
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            ChallengeDetailViewModel challengeDetailViewModelLIZ = C08SJ.LIZ(fragmentActivity);
            challengeDetailViewModelLIZ.A.observe(fragmentActivity, new AObjectS165S0100000_28(this, 15));
            challengeDetailViewModelLIZ.B.observe(fragmentActivity, new AObjectS165S0100000_28(this, 16));
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C883730Yeu c883730Yeu = this.P;
        if (c883730Yeu != null) {
            for (ScrollStateObserver scrollStateObserver : c883730Yeu.LIZIZ) {
                if (scrollStateObserver.a == 16) {
                    scrollStateObserver.LJJIIJ(32);
                    scrollStateObserver.LJIJ();
                }
            }
        }
    }

    @Override // X.InterfaceC1330880kd1
    public void setTitle(String str) {
        this.S = str;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public void initArguments(Bundle arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        super.initArguments(arguments);
        Serializable serializable = arguments.getSerializable("challenge_detail_param");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam");
        ChallengeDetailParam challengeDetailParam = (ChallengeDetailParam) serializable;
        Intrinsics.checkNotNullParameter(challengeDetailParam, "<set-?>");
        this.f3205O = challengeDetailParam;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void OV(SmartRoute smartRoute) {
        Challenge challengeSafe;
        Context context = getContext();
        if (context instanceof FragmentActivity) {
            ChallengeDetail challengeDetail = (ChallengeDetail) C08SJ.LIZ((FragmentActivity) context).j.getValue();
            if (challengeDetail != null) {
                challengeSafe = challengeDetail.getChallengeSafe();
            } else {
                challengeSafe = null;
            }
            if (C1330020kbd.LIZ(challengeSafe, PV()) && smartRoute != null) {
                smartRoute.withParam("challenge_tab_name", "general");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if ((this.M instanceof ChallengeDetailDouyinAwemeListProvider) && this.o != null) {
            this.P = new C883730Yeu(this.o);
            DetailAwemeListFragment.DetailAwemeListProvider detailAwemeListProvider = this.M;
            Intrinsics.checkNotNull(detailAwemeListProvider, "null cannot be cast to non-null type com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider");
            ((ChallengeDetailDouyinAwemeListProvider) detailAwemeListProvider).setScrollStateManager(this.P);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final SmartRoute wV(C1331750keQ c1331750keQ, Aweme aweme) throws JSONException {
        Challenge challenge;
        HeaderParam value;
        boolean z;
        FragmentActivity activity = getActivity();
        SmartRoute smartRoute = null;
        ChallengeDetailParam detailParam = null;
        if (activity != null) {
            ChallengeDetailViewModel challengeDetailViewModel = (ChallengeDetailViewModel) ViewModelProviders.of(activity).get(ChallengeDetailViewModel.class);
            value = challengeDetailViewModel.p.getValue();
            ChallengeDetail challengeDetail = (ChallengeDetail) challengeDetailViewModel.j.getValue();
            if (challengeDetail != null) {
                challenge = challengeDetail.getChallenge();
            } else {
                challenge = null;
            }
        } else {
            challenge = null;
            value = null;
        }
        SmartRoute smartRouteWV = super.wV(c1331750keQ, aweme);
        if (smartRouteWV != null) {
            smartRouteWV.withParam("live_enter_method", "live_cell");
            smartRouteWV.withParam("challenge_page", "live");
            smartRouteWV.withParam("search_result_level", 1);
            HashMap<String, String> map = C414130G5o.o;
            smartRouteWV.withParam("search_id", map.get(aweme.getAid()));
            smartRouteWV.withParam("challenge_detail_param", value);
            HeaderParam headerParam = value;
            if (headerParam != null) {
                detailParam = headerParam.getDetailParam();
            }
            if (C1330030kbe.LIZJ(challenge, detailParam) && ABManager.getInstance().getBooleanValue(true, "aweme_detail_challenge_favorite_bottom_bar", 31744, true) && challenge != null && challenge.getCollectStatus() == 0) {
                z = true;
            } else {
                z = false;
            }
            smartRouteWV.withParam("is_challenge_collect_bottom_bar_show", z);
            if (challenge == null) {
                smartRouteWV.withParam("is_challenge_null", true);
            } else {
                smartRouteWV.withParam("is_challenge_null", false);
                smartRouteWV.withParam("challenge_profile_url", challenge.getChallengeProfileUrl());
                smartRouteWV.withParam("challenge_name", challenge.getChallengeName());
                smartRouteWV.withParam("challenge_id", challenge.getCid());
                smartRouteWV.withParam("challenge_collect_status", Integer.valueOf(challenge.getCollectStatus()));
                smartRouteWV.withParam("challenge_extra_struct", (Serializable) challenge.extraAttrStruct);
                Integer fromUgcHashtagPage = PV().getFromUgcHashtagPage();
                if (fromUgcHashtagPage != null) {
                    smartRouteWV.withParam("from_ugc_hashtag_page", fromUgcHashtagPage.intValue());
                }
            }
            if (C213400lF.LIZ) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("search_id", map.get(aweme.getAid()));
                jSONObject.put("enter_from", "challenge");
                jSONObject.put("pipeline_version", ProfileManager.VERSION);
                smartRouteWV.withParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("search_result_id", "aweme_id");
                smartRouteWV.withParam("search_track_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
            smartRoute = smartRouteWV;
        }
        OV(smartRoute);
        return smartRoute;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        super.onClick(view, aweme, str);
        int size = 0;
        if (aweme != null && aweme.isMultiImage() && Intrinsics.areEqual(PV().getEnterFrom(), "search_result")) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("rank", "0");
            eventMapBuilder.appendParam("enter_from", "challenge");
            List<ImageUrlStruct> list = aweme.images;
            if (list != null) {
                size = list.size();
            }
            eventMapBuilder.appendParam("photo_num", size);
            eventMapBuilder.appendParam("group_id", aweme.getGroupIdForMob());
            eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilder.appendParam("is_aladdin", "0");
            eventMapBuilder.appendParam("token_type", "aweme_image");
            eventMapBuilder.appendParam("button_type", "click_photo");
            eventMapBuilder.appendParam("search_params", C0YR2.LIZLLL(aweme, "search_result_click", "challenge"));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailAwemeListFragment", "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailAwemeListFragment", "onClick", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
        }
    }
}
