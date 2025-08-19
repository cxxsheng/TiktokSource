package Y;

import X.C1025120cfr;
import X.C1037870d0Q;
import X.C1037890d0S;
import X.C1043750d9u;
import X.C1056400dUJ;
import X.C1994307ko;
import X.C562730LvQ;
import X.InterfaceC1048310dHG;
import Y.ASListenerS8S0200000_24;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PlayStateEvent;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.PageMobPresenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentListState;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.desc.ui.ImmerseBackButtonWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class AObjectS128S0300000_24 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS128S0300000_24 aObjectS128S0300000_24, Object obj) {
        String str = ((PlayStateEvent) obj).LIZIZ;
        int iHashCode = str.hashCode();
        if (iHashCode != -702473442) {
            if (iHashCode != -79130618) {
                if (iHashCode == -47290403 && str.equals("pause_play")) {
                    Ref.LongRef longRef = (Ref.LongRef) aObjectS128S0300000_24.l2;
                    ((PageMobPresenter) aObjectS128S0300000_24.l1).getClass();
                    longRef.element = SystemClock.elapsedRealtime();
                    return;
                }
                return;
            }
            if (!str.equals("resume_play")) {
                return;
            }
        } else if (!str.equals("first_frame")) {
            return;
        }
        Ref.LongRef longRef2 = (Ref.LongRef) aObjectS128S0300000_24.l0;
        ((PageMobPresenter) aObjectS128S0300000_24.l1).getClass();
        longRef2.element = SystemClock.elapsedRealtime();
        ((Ref.LongRef) aObjectS128S0300000_24.l2).element = -1L;
    }

    public static final void onChanged$2(AObjectS128S0300000_24 aObjectS128S0300000_24, Object obj) {
        final RecyclerView recyclerViewLJIJI;
        Triple triple = (Triple) obj;
        final int iIntValue = ((Number) triple.getFirst()).intValue();
        final int iIntValue2 = ((Number) triple.getSecond()).intValue();
        final String str = (String) triple.getThird();
        final String strLIZ = C1037890d0S.LIZ(str);
        InterfaceC1048310dHG interfaceC1048310dHG = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, (Fragment) aObjectS128S0300000_24.l0);
        if (interfaceC1048310dHG != null && (recyclerViewLJIJI = interfaceC1048310dHG.LJIJI()) != null) {
            C1037870d0Q c1037870d0Q = (C1037870d0Q) aObjectS128S0300000_24.l1;
            c1037870d0Q.i = new ASListenerS8S0200000_24(c1037870d0Q, (C1043750d9u) aObjectS128S0300000_24.l2, 7);
            final C1037870d0Q c1037870d0Q2 = (C1037870d0Q) aObjectS128S0300000_24.l1;
            TimonTransmit.android_view_View_postDelayed(recyclerViewLJIJI, new Runnable() { // from class: X.0d0R
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String enterFrom;
                    String str2;
                    TextView textView;
                    ImageView imageView;
                    TextView textView2;
                    VideoCommentPageParam videoCommentPageParam;
                    ViewGroup viewGroup;
                    ViewGroup viewGroup2;
                    ViewStub viewStub;
                    Pair<Integer, Integer> pairLIZIZ = C0MF9.LIZIZ(recyclerViewLJIJI);
                    Integer num = pairLIZIZ.first;
                    int i = iIntValue;
                    Integer second = pairLIZIZ.second;
                    Intrinsics.checkNotNullExpressionValue(second, "second");
                    if (i <= second.intValue() && num.intValue() <= iIntValue) {
                        return;
                    }
                    C1037870d0Q c1037870d0Q3 = c1037870d0Q2;
                    String str3 = str;
                    if (c1037870d0Q3.g == null && (viewStub = c1037870d0Q3.f) != null) {
                        View viewInflate = viewStub.inflate();
                        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                        c1037870d0Q3.g = (ConstraintLayout) viewInflate;
                    }
                    ConstraintLayout constraintLayout = c1037870d0Q3.g;
                    String uid = null;
                    if (constraintLayout != null && (videoCommentPageParam = c1037870d0Q3.e.h) != null && videoCommentPageParam.isSlidesDetail() && (viewGroup = c1037870d0Q3.h) != null) {
                        viewGroup.setAlpha(1.0f);
                        if (constraintLayout.getParent() != null && !Intrinsics.areEqual(constraintLayout.getParent(), c1037870d0Q3.h)) {
                            ViewParent parent = constraintLayout.getParent();
                            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, constraintLayout);
                            }
                        }
                        if (constraintLayout.getParent() == null) {
                            ViewGroup viewGroup3 = c1037870d0Q3.h;
                            Intrinsics.checkNotNull(viewGroup3);
                            viewGroup3.addView(constraintLayout);
                        }
                    }
                    ConstraintLayout constraintLayout2 = c1037870d0Q3.g;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setVisibility(0);
                    }
                    ConstraintLayout constraintLayout3 = c1037870d0Q3.g;
                    if (constraintLayout3 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout3, R.id.title)) != null) {
                        C1047690dGG c1047690dGG = c1037870d0Q3.e;
                        textView2.setTextColor(CommentColorUtil.LIZ(c1047690dGG.b, R.color.TextPrimary, c1047690dGG.g));
                    }
                    ConstraintLayout constraintLayout4 = c1037870d0Q3.g;
                    if (constraintLayout4 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout4, R.id.icon)) != null) {
                        C1047690dGG c1047690dGG2 = c1037870d0Q3.e;
                        imageView.setColorFilter(new PorterDuffColorFilter(CommentColorUtil.LIZ(c1047690dGG2.b, R.color.TextPrimary, c1047690dGG2.g), PorterDuff.Mode.SRC_IN));
                        if (Intrinsics.areEqual(str3, "up")) {
                            imageView.setImageResource(R.drawable.__res_0x7f082c12);
                        } else {
                            imageView.setImageResource(R.drawable.__res_0x7f082c08);
                        }
                    }
                    ConstraintLayout constraintLayout5 = c1037870d0Q3.g;
                    if (constraintLayout5 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout5, R.id.title)) != null) {
                        C1038490d1Q.LIZ(textView, 15.0f, 1.15f);
                    }
                    String trigger = C1037890d0S.LIZ(str3);
                    VideoCommentPageParam videoCommentPageParam2 = c1037870d0Q3.e.h;
                    if (videoCommentPageParam2 != null) {
                        enterFrom = videoCommentPageParam2.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    CommentRoot<?> commentRoot = c1037870d0Q3.e.d;
                    if (commentRoot != null) {
                        str2 = commentRoot.LIZ;
                        User userLIZIZ = commentRoot.LIZIZ();
                        if (userLIZIZ != null) {
                            uid = userLIZIZ.getUid();
                        }
                    } else {
                        str2 = null;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(AccountProxyService.userService().getCurUserId(), uid);
                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", enterFrom);
                    eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", str2);
                    eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", uid);
                    eventMapBuilderNewBuilder.appendParam("is_author", zAreEqual ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("trigger", trigger);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_seen_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobJustSawShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", ProfileManager.VERSION);
                    final C1037870d0Q c1037870d0Q4 = c1037870d0Q2;
                    ConstraintLayout constraintLayout6 = c1037870d0Q4.g;
                    if (constraintLayout6 != null) {
                        final int i2 = iIntValue;
                        final int i3 = iIntValue2;
                        final String str4 = strLIZ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout6, new View.OnClickListener() { // from class: X.0cxz
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, ViewOnClickListenerC1036360cxz.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1036360cxz viewOnClickListenerC1036360cxz, View view) {
                                String enterFrom2;
                                String str5;
                                String uid2;
                                Fragment fragment;
                                RecyclerView.LayoutManager layoutManager;
                                LinearLayoutManager linearLayoutManager;
                                RecyclerView recyclerViewLJIJI2;
                                C1037870d0Q c1037870d0Q5 = c1037870d0Q4;
                                int i4 = i2;
                                int i5 = i3;
                                String simpleName = null;
                                if (c1037870d0Q5.g != null && (fragment = c1037870d0Q5.e.e) != null) {
                                    InterfaceC1048310dHG interfaceC1048310dHG2 = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, fragment);
                                    if (interfaceC1048310dHG2 != null && (recyclerViewLJIJI2 = interfaceC1048310dHG2.LJIJI()) != null) {
                                        layoutManager = recyclerViewLJIJI2.getLayoutManager();
                                    } else {
                                        layoutManager = null;
                                    }
                                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                                        linearLayoutManager.scrollToPositionWithOffset(i4, i5);
                                    }
                                    c1037870d0Q5.hide();
                                    c1037870d0Q5.LJJIIJ();
                                }
                                C1037870d0Q c1037870d0Q6 = c1037870d0Q4;
                                String trigger2 = str4;
                                VideoCommentPageParam videoCommentPageParam3 = c1037870d0Q6.e.h;
                                if (videoCommentPageParam3 != null) {
                                    enterFrom2 = videoCommentPageParam3.getEnterFrom();
                                } else {
                                    enterFrom2 = null;
                                }
                                CommentRoot<?> commentRoot2 = c1037870d0Q6.e.d;
                                try {
                                    if (commentRoot2 != null) {
                                        str5 = commentRoot2.LIZ;
                                        User userLIZIZ2 = commentRoot2.LIZIZ();
                                        if (userLIZIZ2 != null) {
                                            uid2 = userLIZIZ2.getUid();
                                        }
                                        boolean zAreEqual2 = Intrinsics.areEqual(AccountProxyService.userService().getCurUserId(), uid2);
                                        Intrinsics.checkNotNullParameter(trigger2, "trigger");
                                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder2.appendParamIfNotNull("enter_from", enterFrom2);
                                        eventMapBuilderNewBuilder2.appendParamIfNotNull("group_id", str5);
                                        eventMapBuilderNewBuilder2.appendParamIfNotNull("author_id", uid2);
                                        eventMapBuilderNewBuilder2.appendParam("is_author", zAreEqual2 ? 1 : 0);
                                        eventMapBuilderNewBuilder2.appendParam("trigger", trigger2);
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_seen_button_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobJustSawClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", ProfileManager.VERSION);
                                        if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ2 = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(viewOnClickListenerC1036360cxz.toString());
                                            sb.append(',');
                                            if (view != null) {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName);
                                            sb.append(',');
                                            sb.append(strLIZ2);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                            return;
                                        }
                                        return;
                                    }
                                    str5 = null;
                                    if (!ReplayContext.LJFF.LIZIZ) {
                                        return;
                                    } else {
                                        return;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com33.lis17.justsaw.CommentJustSawModule$init$1$2$1", "com_ss_android_ugc_aweme_comment_commentlist_listcontainer_justsaw_CommentJustSawModule$init$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    return;
                                }
                                uid2 = null;
                                boolean zAreEqual22 = Intrinsics.areEqual(AccountProxyService.userService().getCurUserId(), uid2);
                                Intrinsics.checkNotNullParameter(trigger2, "trigger");
                                EventMapBuilder eventMapBuilderNewBuilder22 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder22.appendParamIfNotNull("enter_from", enterFrom2);
                                eventMapBuilderNewBuilder22.appendParamIfNotNull("group_id", str5);
                                eventMapBuilderNewBuilder22.appendParamIfNotNull("author_id", uid2);
                                eventMapBuilderNewBuilder22.appendParam("is_author", zAreEqual22 ? 1 : 0);
                                eventMapBuilderNewBuilder22.appendParam("trigger", trigger2);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_seen_button_click", eventMapBuilderNewBuilder22.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobJustSawClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", ProfileManager.VERSION);
                            }
                        });
                    }
                    ASListenerS8S0200000_24 aSListenerS8S0200000_24 = c1037870d0Q2.i;
                    if (aSListenerS8S0200000_24 == null) {
                        return;
                    }
                    recyclerViewLJIJI.addOnScrollListener(aSListenerS8S0200000_24);
                }
            }, 500L);
        }
    }

    public static final void onChanged$1(AObjectS128S0300000_24 aObjectS128S0300000_24, Object obj) {
        FeedItemFragmentVM feedItemFragmentVMLJJJJLI;
        MutableLiveData<VideoScalingParams> mutableLiveData;
        String aid;
        String searchId;
        String searchResultId;
        VideoAbstract videoAbstract;
        CommentListState commentListState = (CommentListState) obj;
        Intrinsics.checkNotNullParameter(commentListState, "commentListState");
        C1025120cfr c1025120cfr = ((BaseFeedVideoAbstractPresenter) aObjectS128S0300000_24.l0).LJJIZ().feedItemFragment;
        if (c1025120cfr != null) {
            String str = commentListState.LJI.get("search_show_comment_style");
            if (Intrinsics.areEqual(commentListState.LIZJ, ((Aweme) aObjectS128S0300000_24.l1).getAid())) {
                int i = commentListState.LIZ;
                if (i == 0) {
                    BaseFeedVideoAbstractPresenter baseFeedVideoAbstractPresenter = (BaseFeedVideoAbstractPresenter) aObjectS128S0300000_24.l0;
                    baseFeedVideoAbstractPresenter.s = false;
                    baseFeedVideoAbstractPresenter.r.LIZIZ(c1025120cfr.getActivity());
                    return;
                }
                if (i == 2 && Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                    BaseFeedVideoAbstractPresenter baseFeedVideoAbstractPresenter2 = (BaseFeedVideoAbstractPresenter) aObjectS128S0300000_24.l0;
                    if (baseFeedVideoAbstractPresenter2.s) {
                        baseFeedVideoAbstractPresenter2.s = false;
                        String str2 = commentListState.LJFF;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("aweme_type", "video_abstract");
                        eventMapBuilderNewBuilder.appendParam("action_type", str2);
                        eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
                        Aweme awemeLJJIJLIJ = baseFeedVideoAbstractPresenter2.LJJIJLIJ();
                        if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                            aid = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aid);
                        Context context = baseFeedVideoAbstractPresenter2.q;
                        Integer numValueOf = null;
                        if (context != null) {
                            C1994307ko.b.getClass();
                            searchId = C562730LvQ.LIZ(context).getSearchId();
                        } else {
                            searchId = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("search_id", searchId);
                        Context context2 = baseFeedVideoAbstractPresenter2.q;
                        if (context2 != null) {
                            C1994307ko.b.getClass();
                            searchResultId = C562730LvQ.LIZ(context2).getSearchResultId();
                        } else {
                            searchResultId = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("search_result_id", searchResultId);
                        eventMapBuilderNewBuilder.appendParam("is_fullscreen", ProfileManager.VERSION);
                        Aweme awemeLJJIJLIJ2 = baseFeedVideoAbstractPresenter2.LJJIJLIJ();
                        if (awemeLJJIJLIJ2 != null && (videoAbstract = awemeLJJIJLIJ2.videoAbstract) != null) {
                            numValueOf = Integer.valueOf(videoAbstract.getSectionsType());
                        }
                        eventMapBuilderNewBuilder.appendParam("has_part", numValueOf);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.BaseFeedVideoAbstractPresenter", "mobVideoAbstractCommentHide", "(Ljava/lang/String;)V", "0");
                        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS128S0300000_24.l2;
                        if (!booleanRef.element) {
                            return;
                        }
                        booleanRef.element = false;
                        BaseFeedVideoAbstractPresenter baseFeedVideoAbstractPresenter3 = (BaseFeedVideoAbstractPresenter) aObjectS128S0300000_24.l0;
                        ImmerseBackButtonWrapper immerseBackButtonWrapper = baseFeedVideoAbstractPresenter3.r;
                        QContext qContext = baseFeedVideoAbstractPresenter3.getQContext();
                        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24((BaseFeedVideoAbstractPresenter) aObjectS128S0300000_24.l0, 539);
                        immerseBackButtonWrapper.getClass();
                        ImmerseBackButtonWrapper.LIZJ(commentListState, qContext, aLambdaS855S0100000_24);
                        return;
                    }
                }
                if (commentListState.LIZ != 1 || !((Ref.BooleanRef) aObjectS128S0300000_24.l2).element) {
                    return;
                }
                ((BaseFeedVideoAbstractPresenter) aObjectS128S0300000_24.l0).r.LIZ(c1025120cfr.getActivity(), ((BaseFeedVideoAbstractPresenter) aObjectS128S0300000_24.l0).getQContext(), new ALambdaS855S0100000_24((BaseFeedVideoAbstractPresenter) aObjectS128S0300000_24.l0, 540));
                BaseFeedVideoAbstractPresenter baseFeedVideoAbstractPresenter4 = (BaseFeedVideoAbstractPresenter) aObjectS128S0300000_24.l0;
                if (baseFeedVideoAbstractPresenter4.y == null) {
                    baseFeedVideoAbstractPresenter4.y = new AObjectS162S0100000_24(baseFeedVideoAbstractPresenter4, 71);
                }
                AObjectS162S0100000_24 aObjectS162S0100000_24 = baseFeedVideoAbstractPresenter4.y;
                if (aObjectS162S0100000_24 == null || (feedItemFragmentVMLJJJJLI = baseFeedVideoAbstractPresenter4.LJJJJLI()) == null || (mutableLiveData = feedItemFragmentVMLJJJJLI.d5) == null) {
                    return;
                }
                mutableLiveData.observe(c1025120cfr, aObjectS162S0100000_24);
            }
        }
    }

    public AObjectS128S0300000_24(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
