package Y;

import X.AnonymousClass1457;
import X.C098S;
import X.C0VV3;
import X.C1206640hOd;
import X.C1240920iHv;
import X.C1295704vQ;
import X.C1347880l4R;
import X.C1671410tUG;
import X.C1672530tW4;
import X.C1678840tgF;
import X.C1908290zeK;
import X.C21604219a1;
import X.C787810Uoa;
import X.C788780Uq9;
import X.C807860Vfp;
import X.C816050Vt2;
import X.C816340VtV;
import X.C816770VuC;
import X.C817310Vv4;
import X.C817320Vv5;
import X.C817330Vv6;
import X.C817340Vv7;
import X.C817760Vvn;
import X.C818050VwG;
import X.C818060VwH;
import X.C818130VwO;
import X.C818370Vwm;
import X.C931430aEk;
import X.InterfaceC818090VwK;
import X.InterpolatorC1218690hi4;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedPhotosPageResumeState;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizlogic.login.feedbutton.LoginGuideButtonPresenter;
import com.ss.android.ugc.aweme.browserecord.BrowseRecordView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.chapter.FeedChapterDetailPresenter;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DanmakuQuickSettingPanel;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaAsyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.bottom_area.VisualSpeechSharePresenter;
import com.ss.android.ugc.aweme.flux.exp.FluxLifecycleBugFix;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.groot.vm.C2FeedQuestionnaireState;
import com.ss.android.ugc.aweme.im.incentive.IMIncentiveShareIconPresenter;
import com.ss.android.ugc.aweme.listen.musiccover.FeedListenAwemeMusicCoverPresenter;
import com.ss.android.ugc.aweme.local_test.services.comment.IDanmakuTestService;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.AdHintType;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedLVideoMidAdsBtnPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertComponent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.quick.presenter.ProfileFeedBottomCollectPresenter;
import com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMob4ServerPresenter;
import com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.tts.PlayingStatusStopEvent;
import com.ss.android.ugc.aweme.utils.FeedBottomCollectKevaUtil;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.android.ugc.aweme.widget.genericbtn.duet.DuetShootGuideActionPresenter;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class AObserverS249S0100000_19 implements Observer {
    public final int $t;
    public Object l0;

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
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
        }
    }

    public AObserverS249S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$15(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        ((Number) obj).intValue();
        ((BaseStoryProgressPresenter) aObserverS249S0100000_19.l0).getClass();
    }

    public static final void onChanged$17(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((DanmakuQuickSettingPanel) aObserverS249S0100000_19.l0).dismiss();
    }

    public static final void onChanged$3(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        ((DitoFragment) aObserverS249S0100000_19.l0).sW();
    }

    public static final void onChanged$4(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        ((DitoFragment) aObserverS249S0100000_19.l0).yW();
    }

    public static final void onChanged$46(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1206640hOd) aObserverS249S0100000_19.l0).LIZIZ(PlayingStatusStopEvent.Code.STOP_INTERRUPT_BY_RE_ANSWER);
    }

    public static final void onChanged$5(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        ((Number) obj).intValue();
        ((DitoFragment) aObserverS249S0100000_19.l0).HW();
    }

    public static final void onChanged$6(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((DitoFragment) aObserverS249S0100000_19.l0).IW();
    }

    public static final void onChanged$7(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        ((Number) obj).intValue();
        ((C1908290zeK) aObserverS249S0100000_19.l0).setVisibility(8);
    }

    public static final void onChanged$9(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        ((BrowseRecordView) aObserverS249S0100000_19.l0).x1 = ((Boolean) obj).booleanValue();
    }

    public static final void onChanged$0(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C818060VwH) aObserverS249S0100000_19.l0).V();
        C818060VwH c818060VwH = (C818060VwH) aObserverS249S0100000_19.l0;
        c818060VwH.bind(c818060VwH.videoItemParams);
    }

    public static final void onChanged$1(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        ((Number) obj).intValue();
        ((CommonPhotosInitPresenter) aObserverS249S0100000_19.l0).o.LIZ(new FeedPhotosPageResumeState(FeedPhotosPageResumeState.Type.PhotosPageResume));
    }

    public static final void onChanged$10(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        int i;
        C1672530tW4 it = (C1672530tW4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C818130VwO c818130VwO = (C818130VwO) aObserverS249S0100000_19.l0;
        View view = c818130VwO.f2358m;
        if (view != null) {
            if (c818130VwO.V(it.LIZIZ)) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
        }
    }

    public static final void onChanged$13(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C818370Vwm) aObserverS249S0100000_19.l0).getQuery().LJIIJ(R.id.g_8_res_0x7f0a3349).LJJIJIL().setBackgroundResource(R.drawable.__res_0x7f08113c);
    }

    public static final void onChanged$2(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C818050VwG) aObserverS249S0100000_19.l0).V();
        C818050VwG c818050VwG = (C818050VwG) aObserverS249S0100000_19.l0;
        c818050VwG.bind(c818050VwG.videoItemParams);
    }

    public static final void onChanged$20(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FeedBottomBaseRecWordPresenter feedBottomBaseRecWordPresenter = (FeedBottomBaseRecWordPresenter) aObserverS249S0100000_19.l0;
        boolean z = true;
        if (!zBooleanValue) {
            z = false;
        }
        feedBottomBaseRecWordPresenter.LJLILLLLZI(z);
    }

    public static final void onChanged$21(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((FeedBottomMaskPresenter) aObserverS249S0100000_19.l0).LJJLIIIJJI(null);
        }
    }

    public static final void onChanged$24(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C816340VtV) aObserverS249S0100000_19.l0).getQuery().LJIIJ(R.id._4_6_res_0x7f0acaaf).LJIIL();
    }

    public static final void onChanged$26(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        TextView textView = ((VisualSpeechSharePresenter) aObserverS249S0100000_19.l0).f10127m;
        if (textView != null) {
            if (charSequence == null || charSequence.length() == 0) {
                charSequence = "0";
            }
            textView.setText(charSequence);
        }
    }

    public static final void onChanged$34(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        Set scenes = (Set) obj;
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        FeedListenAwemeMusicCoverPresenter feedListenAwemeMusicCoverPresenter = (FeedListenAwemeMusicCoverPresenter) aObserverS249S0100000_19.l0;
        scenes.isEmpty();
        feedListenAwemeMusicCoverPresenter.getClass();
    }

    public static final void onChanged$40(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        boolean z;
        Intrinsics.checkNotNullParameter(it, "it");
        DynamicInsertComponent dynamicInsertComponent = (DynamicInsertComponent) aObserverS249S0100000_19.l0;
        if (it == C2FeedQuestionnaireState.PENDING) {
            z = true;
        } else {
            z = false;
        }
        dynamicInsertComponent.g = z;
    }

    public static final void onChanged$42(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedButtonFlashMob4ServerPresenter feedButtonFlashMob4ServerPresenter = (FeedButtonFlashMob4ServerPresenter) aObserverS249S0100000_19.l0;
        C816770VuC.LIZLLL(feedButtonFlashMob4ServerPresenter, feedButtonFlashMob4ServerPresenter.LJJIZ());
    }

    public static final void onChanged$43(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedButtonFlashMob4ServerPresenter feedButtonFlashMob4ServerPresenter = (FeedButtonFlashMob4ServerPresenter) aObserverS249S0100000_19.l0;
        C816770VuC.LIZLLL(feedButtonFlashMob4ServerPresenter, feedButtonFlashMob4ServerPresenter.LJJIZ());
    }

    public static final void onChanged$44(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedButtonFlashMobPresenter feedButtonFlashMobPresenter = (FeedButtonFlashMobPresenter) aObserverS249S0100000_19.l0;
        C816770VuC.LIZLLL(feedButtonFlashMobPresenter, feedButtonFlashMobPresenter.LJJIZ());
    }

    public static final void onChanged$45(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedButtonFlashMobPresenter feedButtonFlashMobPresenter = (FeedButtonFlashMobPresenter) aObserverS249S0100000_19.l0;
        C816770VuC.LIZLLL(feedButtonFlashMobPresenter, feedButtonFlashMobPresenter.LJJIZ());
    }

    public static final void onChanged$11(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C818370Vwm) aObserverS249S0100000_19.l0).getQuery().LJIIJ(R.id.g_8_res_0x7f0a3349).LJJIJIL().setBackgroundResource(R.drawable.__res_0x7f08113c);
        }
    }

    public static final void onChanged$12(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        String aid;
        C788780Uq9 it = (C788780Uq9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ) {
            String str = it.LIZ;
            Aweme aweme = ((C818370Vwm) aObserverS249S0100000_19.l0).q;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                ((C818370Vwm) aObserverS249S0100000_19.l0).getQuery().LJIIJ(R.id.g_8_res_0x7f0a3349).LJJIJIL().setBackgroundResource(R.drawable.__res_0x7f08113c);
            }
        }
    }

    public static final void onChanged$18(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((MensaAsyncPresenter) aObserverS249S0100000_19.l0).getQuery().LJJIJLIJ(0);
        } else {
            ((MensaAsyncPresenter) aObserverS249S0100000_19.l0).getQuery().LJIIL();
        }
    }

    public static final void onChanged$19(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Object service = ServiceManager.get().getService(IDanmakuTestService.class);
            Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
            ((IDanmakuTestService) service).onSwitchAweme(((C816050Vt2) aObserverS249S0100000_19.l0).videoItemParams.getAweme());
        }
    }

    public static final void onChanged$22(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue() && ((FeedBottomMaskPresenter) aObserverS249S0100000_19.l0).LJJLIIIJLJLI()) {
            FeedBottomMaskPresenter feedBottomMaskPresenter = (FeedBottomMaskPresenter) aObserverS249S0100000_19.l0;
            if (feedBottomMaskPresenter.E == FeedBottomMaskPresenter.VerifyResult.NORMAL) {
                feedBottomMaskPresenter.LJJLIIIJ(null);
            }
        }
    }

    public static final void onChanged$23(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        C1347880l4R c1347880l4R = (C1347880l4R) aObserverS249S0100000_19.l0;
        c1347880l4R.getClass();
        if (((Boolean) obj).booleanValue()) {
            TimonTransmit.android_view_View_post(c1347880l4R.c, new ARunnableS355S0100000_19(c1347880l4R, 14));
        } else {
            c1347880l4R.v = 0L;
        }
    }

    public static final void onChanged$27(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        String aid;
        C788780Uq9 it = (C788780Uq9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ) {
            String str = it.LIZ;
            Aweme aweme = ((IMIncentiveShareIconPresenter) aObserverS249S0100000_19.l0).g.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid) && Intrinsics.areEqual(it.LIZ, ((IMIncentiveShareIconPresenter) aObserverS249S0100000_19.l0).w)) {
                ((IMIncentiveShareIconPresenter) aObserverS249S0100000_19.l0).LJJJJL();
            }
        }
    }

    public static final void onChanged$28(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoItemParams videoItemParams = ((IMIncentiveShareIconPresenter) aObserverS249S0100000_19.l0).g;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(it, aid) && Intrinsics.areEqual(it, ((IMIncentiveShareIconPresenter) aObserverS249S0100000_19.l0).w)) {
            ((IMIncentiveShareIconPresenter) aObserverS249S0100000_19.l0).LJJJJL();
        }
    }

    public static final void onChanged$29(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoItemParams videoItemParams = ((IMIncentiveShareIconPresenter) aObserverS249S0100000_19.l0).g;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(it, aid) && Intrinsics.areEqual(it, ((IMIncentiveShareIconPresenter) aObserverS249S0100000_19.l0).w)) {
            ((IMIncentiveShareIconPresenter) aObserverS249S0100000_19.l0).LJJJJL();
        }
    }

    public static final void onChanged$33(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        Set scenes = (Set) obj;
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        ((FeedListenAwemeMusicCoverPresenter) aObserverS249S0100000_19.l0).v = !scenes.isEmpty();
        FeedListenAwemeMusicCoverPresenter feedListenAwemeMusicCoverPresenter = (FeedListenAwemeMusicCoverPresenter) aObserverS249S0100000_19.l0;
        if (feedListenAwemeMusicCoverPresenter.v) {
            View view = feedListenAwemeMusicCoverPresenter.getView();
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = feedListenAwemeMusicCoverPresenter.getView();
        if (view2 == null) {
            return;
        }
        view2.setVisibility(0);
    }

    public static final void onChanged$35(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        LottieAnimationView lottieAnimationViewLJJJIL;
        LottieAnimationView lottieAnimationViewLJJJIL2;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedListenAwemeMusicCoverPresenter feedListenAwemeMusicCoverPresenter = (FeedListenAwemeMusicCoverPresenter) aObserverS249S0100000_19.l0;
        LottieAnimationView lottieAnimationViewLJJJIL3 = feedListenAwemeMusicCoverPresenter.LJJJIL();
        if (lottieAnimationViewLJJJIL3 != null && lottieAnimationViewLJJJIL3.getVisibility() == 0 && (lottieAnimationViewLJJJIL = feedListenAwemeMusicCoverPresenter.LJJJIL()) != null && lottieAnimationViewLJJJIL.isAnimating() && (lottieAnimationViewLJJJIL2 = feedListenAwemeMusicCoverPresenter.LJJJIL()) != null) {
            lottieAnimationViewLJJJIL2.pauseAnimation();
        }
    }

    public static final void onChanged$36(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        LottieAnimationView lottieAnimationViewLJJJIL;
        LottieAnimationView lottieAnimationViewLJJJIL2;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedListenAwemeMusicCoverPresenter feedListenAwemeMusicCoverPresenter = (FeedListenAwemeMusicCoverPresenter) aObserverS249S0100000_19.l0;
        LottieAnimationView lottieAnimationViewLJJJIL3 = feedListenAwemeMusicCoverPresenter.LJJJIL();
        if (lottieAnimationViewLJJJIL3 != null && lottieAnimationViewLJJJIL3.getVisibility() == 0 && (lottieAnimationViewLJJJIL = feedListenAwemeMusicCoverPresenter.LJJJIL()) != null && !lottieAnimationViewLJJJIL.isAnimating() && (lottieAnimationViewLJJJIL2 = feedListenAwemeMusicCoverPresenter.LJJJIL()) != null) {
            lottieAnimationViewLJJJIL2.resumeAnimation();
        }
    }

    public static final void onChanged$38(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        AnonymousClass1457 anonymousClass1457;
        if (((Boolean) obj).booleanValue()) {
            FeedLVideoMidAdsBtnPresenter feedLVideoMidAdsBtnPresenter = (FeedLVideoMidAdsBtnPresenter) aObserverS249S0100000_19.l0;
            VideoItemParams videoItemParams = feedLVideoMidAdsBtnPresenter.a;
            if (videoItemParams != null && videoItemParams.getAweme() != null && (anonymousClass1457 = feedLVideoMidAdsBtnPresenter.d) != null) {
                anonymousClass1457.g = "other";
                return;
            }
            return;
        }
        FeedLVideoMidAdsBtnPresenter feedLVideoMidAdsBtnPresenter2 = (FeedLVideoMidAdsBtnPresenter) aObserverS249S0100000_19.l0;
        VideoItemParams videoItemParams2 = feedLVideoMidAdsBtnPresenter2.a;
        if (videoItemParams2 == null || videoItemParams2.getAweme() == null) {
            return;
        }
        feedLVideoMidAdsBtnPresenter2.o = false;
        feedLVideoMidAdsBtnPresenter2.n = "";
    }

    public static final void onChanged$47(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            DuetShootGuideActionPresenter duetShootGuideActionPresenter = (DuetShootGuideActionPresenter) aObserverS249S0100000_19.l0;
            VideoItemParams videoItemParams = duetShootGuideActionPresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
            if (duetShootGuideActionPresenter.shouldShow(videoItemParams)) {
                VideoItemParams videoItemParams2 = duetShootGuideActionPresenter.videoItemParams;
                Intrinsics.checkNotNullExpressionValue(videoItemParams2, "videoItemParams");
                C816770VuC.LIZLLL(duetShootGuideActionPresenter, videoItemParams2);
                return;
            }
            return;
        }
        View view = ((DuetShootGuideActionPresenter) aObserverS249S0100000_19.l0).b;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    public static final void onChanged$14(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        long jLongValue;
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId2;
        ((Number) obj).intValue();
        Aweme aweme = (Aweme) aObserverS249S0100000_19.l0;
        long jLongValue2 = 0;
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId2 = awemeRawAdLIZIZ2.getCreativeId()) != null) {
            jLongValue = creativeId2.longValue();
        } else {
            jLongValue = 0;
        }
        C787810Uoa.LIZ((int) (jLongValue ^ (jLongValue >>> 32)));
        Aweme aweme2 = (Aweme) aObserverS249S0100000_19.l0;
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            jLongValue2 = creativeId.longValue();
        }
        C787810Uoa.LJ((int) (jLongValue2 ^ (jLongValue2 >>> 32)), ConvertPageType.OTHER_APP_PAGE);
    }

    public static final void onChanged$16(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        View view;
        Context context;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (((FeedChapterDetailPresenter) aObserverS249S0100000_19.l0).getQuery().isVisible() && zBooleanValue) {
            if (C0VV3.LIZIZ(((FeedChapterDetailPresenter) aObserverS249S0100000_19.l0).getQContext().activity())) {
                FeedChapterDetailPresenter.U((FeedChapterDetailPresenter) aObserverS249S0100000_19.l0, "share_chapter_to_message", null, 2);
            }
            InterfaceC818090VwK componentContext = ((FeedChapterDetailPresenter) aObserverS249S0100000_19.l0).getComponentContext();
            if (componentContext != null && (view = componentContext.getView()) != null && (context = view.getContext()) != null) {
                C0VV3.LIZJ(C1295704vQ.LIZ(context));
            }
            ((FeedChapterDetailPresenter) aObserverS249S0100000_19.l0).T();
        }
    }

    public static final void onChanged$25(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        C21604219a1 c21604219a1 = (C21604219a1) aObserverS249S0100000_19.l0;
        c21604219a1.getClass();
        Aweme aweme = c21604219a1.h;
        String str = c21604219a1.i;
        if (aweme != null && obj != null) {
            Pair[] pairArr = new Pair[4];
            if (str == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("enter_from", str);
            pairArr[1] = TuplesKt.to("is_delay", String.valueOf(false));
            pairArr[2] = TuplesKt.to("aid", obj);
            pairArr[3] = TuplesKt.to("exp", String.valueOf(FluxLifecycleBugFix.LIZ()));
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            if (!Intrinsics.areEqual(aweme.getAid(), obj)) {
                C1240920iHv.LIZJ("checkAvatarModelWrong", mapMapOf);
            }
        }
    }

    public static final void onChanged$30(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        String aid;
        Aweme aweme;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object second = it.getSecond();
        VideoItemParams videoItemParams = ((IMIncentiveShareIconPresenter) aObserverS249S0100000_19.l0).g;
        Aweme aweme2 = null;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(second, aid) && Intrinsics.areEqual(it.getSecond(), ((IMIncentiveShareIconPresenter) aObserverS249S0100000_19.l0).w)) {
            IMIncentiveShareIconPresenter iMIncentiveShareIconPresenter = (IMIncentiveShareIconPresenter) aObserverS249S0100000_19.l0;
            VideoItemParams videoItemParams2 = iMIncentiveShareIconPresenter.g;
            if (videoItemParams2 != null) {
                aweme2 = videoItemParams2.getAweme();
            }
            iMIncentiveShareIconPresenter.LJJJJJL(aweme2, ((Number) it.getFirst()).floatValue());
        }
    }

    public static final void onChanged$8(AObserverS249S0100000_19 aObserverS249S0100000_19, Object it) {
        String aid;
        Intrinsics.checkNotNullParameter(it, "it");
        Set<String> set = C807860Vfp.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("首次播放完毕");
        Aweme aweme = ((LoginGuideButtonPresenter) aObserverS249S0100000_19.l0).j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C807860Vfp.LIZ(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(it, ((LoginGuideButtonPresenter) aObserverS249S0100000_19.l0).videoItemParams.getAweme().getAid())) {
            LoginGuideButtonPresenter loginGuideButtonPresenter = (LoginGuideButtonPresenter) aObserverS249S0100000_19.l0;
            if (C807860Vfp.LIZJ(loginGuideButtonPresenter.j, loginGuideButtonPresenter.h, true, false)) {
                LoginGuideButtonPresenter loginGuideButtonPresenter2 = (LoginGuideButtonPresenter) aObserverS249S0100000_19.l0;
                loginGuideButtonPresenter2.n.showBtn(new ALambdaS903S0100000_19(loginGuideButtonPresenter2, 405));
            }
        }
    }

    public static final void onChanged$31(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        CharSequence text;
        JSONObject jSONObject;
        String eventType;
        String groupIdForMob;
        String uid;
        String str;
        Aweme aweme;
        MixStruct mixInfo;
        Aweme aweme2;
        User author;
        Aweme aweme3;
        FeedParam feedParamLJJ;
        String searchParams;
        if (((Boolean) obj).booleanValue() && C1678840tgF.LIZ(((FeedListenAwemeMusicCoverPresenter) aObserverS249S0100000_19.l0).g)) {
            FeedListenAwemeMusicCoverPresenter feedListenAwemeMusicCoverPresenter = (FeedListenAwemeMusicCoverPresenter) aObserverS249S0100000_19.l0;
            if (feedListenAwemeMusicCoverPresenter.w) {
                VideoItemParams videoItemParams = feedListenAwemeMusicCoverPresenter.g;
                AppCompatTextView appCompatTextView = (AppCompatTextView) feedListenAwemeMusicCoverPresenter.z.getValue();
                Aweme aweme4 = null;
                if (appCompatTextView != null) {
                    text = appCompatTextView.getText();
                } else {
                    text = null;
                }
                String strValueOf = String.valueOf(text);
                if (videoItemParams == null || (feedParamLJJ = videoItemParams.LJJ()) == null || (searchParams = feedParamLJJ.getSearchParams()) == null || (jSONObject = StringExt_androidKt.toJSONObjectOrNull(searchParams)) == null) {
                    jSONObject = new JSONObject();
                }
                String strOptString = jSONObject.optString("search_id");
                String str2 = "";
                if (strOptString == null) {
                    strOptString = "";
                }
                String strOptString2 = jSONObject.optString("search_result_id");
                if (strOptString2 != null) {
                    str2 = strOptString2;
                }
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                if (videoItemParams != null) {
                    eventType = videoItemParams.getEventType();
                } else {
                    eventType = null;
                }
                eventMapBuilder.appendParam("enter_from", eventType);
                eventMapBuilder.appendParam("tab_name", C1671410tUG.LIZIZ(videoItemParams));
                if (videoItemParams != null && (aweme3 = videoItemParams.getAweme()) != null) {
                    groupIdForMob = aweme3.getGroupIdForMob();
                } else {
                    groupIdForMob = null;
                }
                eventMapBuilder.appendParam("group_id", groupIdForMob);
                if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null && (author = aweme2.getAuthor()) != null) {
                    uid = author.getUid();
                } else {
                    uid = null;
                }
                eventMapBuilder.appendParam("author_id", uid);
                eventMapBuilder.appendParam("search_id", strOptString);
                eventMapBuilder.appendParam("search_result_id", str2);
                if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (mixInfo = aweme.getMixInfo()) != null) {
                    str = mixInfo.mixId;
                } else {
                    str = null;
                }
                eventMapBuilder.appendParam("from_mix_id", str);
                eventMapBuilder.appendParam("text", strValueOf);
                if (videoItemParams != null) {
                    aweme4 = videoItemParams.getAweme();
                }
                C931430aEk.LIZ(eventMapBuilder, aweme4);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_video_music_cover_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.listen.musiccover.MusicCoverMobHelper", "com.ss.android.ugc.aweme.listen.musiccover.MusicCoverMobHelper", "listenAwemeMusicCoverShowEvent", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Ljava/lang/String;)V", "0");
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$32(Y.AObserverS249S0100000_19 r3, java.lang.Object r4) {
        /*
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r4.hashCode()
            java.lang.String r2 = "mute_cover"
            switch(r0) {
                case -1413531289: goto L11;
                case -1105593197: goto L23;
                case -1091421752: goto L1a;
                case 1086003932: goto L57;
                default: goto L10;
            }
        L10:
            return
        L11:
            java.lang.String r0 = "fade_out_icon_and_text"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L60
            return
        L1a:
            java.lang.String r0 = "fade_in"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L2b
            return
        L23:
            java.lang.String r0 = "show_mute_cover"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L10
        L2b:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.listen.musiccover.FeedListenAwemeMusicCoverPresenter r0 = (com.ss.android.ugc.aweme.listen.musiccover.FeedListenAwemeMusicCoverPresenter) r0
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r0.u
            if (r0 == 0) goto L3f
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.util.Set<java.lang.String>> r0 = r0.V4
            if (r0 == 0) goto L3f
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            if (r1 != 0) goto L44
        L3f:
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
        L44:
            r1.add(r2)
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.listen.musiccover.FeedListenAwemeMusicCoverPresenter r0 = (com.ss.android.ugc.aweme.listen.musiccover.FeedListenAwemeMusicCoverPresenter) r0
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r0.u
            if (r0 == 0) goto L10
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.util.Set<java.lang.String>> r0 = r0.V4
            if (r0 == 0) goto L10
            r0.postValue(r1)
            return
        L57:
            java.lang.String r0 = "fade_out_single_icon"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L60
            return
        L60:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.listen.musiccover.FeedListenAwemeMusicCoverPresenter r0 = (com.ss.android.ugc.aweme.listen.musiccover.FeedListenAwemeMusicCoverPresenter) r0
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r0.u
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.util.Set<java.lang.String>> r0 = r0.V4
            if (r0 == 0) goto L74
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            if (r1 != 0) goto L79
        L74:
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
        L79:
            r1.remove(r2)
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.listen.musiccover.FeedListenAwemeMusicCoverPresenter r0 = (com.ss.android.ugc.aweme.listen.musiccover.FeedListenAwemeMusicCoverPresenter) r0
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r0.u
            if (r0 == 0) goto L10
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.util.Set<java.lang.String>> r0 = r0.V4
            if (r0 == 0) goto L10
            r0.postValue(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS249S0100000_19.onChanged$32(Y.AObserverS249S0100000_19, java.lang.Object):void");
    }

    public static final void onChanged$41(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        String desc;
        String authorUid;
        String aid;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageSelectedLiveData ");
        Aweme awemeLJJIJLIJ = ((ProfileFeedBottomCollectPresenter) aObserverS249S0100000_19.l0).LJJIJLIJ();
        Boolean boolValueOf = null;
        String aid2 = null;
        if (awemeLJJIJLIJ != null) {
            desc = awemeLJJIJLIJ.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        StringBuilderCache.release(sb);
        if (zBooleanValue) {
            if (ProfileFeedBottomCollectPresenter.u) {
                View viewLJJIJL = ((ProfileFeedBottomCollectPresenter) aObserverS249S0100000_19.l0).getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743).LJJIJL();
                if (viewLJJIJL != null) {
                    viewLJJIJL.setVisibility(8);
                    return;
                }
                return;
            }
            ProfileFeedBottomCollectPresenter profileFeedBottomCollectPresenter = (ProfileFeedBottomCollectPresenter) aObserverS249S0100000_19.l0;
            if (!profileFeedBottomCollectPresenter.s) {
                return;
            }
            Aweme awemeLJJIJLIJ2 = profileFeedBottomCollectPresenter.LJJIJLIJ();
            if (awemeLJJIJLIJ2 == null || (authorUid = awemeLJJIJLIJ2.getAuthorUid()) == null) {
                authorUid = "";
            }
            Aweme awemeLJJIJLIJ3 = ((ProfileFeedBottomCollectPresenter) aObserverS249S0100000_19.l0).LJJIJLIJ();
            if (awemeLJJIJLIJ3 == null || (aid = awemeLJJIJLIJ3.getAid()) == null) {
                aid = "";
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", "personal_homepage");
            eventMapBuilder.appendParam("button_type", "btn_interaction");
            eventMapBuilder.appendParam("author_id", authorUid);
            eventMapBuilder.appendParam("group_id", aid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_add_favourite_folder_btn", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.quick.presenter.ProfileFeedBottomCollectPresenter", "com.ss.android.ugc.aweme.profile.quick.presenter.ProfileFeedBottomCollectPresenter", "mobShowAddFavouriteFolderBtn", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            ProfileFeedBottomCollectPresenter profileFeedBottomCollectPresenter2 = (ProfileFeedBottomCollectPresenter) aObserverS249S0100000_19.l0;
            profileFeedBottomCollectPresenter2.s = false;
            Lazy lazy = FeedBottomCollectKevaUtil.LIZ;
            Aweme awemeLJJIJLIJ4 = profileFeedBottomCollectPresenter2.LJJIJLIJ();
            if (awemeLJJIJLIJ4 != null) {
                aid2 = awemeLJJIJLIJ4.getAid();
            }
            if (aid2 != null && aid2.length() != 0) {
                long j = FeedBottomCollectKevaUtil.LIZIZ().getLong("feed_bottom_collect_last_clear_time", -1L);
                if (j == -1) {
                    FeedBottomCollectKevaUtil.LIZIZ().storeLong("feed_bottom_collect_last_clear_time", System.currentTimeMillis());
                } else if (System.currentTimeMillis() - j > 15552000000L) {
                    FeedBottomCollectKevaUtil.LIZIZ().storeString("feed_bottom_collect_aid_list", "");
                    FeedBottomCollectKevaUtil.LIZIZ.clear();
                    FeedBottomCollectKevaUtil.LIZIZ().storeLong("feed_bottom_collect_last_clear_time", System.currentTimeMillis());
                }
                FeedBottomCollectKevaUtil.LIZIZ.add(aid2);
                String string = FeedBottomCollectKevaUtil.LIZIZ().getString("feed_bottom_collect_aid_list", "");
                Keva kevaLIZIZ = FeedBottomCollectKevaUtil.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(string);
                sb2.append('-');
                sb2.append(aid2);
                kevaLIZIZ.storeString("feed_bottom_collect_aid_list", StringBuilderCache.release(sb2));
            }
            long j2 = FeedBottomCollectKevaUtil.LIZIZ().getLong("feed_bottom_collect_2_show_time", 0L);
            FeedBottomCollectKevaUtil.LIZIZ().storeLong("feed_bottom_collect_2_show_time", System.currentTimeMillis());
            long j3 = FeedBottomCollectKevaUtil.LIZIZ().getLong("feed_bottom_collect_1_show_time", 0L);
            FeedBottomCollectKevaUtil.LIZIZ().storeLong("feed_bottom_collect_1_show_time", j2);
            FeedBottomCollectKevaUtil.LIZIZ().storeLong("feed_bottom_collect_0_show_time", j3);
            ProfileFeedBottomCollectPresenter.u = true;
            return;
        }
        View viewLJJIJL2 = ((ProfileFeedBottomCollectPresenter) aObserverS249S0100000_19.l0).getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743).LJJIJL();
        if (viewLJJIJL2 != null) {
            boolValueOf = Boolean.valueOf(ViewExtensionsKt.isVisibile(viewLJJIJL2));
        }
        if (!C098S.LIZIZ(boolValueOf)) {
            return;
        }
        ((ProfileFeedBottomCollectPresenter) aObserverS249S0100000_19.l0).LJJJJLI();
    }

    public static final void onChanged$37(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        AdHintType adHintType;
        AdHintType adHintType2;
        View view;
        TextView textView;
        TextView textView2;
        TextView textView3;
        AdHintType adHintType3;
        String strRelease;
        View view2;
        CharSequence text;
        TextView textView4;
        AdHintType adHintType4;
        long j;
        InterpolatorC1218690hi4 interpolatorC1218690hi4;
        C817310Vv4 value = (C817310Vv4) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        C817330Vv6 c817330Vv6 = (C817330Vv6) aObserverS249S0100000_19.l0;
        c817330Vv6.getClass();
        int i = C817340Vv7.LIZ[value.LIZ.ordinal()];
        AdHintType adHintType5 = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C817310Vv4 c817310Vv4 = c817330Vv6.x;
                    if (c817310Vv4 != null && c817310Vv4.LIZ != AdHintType.MAIN_CONTENT_PLAYING) {
                        ALog.i("LandscapeMLVideoMidAdsTipPresenter", "enterMainContent");
                        C817310Vv4 c817310Vv42 = c817330Vv6.x;
                        if (c817310Vv42 != null) {
                            adHintType4 = c817310Vv42.LIZ;
                        } else {
                            adHintType4 = null;
                        }
                        AdHintType adHintType6 = AdHintType.ENTER_MID_ADS_HINT;
                        if (adHintType4 == adHintType6) {
                            j = 340;
                        } else {
                            j = 540;
                        }
                        if (c817310Vv42 != null) {
                            adHintType5 = c817310Vv42.LIZ;
                        }
                        if (adHintType5 == adHintType6) {
                            interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f);
                        } else {
                            interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.0f, 0.4f, 0.2f, 1.0f);
                        }
                        c817330Vv6.LLLIILIL(false, j, interpolatorC1218690hi4);
                    }
                    c817330Vv6.E = "";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                TextView textView5 = c817330Vv6.z;
                if (textView5 != null) {
                    textView5.setText(String.valueOf(value.LIZIZ));
                }
                if (value.LJ) {
                    if (!c817330Vv6.D && value.LIZLLL != -1.0f) {
                        c817330Vv6.D = true;
                        TextView textView6 = c817330Vv6.C;
                        if (textView6 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS32S0200000_19(c817330Vv6, value, 32));
                        }
                    }
                    TextView textView7 = c817330Vv6.B;
                    if (textView7 != null) {
                        text = textView7.getText();
                    } else {
                        text = null;
                    }
                    if (!TextUtils.equals(text, "可跳过广告") && (textView4 = c817330Vv6.B) != null) {
                        textView4.setText("可跳过广告");
                    }
                    TextView textView8 = c817330Vv6.C;
                    if (textView8 == null || textView8.getVisibility() != 0) {
                        TextView textView9 = c817330Vv6.C;
                        if (textView9 != null) {
                            textView9.setVisibility(0);
                        }
                        TextView textView10 = c817330Vv6.C;
                        if (textView10 != null) {
                            Animator animator = c817330Vv6.H;
                            if (animator != null) {
                                animator.cancel();
                            }
                            c817330Vv6.H = null;
                            TextView textView11 = c817330Vv6.C;
                            if (textView11 != null) {
                                textView11.setAlpha(1.0f);
                            }
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView10, "alpha", 0.0f, 1.0f);
                            objectAnimatorOfFloat.setDuration(200L);
                            objectAnimatorOfFloat.setInterpolator(new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f));
                            c817330Vv6.H = objectAnimatorOfFloat;
                            objectAnimatorOfFloat.start();
                        }
                    }
                } else {
                    TextView textView12 = c817330Vv6.C;
                    if ((textView12 == null || textView12.getVisibility() != 8) && (textView = c817330Vv6.C) != null) {
                        textView.setVisibility(8);
                    }
                    TextView textView13 = c817330Vv6.B;
                    if (textView13 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(value.LIZJ);
                        sb.append("s后可跳过广告");
                        textView13.setText(StringBuilderCache.release(sb));
                    }
                }
                TextView textView14 = c817330Vv6.A;
                if ((textView14 == null || textView14.getVisibility() != 0) && (textView2 = c817330Vv6.A) != null) {
                    textView2.setVisibility(0);
                }
                TextView textView15 = c817330Vv6.B;
                if ((textView15 == null || textView15.getVisibility() != 0) && (textView3 = c817330Vv6.B) != null) {
                    textView3.setVisibility(0);
                }
                View view3 = c817330Vv6.y;
                if (view3 != null && view3.getVisibility() == 8 && (view2 = c817330Vv6.y) != null) {
                    ViewExtensionsKt.LJIIIIZZ(view2);
                }
                C817310Vv4 c817310Vv43 = c817330Vv6.x;
                if (c817310Vv43 != null) {
                    adHintType3 = c817310Vv43.LIZ;
                } else {
                    adHintType3 = null;
                }
                if (adHintType3 != AdHintType.MID_ADS_PLAYING) {
                    c817330Vv6.LLLIILIL(true, 540L, new InterpolatorC1218690hi4(0.0f, 0.4f, 0.2f, 1.0f));
                }
                if (value.LJ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(value.LIZIZ);
                    sb2.append("|可跳过广告");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(value.LIZIZ);
                    sb3.append('|');
                    sb3.append(value.LIZJ);
                    sb3.append("s后可跳过广告");
                    strRelease = StringBuilderCache.release(sb3);
                }
                c817330Vv6.E = strRelease;
                c817330Vv6.LLLIL();
            }
        } else {
            C817310Vv4 c817310Vv44 = c817330Vv6.x;
            if (c817310Vv44 != null) {
                adHintType = c817310Vv44.LIZ;
            } else {
                adHintType = null;
            }
            AdHintType adHintType7 = AdHintType.ENTER_MID_ADS_HINT;
            if (adHintType != adHintType7) {
                ALog.i("LandscapeMLVideoMidAdsTipPresenter", "enterMidAdHint");
                TextView textView16 = c817330Vv6.z;
                if (textView16 != null) {
                    textView16.setText(C817760Vvn.LJFF(R.string.__res_0x7f115548));
                }
                TextView textView17 = c817330Vv6.A;
                if (textView17 != null) {
                    textView17.setVisibility(8);
                }
                TextView textView18 = c817330Vv6.B;
                if (textView18 != null) {
                    textView18.setVisibility(8);
                }
                TextView textView19 = c817330Vv6.C;
                if (textView19 != null) {
                    textView19.setVisibility(8);
                }
            }
            View view4 = c817330Vv6.y;
            if (view4 != null && view4.getVisibility() == 8 && (view = c817330Vv6.y) != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
            C817310Vv4 c817310Vv45 = c817330Vv6.x;
            if (c817310Vv45 != null) {
                adHintType2 = c817310Vv45.LIZ;
            } else {
                adHintType2 = null;
            }
            if (adHintType2 != adHintType7) {
                c817330Vv6.LLLIILIL(true, 340L, new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f));
            }
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115548);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            c817330Vv6.E = strLJFF;
            c817330Vv6.LLLIL();
        }
        c817330Vv6.x = value;
    }

    public static final void onChanged$39(AObserverS249S0100000_19 aObserverS249S0100000_19, Object obj) {
        AdHintType adHintType;
        AdHintType adHintType2;
        LinearLayout linearLayout;
        TextView textView;
        TextView textView2;
        String strRelease;
        CharSequence text;
        TextView textView3;
        View view;
        MutableLiveData<Boolean> mutableLiveData;
        C817310Vv4 value = (C817310Vv4) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        FeedLVideoMidAdsBtnPresenter feedLVideoMidAdsBtnPresenter = (FeedLVideoMidAdsBtnPresenter) aObserverS249S0100000_19.l0;
        feedLVideoMidAdsBtnPresenter.getClass();
        int i = C817320Vv5.LIZ[value.LIZ.ordinal()];
        AdHintType adHintType3 = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    View view2 = feedLVideoMidAdsBtnPresenter.h;
                    if ((view2 != null && view2.getVisibility() == 8) || ((view = feedLVideoMidAdsBtnPresenter.g) != null && view.getVisibility() == 0)) {
                        ALog.i("FeedLVideoMidAdsBtnPresenter", "enterMainContent");
                        View view3 = feedLVideoMidAdsBtnPresenter.g;
                        if (view3 != null) {
                            view3.setVisibility(8);
                        }
                        View view4 = feedLVideoMidAdsBtnPresenter.h;
                        if (view4 != null) {
                            view4.setVisibility(0);
                        }
                        FeedItemFragmentVM feedItemFragmentVM = feedLVideoMidAdsBtnPresenter.b;
                        if (feedItemFragmentVM != null && (mutableLiveData = feedItemFragmentVM.c7) != null) {
                            mutableLiveData.setValue(Boolean.TRUE);
                        }
                    }
                    feedLVideoMidAdsBtnPresenter.n = "";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                C817310Vv4 c817310Vv4 = feedLVideoMidAdsBtnPresenter.f;
                if (c817310Vv4 != null) {
                    adHintType2 = c817310Vv4.LIZ;
                } else {
                    adHintType2 = null;
                }
                AdHintType adHintType4 = AdHintType.MID_ADS_PLAYING;
                if (adHintType2 != adHintType4) {
                    ALog.i("FeedLVideoMidAdsBtnPresenter", "enterMidAd");
                }
                TextView textView4 = feedLVideoMidAdsBtnPresenter.i;
                if (textView4 != null) {
                    textView4.setText(String.valueOf(value.LIZIZ));
                }
                if (value.LJ) {
                    if (!feedLVideoMidAdsBtnPresenter.f11128m && value.LIZLLL != -1.0f) {
                        feedLVideoMidAdsBtnPresenter.f11128m = true;
                        LinearLayout linearLayout2 = feedLVideoMidAdsBtnPresenter.l;
                        if (linearLayout2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS32S0200000_19(feedLVideoMidAdsBtnPresenter, value, 33));
                        }
                    }
                    TextView textView5 = feedLVideoMidAdsBtnPresenter.k;
                    if (textView5 != null) {
                        text = textView5.getText();
                    } else {
                        text = null;
                    }
                    if (!TextUtils.equals(text, "可跳过广告") && (textView3 = feedLVideoMidAdsBtnPresenter.k) != null) {
                        textView3.setText("可跳过广告");
                    }
                    LinearLayout linearLayout3 = feedLVideoMidAdsBtnPresenter.l;
                    if (linearLayout3 == null || linearLayout3.getVisibility() != 0) {
                        LinearLayout linearLayout4 = feedLVideoMidAdsBtnPresenter.l;
                        if (linearLayout4 != null) {
                            linearLayout4.setVisibility(0);
                        }
                        LinearLayout linearLayout5 = feedLVideoMidAdsBtnPresenter.l;
                        if (linearLayout5 != null) {
                            Animator animator = feedLVideoMidAdsBtnPresenter.q;
                            if (animator != null) {
                                animator.cancel();
                            }
                            feedLVideoMidAdsBtnPresenter.q = null;
                            LinearLayout linearLayout6 = feedLVideoMidAdsBtnPresenter.l;
                            if (linearLayout6 != null) {
                                linearLayout6.setAlpha(1.0f);
                            }
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout5, "alpha", 0.0f, 1.0f);
                            objectAnimatorOfFloat.setDuration(200L);
                            objectAnimatorOfFloat.setInterpolator(new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f));
                            feedLVideoMidAdsBtnPresenter.q = objectAnimatorOfFloat;
                            objectAnimatorOfFloat.start();
                        }
                    }
                } else {
                    LinearLayout linearLayout7 = feedLVideoMidAdsBtnPresenter.l;
                    if ((linearLayout7 == null || linearLayout7.getVisibility() != 8) && (linearLayout = feedLVideoMidAdsBtnPresenter.l) != null) {
                        linearLayout.setVisibility(8);
                    }
                    TextView textView6 = feedLVideoMidAdsBtnPresenter.k;
                    if (textView6 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(value.LIZJ);
                        sb.append("s后可跳过广告");
                        textView6.setText(StringBuilderCache.release(sb));
                    }
                }
                TextView textView7 = feedLVideoMidAdsBtnPresenter.j;
                if ((textView7 == null || textView7.getVisibility() != 0) && (textView = feedLVideoMidAdsBtnPresenter.j) != null) {
                    textView.setVisibility(0);
                }
                TextView textView8 = feedLVideoMidAdsBtnPresenter.k;
                if ((textView8 == null || textView8.getVisibility() != 0) && (textView2 = feedLVideoMidAdsBtnPresenter.k) != null) {
                    textView2.setVisibility(0);
                }
                feedLVideoMidAdsBtnPresenter.U();
                C817310Vv4 c817310Vv42 = feedLVideoMidAdsBtnPresenter.f;
                if (c817310Vv42 != null) {
                    adHintType3 = c817310Vv42.LIZ;
                }
                if (adHintType3 != adHintType4) {
                    feedLVideoMidAdsBtnPresenter.T(540L, new InterpolatorC1218690hi4(0.0f, 0.4f, 0.2f, 1.0f));
                }
                if (value.LJ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(value.LIZIZ);
                    sb2.append("|可跳过广告");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(value.LIZIZ);
                    sb3.append('|');
                    sb3.append(value.LIZJ);
                    sb3.append("s后可跳过广告");
                    strRelease = StringBuilderCache.release(sb3);
                }
                feedLVideoMidAdsBtnPresenter.n = strRelease;
                feedLVideoMidAdsBtnPresenter.V();
            }
        } else {
            C817310Vv4 c817310Vv43 = feedLVideoMidAdsBtnPresenter.f;
            if (c817310Vv43 != null) {
                adHintType = c817310Vv43.LIZ;
            } else {
                adHintType = null;
            }
            AdHintType adHintType5 = AdHintType.ENTER_MID_ADS_HINT;
            if (adHintType != adHintType5) {
                ALog.i("FeedLVideoMidAdsBtnPresenter", "enterMidAdHint");
                TextView textView9 = feedLVideoMidAdsBtnPresenter.i;
                if (textView9 != null) {
                    textView9.setText(C817760Vvn.LJFF(R.string.__res_0x7f115500));
                }
                TextView textView10 = feedLVideoMidAdsBtnPresenter.j;
                if (textView10 != null) {
                    textView10.setVisibility(8);
                }
                TextView textView11 = feedLVideoMidAdsBtnPresenter.k;
                if (textView11 != null) {
                    textView11.setVisibility(8);
                }
                LinearLayout linearLayout8 = feedLVideoMidAdsBtnPresenter.l;
                if (linearLayout8 != null) {
                    linearLayout8.setVisibility(8);
                }
            }
            feedLVideoMidAdsBtnPresenter.U();
            C817310Vv4 c817310Vv44 = feedLVideoMidAdsBtnPresenter.f;
            if (c817310Vv44 != null) {
                adHintType3 = c817310Vv44.LIZ;
            }
            if (adHintType3 != adHintType5) {
                feedLVideoMidAdsBtnPresenter.T(340L, new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f));
            }
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115500);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            feedLVideoMidAdsBtnPresenter.n = strLJFF;
            feedLVideoMidAdsBtnPresenter.V();
        }
        feedLVideoMidAdsBtnPresenter.f = value;
    }
}
