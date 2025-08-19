package X;

import Y.AObjectS157S0100000_19;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.aggregation.story.experiment.FamiliarStoryConfig;
import com.ss.android.ugc.aweme.familiar.aggregation.story.experiment.FamiliarStoryConfigSetting;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W3O, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W3O extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public View f2364m;
    public InterfaceC1657860t8P n;
    public final HashSet<String> o = new HashSet<>();

    public final void W() {
        String aid;
        String aid2;
        String authorUid;
        String aid3;
        String aid4;
        Aweme aweme = this.j;
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.isEmpty(aid)) {
            HashSet<String> hashSet = this.o;
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                aid4 = aweme2.getAid();
            } else {
                aid4 = null;
            }
            if (CollectionsKt___CollectionsKt.contains(hashSet, aid4)) {
                return;
            }
        }
        Aweme aweme3 = this.j;
        if (aweme3 != null && (aid3 = aweme3.getAid()) != null) {
            this.o.add(aid3);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
        Aweme aweme4 = this.j;
        if (aweme4 != null) {
            aid2 = aweme4.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        Aweme aweme5 = this.j;
        if (aweme5 != null) {
            authorUid = aweme5.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme6 = this.j;
        if (aweme6 != null) {
            numValueOf = Integer.valueOf(aweme6.getStoryTtl());
        }
        eventMapBuilderNewBuilder.appendParam("days_available", numValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_temporary_tag_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.aggregation.story.presenter.StoryTagPresenter", "com.ss.android.ugc.aweme.aggregation.story.presenter.StoryTagPresenter", "logStoryTagShow", "()V", "0");
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f2364m = rootView;
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        Fragment fragment;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && fragment.getActivity() != null) {
            IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
            Fragment fragment2 = videoItemParams.fragment;
            Intrinsics.checkNotNullExpressionValue(fragment2, "getFragment(...)");
            Fragment fragment3 = videoItemParams.fragment;
            Intrinsics.checkNotNullExpressionValue(fragment3, "getFragment(...)");
            this.n = familiarStoryService.LJIIL(fragment2, fragment3, this.h);
        }
        V(this.j);
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QArchLiveData<C1075890dzk> qArchLiveData;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<C2081007yn> qLiveData3;
        QLiveData<C1672530tW4> qLiveData4;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData4 = c1655810t56.e) != null) {
            qLiveData4.observe(fragment, new AObjectS157S0100000_19(this, 23));
        }
        C1655810t56 c1655810t562 = this.f;
        if (c1655810t562 != null && (qLiveData3 = c1655810t562.f) != null) {
            qLiveData3.observe(fragment, new AObjectS157S0100000_19(this, 24));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.T) != null) {
            qLiveData2.observe(fragment, new AObjectS157S0100000_19(this, 25));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b) != null) {
            qLiveData.observe(fragment, new AObjectS157S0100000_19(this, 26));
        }
        C1655810t56 c1655810t563 = this.f;
        if (c1655810t563 != null && (qArchLiveData = c1655810t563.s) != null) {
            qArchLiveData.observe(fragment, new AObjectS157S0100000_19(this, 27));
        }
    }

    public final void V(Aweme aweme) {
        String storyTtlLabel;
        TextView textView;
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM;
        C1025120cfr c1025120cfr;
        String string = null;
        if (this.e == null) {
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
                feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
            } else {
                feedItemFragmentVM = null;
            }
            this.e = feedItemFragmentVM;
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.P0) != null) {
            qLiveData.setValue(Boolean.valueOf(!FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIZILJ(aweme)));
        }
        if (FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIZILJ(aweme)) {
            View view = this.f2364m;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.f2364m;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.04fb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1197604fb.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1197604fb viewOnClickListenerC1197604fb, View view3) {
                    String simpleName;
                    viewOnClickListenerC1197604fb.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1197604fb.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ag.sto2.pre.StoryTagPresenter$bindTag$2", "com_ss_android_ugc_aweme_aggregation_story_presenter_StoryTagPresenter$bindTag$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view3 = this.f2364m;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        if (aweme == null) {
            storyTtlLabel = null;
        } else {
            try {
                storyTtlLabel = aweme.getStoryTtlLabel();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.uti.fam21", "gtagte", "java/lang/Throwable", ProfileManager.VERSION);
                FamiliarStoryConfig familiarStoryConfig = FamiliarStoryConfigSetting.getFamiliarStoryConfig();
                if (familiarStoryConfig == null || (string = familiarStoryConfig.LJI()) == null) {
                    string = BrandService.INSTANCE.getString("{social_brand}");
                }
            }
        }
        if (StringUtilsKt.isNonNullOrEmpty(storyTtlLabel) && !PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
            if (aweme != null) {
                string = aweme.getStoryTtlLabel();
            }
        } else {
            FamiliarStoryConfig familiarStoryConfig2 = FamiliarStoryConfigSetting.getFamiliarStoryConfig();
            if (familiarStoryConfig2 == null || (string = familiarStoryConfig2.LJI()) == null) {
                string = BrandService.INSTANCE.getString("{social_brand}");
            }
        }
        if (interfaceC1658650t9gLJIILIIL != null && interfaceC1658650t9gLJIILIIL.LJIIIIZZ(aweme)) {
            string = interfaceC1658650t9gLJIILIIL.LJIIIZ(aweme, string);
        }
        View view4 = this.f2364m;
        if (view4 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.vaq)) != null) {
            textView.setText(string);
        }
    }
}
