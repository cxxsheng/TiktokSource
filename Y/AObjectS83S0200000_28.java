package Y;

import X.AbstractC1306500jzh;
import X.C08SH;
import X.C0LMC;
import X.C0M4D;
import X.C0MRZ;
import X.C0XH9;
import X.C1222470hoA;
import X.C1298460jmj;
import X.C1301530jrg;
import X.C1305380jxt;
import X.C1319470kKc;
import X.C1319610kKq;
import X.C1319740kL3;
import X.C1319760kL5;
import X.C1319820kLB;
import X.C1320190kLm;
import X.C1328990kZy;
import X.C1329600kax;
import X.C1329660kb3;
import X.C1329940kbV;
import X.C1330020kbd;
import X.C1655106Ti;
import X.C2227308hI;
import X.C780220UcL;
import X.C786970UnE;
import X.C951603h1;
import X.InterfaceC1303900jvV;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartRoundImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.model.ChallengeMixFeed;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment;
import com.ss.android.ugc.aweme.challenge.ui.header.ChallengeHeaderWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.BasicInfoWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.NormalTitleWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.live.LiveDescWidget;
import com.ss.android.ugc.aweme.challenge.ui.lynx.LynxBaseAdapter;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.ChallengeECLiveCard;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketChatViewModel;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailFragmentPanel;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotInnerBugfixAb;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotArticlePresenter;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailBottomCommentPresenter;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailPageTypePresenter;
import com.ss.android.ugc.aweme.mix.playback.MixPlaybackViewModel;
import com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumMorePortraitFragment;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumTailFragmentVM;
import com.ss.android.ugc.aweme.teen.homepage.bottomview.MainBottomTabView;
import com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment;
import com.ss.android.ugc.aweme.teen.search.general.card.large_author.LargeAuthorItemDelegate;
import com.ss.android.ugc.aweme.teen.search.general.ui.widget.TeenSearchAuthorItemView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS29S0301000_1;
import kotlin.jvm.internal.ALambdaS302S0300000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class AObjectS83S0200000_28 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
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
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
        }
    }

    public static final void onChanged$12(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        HotSpotDetailPageTypePresenter hotSpotDetailPageTypePresenter = (HotSpotDetailPageTypePresenter) aObjectS83S0200000_28.l0;
        C1319820kLB c1319820kLB = (C1319820kLB) aObjectS83S0200000_28.l1;
        hotSpotDetailPageTypePresenter.getClass();
        HotSpotDetailPageTypePresenter.W(c1319820kLB);
    }

    public static final void onChanged$11(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        ((HotSpotDetailPageTypePresenter) aObjectS83S0200000_28.l0).V((C1319820kLB) aObjectS83S0200000_28.l1);
        HotSpotDetailPageTypePresenter hotSpotDetailPageTypePresenter = (HotSpotDetailPageTypePresenter) aObjectS83S0200000_28.l0;
        C1319820kLB c1319820kLB = (C1319820kLB) aObjectS83S0200000_28.l1;
        hotSpotDetailPageTypePresenter.getClass();
        HotSpotDetailPageTypePresenter.W(c1319820kLB);
    }

    public static final void onChanged$13(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        ((HotSpotDetailPageTypePresenter) aObjectS83S0200000_28.l0).V((C1319820kLB) aObjectS83S0200000_28.l1);
        HotSpotDetailPageTypePresenter hotSpotDetailPageTypePresenter = (HotSpotDetailPageTypePresenter) aObjectS83S0200000_28.l0;
        C1319820kLB c1319820kLB = (C1319820kLB) aObjectS83S0200000_28.l1;
        hotSpotDetailPageTypePresenter.getClass();
        HotSpotDetailPageTypePresenter.W(c1319820kLB);
    }

    public static final void onChanged$14(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        HotSpotDetailPageTypePresenter hotSpotDetailPageTypePresenter = (HotSpotDetailPageTypePresenter) aObjectS83S0200000_28.l0;
        C1319820kLB c1319820kLB = (C1319820kLB) aObjectS83S0200000_28.l1;
        hotSpotDetailPageTypePresenter.getClass();
        HotSpotDetailPageTypePresenter.W(c1319820kLB);
        ((HotSpotDetailPageTypePresenter) aObjectS83S0200000_28.l0).V((C1319820kLB) aObjectS83S0200000_28.l1);
    }

    public static final void onChanged$15(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        HotSpotDetailPageTypePresenter hotSpotDetailPageTypePresenter = (HotSpotDetailPageTypePresenter) aObjectS83S0200000_28.l0;
        C1319820kLB c1319820kLB = (C1319820kLB) aObjectS83S0200000_28.l1;
        hotSpotDetailPageTypePresenter.getClass();
        HotSpotDetailPageTypePresenter.W(c1319820kLB);
        ((HotSpotDetailPageTypePresenter) aObjectS83S0200000_28.l0).V((C1319820kLB) aObjectS83S0200000_28.l1);
    }

    public static final void onChanged$17(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C1319470kKc) aObjectS83S0200000_28.l0).W(((C1319820kLB) aObjectS83S0200000_28.l1).f);
        }
    }

    public static final void onChanged$3(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        final View view = (View) aObjectS83S0200000_28.l0;
        final BasicInfoWidget basicInfoWidget = (BasicInfoWidget) aObjectS83S0200000_28.l1;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0kao
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                boolean zAreEqual;
                Challenge challenge;
                BasicInfoWidget basicInfoWidget2 = basicInfoWidget;
                View view2 = view;
                ChallengeDetail challengeDetail = (ChallengeDetail) basicInfoWidget2.LJIJI().j.getValue();
                if (challengeDetail != null && (challenge = challengeDetail.getChallenge()) != null) {
                    zAreEqual = Intrinsics.areEqual(challenge.useUpdateVersion(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                if (zAreEqual) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bpb).setVisibility(8);
                    return;
                }
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                Rect rect3 = new Rect();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.a6j);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bpb);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getGlobalVisibleRect(rect);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getGlobalVisibleRect(rect2);
                SmartImageView smartImageView = basicInfoWidget2.n;
                if (smartImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
                    smartImageView = null;
                }
                smartImageView.getGlobalVisibleRect(rect3);
                int i = rect2.top - rect.bottom;
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (i >= C08SH.LIZ(8) && rect3.bottom > rect.bottom + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getHeight()) {
                    layoutParams2.addRule(8, R.id.avatar);
                    layoutParams2.addRule(3, 0);
                    layoutParams2.topMargin = 0;
                } else {
                    layoutParams2.addRule(3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getId());
                    layoutParams2.addRule(8, 0);
                    layoutParams2.topMargin = C08SH.LIZ(18);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
            }
        });
    }

    public static final void onChanged$9(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        HotSpotDetailBottomCommentPresenter hotSpotDetailBottomCommentPresenter = (HotSpotDetailBottomCommentPresenter) aObjectS83S0200000_28.l0;
        C1319820kLB c1319820kLB = (C1319820kLB) aObjectS83S0200000_28.l1;
        hotSpotDetailBottomCommentPresenter.getClass();
        hotSpotDetailBottomCommentPresenter.V(HotSpotDetailBottomCommentPresenter.W(c1319820kLB), !((Boolean) obj).booleanValue());
    }

    public static final void onChanged$22(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        ArrayList<Aweme> arrayList;
        C1301530jrg value = ((MixPlaybackViewModel) aObjectS83S0200000_28.l0).b.getValue();
        if (value != null && (arrayList = value.LIZIZ) != null) {
            new ALambdaS302S0300000_28((C0XH9) aObjectS83S0200000_28.l1, (C0XH9<Aweme>) arrayList, (ArrayList<Aweme>) aObjectS83S0200000_28.l0, (MixPlaybackViewModel) 4);
        }
    }

    public static final void onChanged$23(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        UrlModel urlModel;
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            ((PlayletCinemaFragment) aObjectS83S0200000_28.l0).v = false;
            SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
            if (seriesStructV2 != null) {
                urlModel = seriesStructV2.coverUrl;
            } else {
                urlModel = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.into((SmartRoundImageView) aObjectS83S0200000_28.l1);
            lightenImageRequestBuilderLoad.display();
        }
    }

    public static final void onChanged$27(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        String uid;
        User user = ((LargeAuthorItemDelegate) aObjectS83S0200000_28.l0).f;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(obj, uid)) {
            ((TeenSearchAuthorItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS83S0200000_28.l1, R.id.z9x)).E1(((LargeAuthorItemDelegate) aObjectS83S0200000_28.l0).f);
        }
    }

    public static final void onChanged$8(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRedPacketDetail failed: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        C0MRZ.LIZIZ("RedPacketOpenUtils", StringBuilderCache.release(sb));
        DmtToast.makeNeutralToast((FragmentActivity) aObjectS83S0200000_28.l0, R.string.__res_0x7f1147ba).show();
        ((LiveData) ((RedPacketChatViewModel) aObjectS83S0200000_28.l1).g.getValue()).removeObserver(aObjectS83S0200000_28);
    }

    public static final void onChanged$0(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        ChallengeDetailParam challengeDetailParam = ((ChallengeDetailFragment) aObjectS83S0200000_28.l0).o;
        if (challengeDetailParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailParam");
            challengeDetailParam = null;
        }
        if (!C1330020kbd.LIZJ(challengeDetailParam)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS83S0200000_28.l1, R.id.back_btn);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C951603h1.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS22S0200000_9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (ChallengeDetailFragment) aObjectS83S0200000_28.l0, 3));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS83S0200000_28.l1, R.id.bjp);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            C951603h1.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (ChallengeDetailFragment) aObjectS83S0200000_28.l0, 341));
        }
    }

    public static final void onChanged$10(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        Integer num = (Integer) obj;
        C1319610kKq c1319610kKq = ((HotSpotDetailBottomCommentPresenter) aObjectS83S0200000_28.l0).a;
        if (c1319610kKq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
            c1319610kKq = null;
        }
        if (Intrinsics.areEqual(c1319610kKq.a.getValue(), Boolean.TRUE)) {
            C780220UcL value = ((C1319820kLB) aObjectS83S0200000_28.l1).i.c.getValue();
            HotSpotDetailBottomCommentPresenter hotSpotDetailBottomCommentPresenter = (HotSpotDetailBottomCommentPresenter) aObjectS83S0200000_28.l0;
            C1319820kLB c1319820kLB = (C1319820kLB) aObjectS83S0200000_28.l1;
            hotSpotDetailBottomCommentPresenter.getClass();
            View viewW = HotSpotDetailBottomCommentPresenter.W(c1319820kLB);
            if (num != null && num.intValue() == 1) {
                ((HotSpotDetailBottomCommentPresenter) aObjectS83S0200000_28.l0).V(viewW, true);
                return;
            }
            if ((num == null || num.intValue() != 2 || (value != null && value.LIZIZ >= 0.5f)) && (value == null || value.LJFF || value.LIZIZ <= 0.5f)) {
                return;
            }
            ((HotSpotDetailBottomCommentPresenter) aObjectS83S0200000_28.l0).V(viewW, false);
        }
    }

    public static final void onChanged$16(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        Context context = ((C1319820kLB) aObjectS83S0200000_28.l0).a.getContext();
        if (context != null) {
            C1319760kL5 c1319760kL5 = (C1319760kL5) aObjectS83S0200000_28.l1;
            C1319820kLB c1319820kLB = (C1319820kLB) aObjectS83S0200000_28.l0;
            if (!c1319760kL5.a) {
                Map mapLJ = C1320190kLm.LJ(context, true);
                mapLJ.put("action_type", "pre");
                String hotSearch = c1319820kLB.c.getHotSearch();
                if (hotSearch == null) {
                    hotSearch = "";
                }
                mapLJ.put("trending_topic", hotSearch);
                c1319760kL5.a = true;
                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_video_request", (Map<String, String>) mapLJ, "com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailRequestEventPresenter", "com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailRequestEventPresenter$onBindSafe$1", "onChanged", "(Ljava/lang/Integer;)V", "0");
            }
        }
    }

    public static final void onChanged$19(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        float f;
        Boolean bool = (Boolean) obj;
        C0LMC c0lmc = ((C1319820kLB) aObjectS83S0200000_28.l0).e;
        Intrinsics.checkNotNull(c0lmc, "null cannot be cast to non-null type com.ss.android.ugc.aweme.hotspot.HotSpotDetailFragmentPanel");
        Intrinsics.checkNotNull(bool);
        ((HotSpotDetailFragmentPanel) c0lmc).o3 = bool.booleanValue();
        ((C1655106Ti) ((C1319820kLB) aObjectS83S0200000_28.l0).a.P0.getValue()).c.setValue(bool);
        if (!Intrinsics.areEqual(((C1319820kLB) aObjectS83S0200000_28.l0).h.h.getValue(), Boolean.TRUE)) {
            ((C1319820kLB) aObjectS83S0200000_28.l0).h.Zk1(!bool.booleanValue());
        }
        ViewPropertyAnimator duration = ((View) aObjectS83S0200000_28.l1).animate().setDuration(400L);
        if (bool.booleanValue()) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        duration.alpha(f).start();
    }

    public static final void onChanged$20(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        boolean z;
        Boolean value = ((C1319610kKq) aObjectS83S0200000_28.l0).j.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            C0LMC c0lmc = ((C1319820kLB) aObjectS83S0200000_28.l1).e;
            Intrinsics.checkNotNull(c0lmc, "null cannot be cast to non-null type com.ss.android.ugc.aweme.hotspot.HotSpotDetailFragmentPanel");
            HotSpotDetailFragmentPanel hotSpotDetailFragmentPanel = (HotSpotDetailFragmentPanel) c0lmc;
            if (Intrinsics.areEqual(((C1319610kKq) aObjectS83S0200000_28.l0).b.getValue(), bool)) {
                if (hotSpotDetailFragmentPanel.mPlayStateHelper.LIZ == 3) {
                    z = true;
                } else {
                    z = false;
                }
                hotSpotDetailFragmentPanel.C3 = z;
                hotSpotDetailFragmentPanel.pauseCurrentPlayerWithListener();
                return;
            }
            if (hotSpotDetailFragmentPanel.C3) {
                return;
            }
            CrashlyticsWrapper.log(4, "DetailFragmentPanel", "resume play by comment dialog dismiss");
            hotSpotDetailFragmentPanel.tryResumePlay();
        }
    }

    public static final void onChanged$21(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        Integer num = (Integer) obj;
        C0LMC c0lmc = ((C1319820kLB) aObjectS83S0200000_28.l0).e;
        Intrinsics.checkNotNull(num);
        Aweme awemeLLLJIL = c0lmc.LLLJIL(num.intValue());
        C1319740kL3 c1319740kL3 = (C1319740kL3) aObjectS83S0200000_28.l1;
        c1319740kL3.getClass();
        C1319820kLB c1319820kLB = null;
        if (C786970UnE.LIZJ(awemeLLLJIL)) {
            c1319740kL3.b = true;
            C1319820kLB c1319820kLB2 = c1319740kL3.a;
            if (c1319820kLB2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageContext");
            } else {
                c1319820kLB = c1319820kLB2;
            }
            c1319820kLB.i.j.setValue(Boolean.TRUE);
            return;
        }
        if (!c1319740kL3.b) {
            return;
        }
        c1319740kL3.b = false;
        C1319820kLB c1319820kLB3 = c1319740kL3.a;
        if (c1319820kLB3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageContext");
        } else {
            c1319820kLB = c1319820kLB3;
        }
        c1319820kLB.i.j.setValue(Boolean.FALSE);
    }

    public static final void onChanged$24(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 0) {
                List<TeenAlbumInfo> value = ((TeenAlbumTailFragmentVM) aObjectS83S0200000_28.l0).a.getValue();
                if (value != null) {
                    ((TeenAlbumMorePortraitFragment) aObjectS83S0200000_28.l1).setData(CollectionsKt___CollectionsKt.filterNotNull(value), true);
                    return;
                }
                return;
            }
            if (num.intValue() == -1) {
                ((TeenAlbumMorePortraitFragment) aObjectS83S0200000_28.l1).showEmpty();
            } else {
                if (num.intValue() != -2) {
                    return;
                }
                ((TeenAlbumMorePortraitFragment) aObjectS83S0200000_28.l1).showError();
            }
        }
    }

    public static final void onChanged$25(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        boolean z;
        C1305380jxt c1305380jxt = (C1305380jxt) aObjectS83S0200000_28.l0;
        boolean z2 = c1305380jxt.b;
        if (((Integer) obj).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        c1305380jxt.b = z;
        if (!z2 && ((C1305380jxt) aObjectS83S0200000_28.l0).b) {
            C1298460jmj.LIZ.onEvent("teen_message_red_show", new LinkedHashMap());
        }
        MainBottomTabView mainBottomTabView = (MainBottomTabView) aObjectS83S0200000_28.l1;
        boolean z3 = ((C1305380jxt) aObjectS83S0200000_28.l0).b;
        mainBottomTabView.getClass();
        AbstractC1306500jzh abstractC1306500jzhLIZ = mainBottomTabView.LIZ("TEEN_TAB_MESSAGE");
        if (abstractC1306500jzhLIZ != null) {
            if (z3) {
                abstractC1306500jzhLIZ.LJII();
            } else {
                abstractC1306500jzhLIZ.LIZ();
            }
        }
    }

    public static final void onChanged$26(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        C0M4D c0m4d;
        Integer num = (Integer) obj;
        Bundle bundle = (Bundle) aObjectS83S0200000_28.l0;
        if (bundle != null && bundle.getBoolean("fragment_recreate")) {
            return;
        }
        TeenAwemeListFragment teenAwemeListFragment = (TeenAwemeListFragment) aObjectS83S0200000_28.l1;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        if (iIntValue != -1) {
            RecyclerView recyclerView = teenAwemeListFragment.getRecyclerView();
            Object layoutManager2 = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof LinearLayoutManager) {
                linearLayoutManager = (LinearLayoutManager) layoutManager;
            } else {
                linearLayoutManager = null;
            }
            if (linearLayoutManager != null) {
                int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                if (iFindFirstCompletelyVisibleItemPosition <= iIntValue && iIntValue <= iFindLastCompletelyVisibleItemPosition) {
                    return;
                }
            }
            InterfaceC1303900jvV interfaceC1303900jvV = teenAwemeListFragment.j;
            if (interfaceC1303900jvV != null) {
                interfaceC1303900jvV.scrollToTop();
            }
            RecyclerView recyclerView2 = teenAwemeListFragment.getRecyclerView();
            if (recyclerView2 != null) {
                layoutManager2 = recyclerView2.getLayoutManager();
            }
            if (!(layoutManager2 instanceof C0M4D) || (c0m4d = (C0M4D) layoutManager2) == null) {
                return;
            }
            c0m4d.scrollToPositionWithOffset(iIntValue, 0);
            return;
        }
        teenAwemeListFragment.getClass();
    }

    public static final void onChanged$18(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        MutableLiveData<Boolean> mutableLiveData;
        final Integer num = (Integer) obj;
        if (HotspotInnerBugfixAb.LIZ()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "HotSpotArticlePresenter$initViewModel$3_onChanged");
            final HotSpotArticlePresenter hotSpotArticlePresenter = (HotSpotArticlePresenter) aObjectS83S0200000_28.l0;
            final C1319820kLB c1319820kLB = (C1319820kLB) aObjectS83S0200000_28.l1;
            transmitHandler.post(new Runnable() { // from class: X.0kL8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MutableLiveData<Boolean> mutableLiveData2;
                    Integer num2;
                    C1319610kKq c1319610kKq = hotSpotArticlePresenter.g;
                    if (c1319610kKq != null && (mutableLiveData2 = c1319610kKq.a) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                        C780220UcL value = c1319820kLB.i.c.getValue();
                        Integer num3 = num;
                        if (num3 != null && num3.intValue() == 1 && value != null && value.LIZIZ > 0.0f) {
                            hotSpotArticlePresenter.V(false);
                        } else {
                            Integer num4 = num;
                            if ((num4 != null && num4.intValue() == 2 && (value == null || value.LIZIZ < 0.5f)) || (value != null && !value.LJFF && value.LIZIZ > 0.5f)) {
                                hotSpotArticlePresenter.V(true);
                            }
                        }
                        Integer num5 = hotSpotArticlePresenter.h;
                        if (num5 != null && num5.intValue() == 1 && (num2 = num) != null && num2.intValue() == 0) {
                            hotSpotArticlePresenter.V(true);
                        }
                        hotSpotArticlePresenter.h = num;
                    }
                }
            });
            return;
        }
        C1319610kKq c1319610kKq = ((HotSpotArticlePresenter) aObjectS83S0200000_28.l0).g;
        if (c1319610kKq == null || (mutableLiveData = c1319610kKq.a) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return;
        }
        C780220UcL value = ((C1319820kLB) aObjectS83S0200000_28.l1).i.c.getValue();
        if (num != null && num.intValue() == 1) {
            ((HotSpotArticlePresenter) aObjectS83S0200000_28.l0).V(false);
            return;
        }
        if ((num == null || num.intValue() != 2 || (value != null && value.LIZIZ >= 0.5f)) && (value == null || value.LJFF || value.LIZIZ <= 0.5f)) {
            return;
        }
        ((HotSpotArticlePresenter) aObjectS83S0200000_28.l0).V(true);
    }

    public static final void onChanged$4(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        boolean z;
        int i;
        Challenge challenge = (Challenge) obj;
        Object parent = ((DmtTextView) aObjectS83S0200000_28.l0).getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        if (((View) parent).getLayoutDirection() == 1) {
            z = true;
        } else {
            z = false;
        }
        DmtTextView dmtTextView = (DmtTextView) aObjectS83S0200000_28.l0;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        dmtTextView.setGravity(i);
        if (challenge.useUpdateVersion().booleanValue()) {
            DmtTextView dmtTextView2 = (DmtTextView) aObjectS83S0200000_28.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("# ");
            sb.append(challenge.getChallengeName());
            dmtTextView2.setText(StringBuilderCache.release(sb));
            Boolean boolIsLightText = challenge.isLightText();
            Intrinsics.checkNotNullExpressionValue(boolIsLightText, "isLightText(...)");
            C1222470hoA.LIZIZ(boolIsLightText.booleanValue(), (DmtTextView) aObjectS83S0200000_28.l0);
            ((DmtTextView) aObjectS83S0200000_28.l0).setMaxLines(1);
        } else {
            DmtTextView dmtTextView3 = (DmtTextView) aObjectS83S0200000_28.l0;
            NormalTitleWidget normalTitleWidget = (NormalTitleWidget) aObjectS83S0200000_28.l1;
            Intrinsics.checkNotNull(challenge);
            normalTitleWidget.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('#');
            sb2.append(challenge.getChallengeName());
            dmtTextView3.setText(StringBuilderCache.release(sb2));
        }
        DmtTextView dmtTextView4 = (DmtTextView) aObjectS83S0200000_28.l0;
        TimonTransmit.android_view_View_post(dmtTextView4, new ARunnableS77S0300000_4(dmtTextView4, challenge, ((NormalTitleWidget) aObjectS83S0200000_28.l1).LJIJI().b, 0));
    }

    public static final void onChanged$5(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        Challenge challenge = (Challenge) obj;
        LiveDescWidget liveDescWidget = (LiveDescWidget) aObjectS83S0200000_28.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS83S0200000_28.l1, R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        liveDescWidget.f8879m = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LiveDescWidget liveDescWidget2 = (LiveDescWidget) aObjectS83S0200000_28.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS83S0200000_28.l1, R.id.h2p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        liveDescWidget2.n = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LiveDescWidget liveDescWidget3 = (LiveDescWidget) aObjectS83S0200000_28.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS83S0200000_28.l1, R.id._1_j_res_0x7f0ab77e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        liveDescWidget3.o = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        LiveDescWidget liveDescWidget4 = (LiveDescWidget) aObjectS83S0200000_28.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS83S0200000_28.l1, R.id.myf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        liveDescWidget4.p = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (TextUtils.isEmpty(challenge.getDesc())) {
            ((LiveDescWidget) aObjectS83S0200000_28.l0).b.setVisibility(8);
        } else {
            ChallengeDetailParam challengeDetailParam = ((LiveDescWidget) aObjectS83S0200000_28.l0).LJIJI().b;
            DmtTextView dmtTextView = ((LiveDescWidget) aObjectS83S0200000_28.l0).f8879m;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDescTv");
                dmtTextView = null;
            }
            ViewGroup viewGroup = ((LiveDescWidget) aObjectS83S0200000_28.l0).n;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mExpandContainer");
                viewGroup = null;
            }
            DmtTextView dmtTextView2 = ((LiveDescWidget) aObjectS83S0200000_28.l0).o;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mExpandTv");
                dmtTextView2 = null;
            }
            ImageView imageView = ((LiveDescWidget) aObjectS83S0200000_28.l0).p;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mExpandIv");
                imageView = null;
            }
            C1329600kax.LIZIZ(challengeDetailParam, challenge, dmtTextView, viewGroup, dmtTextView2, imageView, (View) aObjectS83S0200000_28.l1);
            ((LiveDescWidget) aObjectS83S0200000_28.l0).b.setVisibility(0);
        }
        ((LiveDescWidget) aObjectS83S0200000_28.l0).l.setValue(Unit.INSTANCE);
    }

    public static final void onChanged$6(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        ChallengeDetail challengeDetail = (ChallengeDetail) obj;
        List<ChallengeMixFeed> dynamicList = challengeDetail.getDynamicList();
        Challenge challenge = challengeDetail.getChallenge();
        boolean z = true;
        if (dynamicList != null && !dynamicList.isEmpty() && challenge != null) {
            ((C1329660kb3) aObjectS83S0200000_28.l0).b.setVisibility(0);
            C1329660kb3 c1329660kb3 = (C1329660kb3) aObjectS83S0200000_28.l0;
            if (c1329660kb3.f3201m == null) {
                View view = (View) aObjectS83S0200000_28.l1;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) view;
                if (!challenge.isCommerce() || challenge.useUpdateVersion().booleanValue()) {
                    z = false;
                }
                c1329660kb3.f3201m = new C1329940kbV(viewGroup, z);
            }
            C1329940kbV c1329940kbV = ((C1329660kb3) aObjectS83S0200000_28.l0).f3201m;
            if (c1329940kbV != null) {
                Iterator<T> it = dynamicList.iterator();
                while (it.hasNext()) {
                    ((ChallengeMixFeed) it.next()).LJ(challengeDetail.getLogPb());
                }
                LynxBaseAdapter lynxBaseAdapter = c1329940kbV.c;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : dynamicList) {
                    if (((ChallengeMixFeed) obj2).LIZLLL()) {
                        arrayList.add(obj2);
                    }
                }
                lynxBaseAdapter.b = arrayList;
                lynxBaseAdapter.notifyDataSetChanged();
            }
            ((C1329660kb3) aObjectS83S0200000_28.l0).n.setValue(Unit.INSTANCE);
            return;
        }
        ((C1329660kb3) aObjectS83S0200000_28.l0).b.setVisibility(8);
        ((C1329660kb3) aObjectS83S0200000_28.l0).n.setValue(Unit.INSTANCE);
    }

    public static final void onChanged$1(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) throws Resources.NotFoundException {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Number numberValueOf;
        ChallengeDetail challengeDetail = (ChallengeDetail) obj;
        Challenge challenge = challengeDetail.getChallenge();
        if (challenge != null && !CollectionUtils.isEmpty(challenge.getChallengeECLiveCardList()) && !TextUtils.isEmpty(challenge.getDesc())) {
            ((ChallengeHeaderWidget) aObjectS83S0200000_28.l0).u = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS83S0200000_28.l1, R.id._445_res_0x7f0ac990);
            ChallengeHeaderWidget challengeHeaderWidget = (ChallengeHeaderWidget) aObjectS83S0200000_28.l0;
            ViewStub viewStub = challengeHeaderWidget.u;
            if (viewStub != null) {
                boolean z = true;
                if (challengeHeaderWidget.v == null) {
                    final ViewPager viewPager = null;
                    if (1 != 0) {
                        viewStub.setLayoutResource(R.layout.__res_0x7f0d062b);
                        View viewInflate = viewStub.inflate();
                        challengeHeaderWidget.v = viewInflate;
                        if (viewInflate != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4po_res_0x7f0ac71f);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                        View view = challengeHeaderWidget.v;
                        if (view != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4pp_res_0x7f0ac720);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                        }
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        final int iDip2Px = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 18.0f);
                        final int iDip2Px2 = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 6.0f);
                        final int i = iDip2Px2 - iDip2Px;
                        View view2 = challengeHeaderWidget.v;
                        if (view2 != null) {
                            viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.eip);
                        }
                        final Ref.IntRef intRef = new Ref.IntRef();
                        List<ChallengeECLiveCard> challengeECLiveCardList = challenge.getChallengeECLiveCardList();
                        if (challengeECLiveCardList == null || challengeECLiveCardList.size() != 1) {
                            z = false;
                        }
                        if (z) {
                            numberValueOf = Float.valueOf(((ScreenUtils.getScreenWidth(challengeHeaderWidget.a) - (2 * UIUtils.dip2Px(challengeHeaderWidget.a, 16.0f))) / 300.0f) * 192.0f);
                        } else {
                            numberValueOf = Integer.valueOf((int) UIUtils.dip2Px(challengeHeaderWidget.a, 192.0f));
                        }
                        int iIntValue = numberValueOf.intValue();
                        final Ref.IntRef intRef2 = new Ref.IntRef();
                        if (viewPager != null) {
                            ALambdaS29S0301000_1 aLambdaS29S0301000_1 = new ALambdaS29S0301000_1(viewPager, intRef, intRef2, iIntValue, 0);
                            Activity activity = ViewUtils.getActivity(challengeHeaderWidget.a);
                            Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
                            Intrinsics.checkNotNull(challengeDetail);
                            Context context = challengeHeaderWidget.a;
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            final C1328990kZy c1328990kZy = new C1328990kZy(aLambdaS29S0301000_1, activity, challengeDetail, supportFragmentManager);
                            viewPager.setAdapter(c1328990kZy);
                            viewPager.setPageMargin(C08SH.LIZ(8));
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            final ViewPager viewPager2 = viewPager;
                            viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0hrb
                                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                public final void onPageScrollStateChanged(int i2) {
                                }

                                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                public final void onPageSelected(int i2) {
                                    if (i2 == 1) {
                                        Ref.BooleanRef booleanRef2 = booleanRef;
                                        if (!booleanRef2.element) {
                                            booleanRef2.element = true;
                                            C1328990kZy c1328990kZy2 = c1328990kZy;
                                            c1328990kZy2.getClass();
                                            CommerceChallengeServiceImpl.LJJ().LJI(c1328990kZy2.d);
                                        }
                                    }
                                }

                                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                public final void onPageScrolled(int i2, float f, int i3) {
                                    ViewGroup.LayoutParams layoutParams;
                                    ViewGroup.LayoutParams layoutParams2;
                                    if (i2 == 0 && f > 0.0f && f < 1.0f) {
                                        ViewGroup.LayoutParams layoutParams3 = viewPager.getLayoutParams();
                                        if (layoutParams3 != null) {
                                            layoutParams3.height = intRef.element + ((int) (intRef2.element * f));
                                        }
                                        View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                        if (view3 != null && (layoutParams2 = view3.getLayoutParams()) != null) {
                                            layoutParams2.width = (int) (iDip2Px + (i * f));
                                        }
                                        View view4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                        if (view4 != null && (layoutParams = view4.getLayoutParams()) != null) {
                                            layoutParams.width = (int) (iDip2Px2 - (i * f));
                                        }
                                        View view5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                        if (view5 != null) {
                                            view5.setAlpha(1 - (f * 0.5f));
                                        }
                                        View view6 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                        if (view6 != null) {
                                            view6.setAlpha((f * 0.5f) + 0.5f);
                                        }
                                        viewPager2.requestLayout();
                                    }
                                }
                            });
                        }
                    }
                }
            }
        }
    }

    public static final void onChanged$2(AObjectS83S0200000_28 aObjectS83S0200000_28, Object obj) {
        String shadowColor;
        String modColor;
        String imageUponCamera;
        ChallengeDetail challengeDetail = (ChallengeDetail) obj;
        Challenge challenge = challengeDetail.getChallenge();
        if (challenge != null && Intrinsics.areEqual(challenge.useUpdateVersion(), Boolean.TRUE)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS83S0200000_28.l0, R.id.blk);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS83S0200000_28.l0, R.id.bxl);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            Challenge challenge2 = challengeDetail.getChallenge();
            if (challenge2 == null || (shadowColor = challenge2.getShadowColor()) == null) {
                shadowColor = "#FFFFFF";
            }
            Challenge challenge3 = challengeDetail.getChallenge();
            if (challenge3 == null || (modColor = challenge3.getModColor()) == null) {
                modColor = "#FFFFFF";
            }
            try {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(shadowColor), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(modColor)});
                float fLIZ = C08SH.LIZ(8);
                float fLIZ2 = C08SH.LIZ(0);
                gradientDrawable.setCornerRadii(new float[]{fLIZ, fLIZ, fLIZ, fLIZ, fLIZ2, fLIZ2, fLIZ2, fLIZ2});
                Challenge challenge4 = challengeDetail.getChallenge();
                if (challenge4 != null && (imageUponCamera = challenge4.getImageUponCamera()) != null && imageUponCamera.length() != 0) {
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setCornerRadii(new float[]{fLIZ, fLIZ, fLIZ, fLIZ, fLIZ2, fLIZ2, fLIZ2, fLIZ2});
                    gradientDrawable2.setGradientType(1);
                    gradientDrawable2.setGradientRadius(C08SH.LIZ(210));
                    gradientDrawable2.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FF94BA"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FF94BA")});
                    gradientDrawable2.setGradientCenter(0.0f, 0.0f);
                    LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
                    ViewGroup viewGroup = ((ChallengeHeaderWidget) aObjectS83S0200000_28.l1).i;
                    if (viewGroup != null) {
                        viewGroup.setBackground(layerDrawable);
                        return;
                    }
                    return;
                }
                ViewGroup viewGroup2 = ((ChallengeHeaderWidget) aObjectS83S0200000_28.l1).i;
                if (viewGroup2 != null) {
                    viewGroup2.setBackground(gradientDrawable);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.he.ChallengeHeaderWidget$observeUseCommerceUpdateStyle$1", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
                ViewGroup viewGroup3 = ((ChallengeHeaderWidget) aObjectS83S0200000_28.l1).i;
                if (viewGroup3 != null) {
                    viewGroup3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")}));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x025f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$7(Y.AObjectS83S0200000_28 r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 1141
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS83S0200000_28.onChanged$7(Y.AObjectS83S0200000_28, java.lang.Object):void");
    }

    public AObjectS83S0200000_28(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS83S0200000_28(android.view.View r2, com.ss.android.ugc.aweme.challenge.ui.header.ChallengeHeaderWidget r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 1 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS83S0200000_28.<init>(android.view.View, com.ss.android.ugc.aweme.challenge.ui.header.ChallengeHeaderWidget, int):void");
    }
}
