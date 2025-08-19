package Y;

import X.AbstractC21647719h2;
import X.C02GB;
import X.C02Q0;
import X.C098S;
import X.C0LMC;
import X.C1074500dxV;
import X.C1229410hzM;
import X.C1328480kZ9;
import X.C1339660krB;
import X.C1341050ktQ;
import X.C1350640l8t;
import X.C1351240l9r;
import X.C1351660lAX;
import X.C1355760lH9;
import X.C146D;
import X.C1653190t0s;
import X.C1672530tW4;
import X.C1673830tYA;
import X.C1674810tZk;
import X.C1737540vCv;
import X.C1849400y7L;
import X.C1885260z3B;
import X.C196V;
import X.C19BE;
import X.C19WL;
import X.C19ZV;
import X.C1D98;
import X.C1GPY;
import X.C20612815eV;
import X.C21400218iD;
import X.C21401218iN;
import X.C21403918io;
import X.C215181192y;
import X.C21607119aU;
import X.C21611219b9;
import X.C21615919bu;
import X.C21625019dN;
import X.C21626919dg;
import X.C21630519eG;
import X.C21632919ee;
import X.C21643019gH;
import X.C554160Lhb;
import X.C779860Ubl;
import X.C788780Uq9;
import X.C840490WrM;
import X.C840820Wrt;
import X.C858760Xfj;
import X.C978530bSi;
import X.InterfaceC21510018zv;
import X.InterfaceC215275196o;
import X.InterfaceC21538819Ax;
import X.InterfaceC21562519Ka;
import X.InterfaceC21593319Vw;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.pitaya.api.mutilinstance.LiteHostSetupWatcher;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.LokiV1CardController;
import com.ss.android.ugc.aweme.commercialize.pitaya.controller.AnchorChangeModelController;
import com.ss.android.ugc.aweme.commercialize.pitaya.utils.RetryTaskWorker$attemptTask$1;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.ViewPagerFragmentComponent;
import com.ss.android.ugc.aweme.dislike.presenter.FeedDislikePresenter;
import com.ss.android.ugc.aweme.dislike.ui.DislikeLottieAnimationView;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeNativeGoldTaskManagerImpl;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.playable.InteractivePlayableVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.playable.PlayableVideoViewHolder;
import com.ss.android.ugc.aweme.feed.helper.IFTVideoInteractionObserver;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.mensa.behavior.observer.biz.TrackerDescObserver;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaAsyncPresenter;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.MusicCardFeedDiggPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FTVideoInteractionPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomPushGuidePresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenterV2;
import com.ss.android.ugc.aweme.im.incentive.IMIncentiveShareIconPresenter;
import com.ss.android.ugc.aweme.im.quickshare.FeedGuideShareBtnBizPresenter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.interaction.quick.FeedStoryDiggPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.aweme.wechattask.WeChatTaskPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.incentive_publish.take_same_music.TakeMusicPresenter;
import com.ss.android.ugc.incentive_social.socialgold.viewmodel.SocialGoldPresenter;
import com.ss.ugc.aweme.MusicCardInfo;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class AObserverS272S0100000_44 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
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
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObserverS272S0100000_44(Object obj, Observer<String> observer) {
        this.$t = observer;
        this.l0 = obj;
    }

    public static final void onChanged$11(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        ((DetailFragment) aObserverS272S0100000_44.l0).c.z4 = (InterfaceC21538819Ax) obj;
    }

    public static final void onChanged$15(AObserverS272S0100000_44 aObserverS272S0100000_44, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MensaAsyncPresenter mensaAsyncPresenter = (MensaAsyncPresenter) aObserverS272S0100000_44.l0;
        mensaAsyncPresenter.B = true;
        mensaAsyncPresenter.LJJLIIIJILLIZJL();
    }

    public static final void onChanged$16(AObserverS272S0100000_44 aObserverS272S0100000_44, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((MensaAsyncPresenter) aObserverS272S0100000_44.l0).B = false;
    }

    public static final void onChanged$7(AObserverS272S0100000_44 aObserverS272S0100000_44, Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((C21403918io) aObserverS272S0100000_44.l0).LIZJ();
    }

    public static final void onChanged$17(AObserverS272S0100000_44 aObserverS272S0100000_44, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MensaAsyncPresenter mensaAsyncPresenter = (MensaAsyncPresenter) aObserverS272S0100000_44.l0;
        if (jCurrentTimeMillis > mensaAsyncPresenter.D) {
            mensaAsyncPresenter.D = jCurrentTimeMillis + 600;
            mensaAsyncPresenter.C = true;
            mensaAsyncPresenter.LJJLIIIJILLIZJL();
        }
    }

    public static final void onChanged$22(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        C21611219b9 c21611219b9 = (C21611219b9) obj;
        ((C21607119aU) aObserverS272S0100000_44.l0).getClass();
        if (!c21611219b9.LIZ) {
            c21611219b9.LIZ = true;
        }
    }

    public static final void onChanged$3(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C978530bSi c978530bSi = C978530bSi.LIZ;
        ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44((C196V) aObserverS272S0100000_44.l0, (C196V) it, (Pair<Boolean, Boolean>) 17);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aLambdaS569S0200000_44);
    }

    public static final void onChanged$34(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        AbstractC21647719h2 abstractC21647719h2 = ((C21632919ee) aObserverS272S0100000_44.l0).g;
        if (abstractC21647719h2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            abstractC21647719h2 = null;
        }
        String pagerNameByIndex = abstractC21647719h2.getPagerNameByIndex(iIntValue);
        boolean z = C1885260z3B.LIZ;
        TextUtils.equals(pagerNameByIndex, "page_profile");
    }

    public static final void onChanged$36(AObserverS272S0100000_44 aObserverS272S0100000_44, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TakeMusicPresenter takeMusicPresenter = (TakeMusicPresenter) aObserverS272S0100000_44.l0;
        VideoItemParams videoItemParams = takeMusicPresenter.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-52735350(...)");
        takeMusicPresenter.tryShowModule(videoItemParams);
    }

    public static final void onChanged$39(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        Pair value = (Pair) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        ((Observer) aObserverS272S0100000_44.l0).onChanged(value.getFirst());
    }

    public static final void onChanged$4(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        C1673830tYA<Boolean> c1673830tYA;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        AdFeedPlayerVM adFeedPlayerVMLJ = ((C21401218iN) aObserverS272S0100000_44.l0).LJI().LJ();
        if (adFeedPlayerVMLJ != null && (c1673830tYA = adFeedPlayerVMLJ.l) != null) {
            c1673830tYA.setValue(Boolean.valueOf(zBooleanValue));
        }
    }

    public static final void onChanged$5(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        IComponentView iComponentViewLJIIJ;
        InterfaceC21510018zv interfaceC21510018zv = ((LokiV1CardController) aObserverS272S0100000_44.l0).z;
        if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
            iComponentViewLJIIJ.sendEvent("changePaidLiveStatusAndSeconds", obj);
        }
    }

    public static final void onChanged$8(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        Pair pair = (Pair) obj;
        ((DetailFragment) aObserverS272S0100000_44.l0).c.LJJJJL((String) pair.getSecond(), ((Boolean) pair.getFirst()).booleanValue());
    }

    public static final void onChanged$0(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        C19WL c19wl = (C19WL) aObserverS272S0100000_44.l0;
        if (!PlayableVideoViewHolder.LJLJL(c19wl.LJ.i) && !InteractivePlayableVideoViewHolder.LJLJJLL(c19wl.LJ.i)) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (c19wl.LIZLLL.isCurrentPager("page_feed") && bottomTabAbility != null && TextUtils.equals(bottomTabAbility.currentShowTab(), "homepage_home")) {
                c19wl.LJFF.onEnd();
            }
        }
    }

    public static final void onChanged$1(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        C19WL c19wl = (C19WL) aObserverS272S0100000_44.l0;
        Integer num = (Integer) obj;
        if (!c19wl.LJ.j) {
            String pagerNameByIndex = c19wl.LIZLLL.getPagerNameByIndex(num.intValue());
            Aweme aweme = c19wl.LJ.i;
            if (TextUtils.equals(pagerNameByIndex, "page_profile") && aweme != null) {
                c19wl.LJFF.LJIIJJI();
            } else {
                if (!TextUtils.equals(pagerNameByIndex, "page_feed") || aweme == null) {
                    return;
                }
                c19wl.LJFF.LJIILL();
            }
        }
    }

    public static final void onChanged$10(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        DetailFragment detailFragment = (DetailFragment) aObserverS272S0100000_44.l0;
        String str = (String) obj;
        if (!C02Q0.LIZ(detailFragment.g.f)) {
            detailFragment.g.LJJIJIL(str);
        } else {
            Task.call(new ACallableS27S1100000_44(detailFragment, str, 0), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static final void onChanged$12(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        FragmentManager fragmentManager;
        String showPage = (String) obj;
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        C858760Xfj c858760Xfj = ((ViewPagerFragmentComponent) aObserverS272S0100000_44.l0).e;
        if (c858760Xfj != null) {
            fragmentManager = c858760Xfj.f;
        } else {
            fragmentManager = null;
        }
        if (!C02Q0.LIZ(fragmentManager)) {
            C858760Xfj c858760Xfj2 = ((ViewPagerFragmentComponent) aObserverS272S0100000_44.l0).e;
            if (c858760Xfj2 != null) {
                c858760Xfj2.LJJIJIL(showPage);
                return;
            }
            return;
        }
        Task.call(new ACallableS27S1100000_44((ViewPagerFragmentComponent) aObserverS272S0100000_44.l0, showPage, 1), Task.UI_THREAD_EXECUTOR);
    }

    public static final void onChanged$14(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        QLiveData<Boolean> qLiveData;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MensaContext mensaContext = ((TrackerDescObserver) aObserverS272S0100000_44.l0).LIZ.get();
        if (mensaContext != null && !zBooleanValue) {
            C554160Lhb c554160LhbLIZJ = C1229410hzM.LIZJ(mensaContext.getQContext().context());
            if (c554160LhbLIZJ != null && (qLiveData = c554160LhbLIZJ.a) != null) {
                qLiveData.removeObserver(aObserverS272S0100000_44);
            }
            ((TrackerDescObserver) aObserverS272S0100000_44.l0).getClass();
            TrackerDescObserver.LJIILJJIL(mensaContext);
        }
    }

    public static final void onChanged$19(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        C1074500dxV it = (C1074500dxV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((FTVideoInteractionPresenter) aObserverS272S0100000_44.l0).W("点击点赞");
        Set<IFTVideoInteractionObserver> set = ((FTVideoInteractionPresenter) aObserverS272S0100000_44.l0).f10013m;
        Intrinsics.checkNotNullExpressionValue(set, "access$getObservers$p(...)");
        Iterator<T> it2 = set.iterator();
        while (it2.hasNext()) {
            ((IFTVideoInteractionObserver) it2.next()).LIZJ(it);
        }
    }

    public static final void onChanged$2(AObserverS272S0100000_44 aObserverS272S0100000_44, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((InterfaceC215275196o) aObserverS272S0100000_44.l0).LJIILIIL() != 4 && ((InterfaceC215275196o) aObserverS272S0100000_44.l0).LJIILIIL() != 3) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            ALambdaS875S0100000_44 aLambdaS875S0100000_44 = new ALambdaS875S0100000_44((InterfaceC215275196o) aObserverS272S0100000_44.l0, 193);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aLambdaS875S0100000_44);
        }
    }

    public static final void onChanged$20(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        Pair<? extends C1341050ktQ, Boolean> it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((FTVideoInteractionPresenter) aObserverS272S0100000_44.l0).W("点击收藏");
        Set<IFTVideoInteractionObserver> set = ((FTVideoInteractionPresenter) aObserverS272S0100000_44.l0).f10013m;
        Intrinsics.checkNotNullExpressionValue(set, "access$getObservers$p(...)");
        Iterator<T> it2 = set.iterator();
        while (it2.hasNext()) {
            ((IFTVideoInteractionObserver) it2.next()).LIZIZ(it);
        }
    }

    public static final void onChanged$23(AObserverS272S0100000_44 aObserverS272S0100000_44, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedImShareGuidePresentpersist pageSelectedLiveData ");
        sb.append(((FeedImShareGuidePresenter) aObserverS272S0100000_44.l0).mIsSelected);
        C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
        long jLIZIZ = C1653190t0s.LIZIZ.LIZIZ();
        if (jLIZIZ > 0) {
            Task.delay(jLIZIZ).continueWith(new AContinuationS688S0100000_44((FeedImShareGuidePresenter) aObserverS272S0100000_44.l0, 5), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static final void onChanged$24(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedImShareGuidePresentpersist pageSelectedLiveData ");
        sb.append(zBooleanValue);
        C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
        ((FeedImShareGuidePresenter) aObserverS272S0100000_44.l0).mIsSelected = zBooleanValue;
    }

    public static final void onChanged$25(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedImShareGuidePresentpersist feedViewPagerPageSelected ");
        sb.append(zBooleanValue);
        C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
        ((FeedImShareGuidePresenter) aObserverS272S0100000_44.l0).mIsSelected = zBooleanValue;
    }

    public static final void onChanged$26(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedImShareGuidePresentpersist onRefresh ");
        sb.append(zBooleanValue);
        C21643019gH.LIZ(iMLog, StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ((FeedImShareGuidePresenter) aObserverS272S0100000_44.l0).mIsSelected = true;
        }
    }

    public static final void onChanged$27(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        String aid;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid2 = it.getAid();
        Aweme aweme = ((FeedImShareGuidePresenter) aObserverS272S0100000_44.l0).videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid)) {
            IMLog.LIZIZ("FeedImShareGuidePresent", "longPressOccurEvent");
            ((FeedImShareGuidePresenter) aObserverS272S0100000_44.l0).hideWithAnimation(true);
            ((FeedImShareGuidePresenter) aObserverS272S0100000_44.l0).setSharePanelShowed(true);
        }
    }

    public static final void onChanged$28(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        String aid;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid2 = it.getAid();
        Aweme aweme = ((FeedImShareGuidePresenter) aObserverS272S0100000_44.l0).videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid)) {
            IMLog.LIZIZ("FeedImShareGuidePresent", "shareBtnLongClickIMEvent happen");
            ((FeedImShareGuidePresenter) aObserverS272S0100000_44.l0).hideWithAnimation(true);
        }
    }

    public static final void onChanged$30(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        String aid;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid2 = it.getAid();
        Aweme aweme = ((FeedGuideShareBtnBizPresenter) aObserverS272S0100000_44.l0).videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid) && ((FeedGuideShareBtnBizPresenter) aObserverS272S0100000_44.l0).a.isShowing()) {
            IMLog.LIZIZ("FeedImShareGuidePresent", "longPressOccurEvent");
            ((FeedGuideShareBtnBizPresenter) aObserverS272S0100000_44.l0).hide();
        }
    }

    public static final void onChanged$31(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        String aid;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid2 = it.getAid();
        Aweme aweme = ((FeedGuideShareBtnBizPresenter) aObserverS272S0100000_44.l0).videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid) && ((FeedGuideShareBtnBizPresenter) aObserverS272S0100000_44.l0).a.isShowing()) {
            IMLog.LIZIZ("FeedImShareGuidePresent", "shareBtnLongClickIMEvent happen");
            ((FeedGuideShareBtnBizPresenter) aObserverS272S0100000_44.l0).hide();
        }
    }

    public static final void onChanged$32(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        String aid;
        C1074500dxV event = (C1074500dxV) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        Aweme aweme = ((FeedStoryDiggPresenter) aObserverS272S0100000_44.l0).videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            FeedStoryDiggPresenter feedStoryDiggPresenter = (FeedStoryDiggPresenter) aObserverS272S0100000_44.l0;
            MapModeKtxKt.runOnUiThread(feedStoryDiggPresenter, 0L, new ALambdaS569S0200000_44(feedStoryDiggPresenter, event, 52));
        }
    }

    public static final void onChanged$33(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (((Boolean) obj).booleanValue() && (linearLayout = ((FeedStoryDiggPresenter) aObserverS272S0100000_44.l0).b) != null && linearLayout.getChildCount() > 0 && (linearLayout2 = ((FeedStoryDiggPresenter) aObserverS272S0100000_44.l0).b) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, 0)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0) {
            ((FeedStoryDiggPresenter) aObserverS272S0100000_44.l0).T();
        }
    }

    public static final void onChanged$38(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        String aid;
        C1674810tZk it = (C1674810tZk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((C215181192y) aObserverS272S0100000_44.l0).LJ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, it.LIZ)) {
            C21400218iD.LJIIIZ().LIZ(it.LIZJ, ((C215181192y) aObserverS272S0100000_44.l0).LJ);
        }
    }

    public static final void onChanged$21(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        String aid;
        C1672530tW4 it = (C1672530tW4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid2 = it.LIZIZ.getAid();
        Aweme awemeLJJIJLIJ = ((FeedBottomPushGuidePresenter) aObserverS272S0100000_44.l0).LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid)) {
            InterfaceC21593319Vw interfaceC21593319VwLJJJJLI = ((FeedBottomPushGuidePresenter) aObserverS272S0100000_44.l0).LJJJJLI();
            Aweme aweme = it.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(aweme, "getmAweme(...)");
            if (interfaceC21593319VwLJJJJLI.LIZ(aweme)) {
                ((FeedBottomPushGuidePresenter) aObserverS272S0100000_44.l0).LJJJJLI().LJIIJ();
                FeedBottomPushGuidePresenter feedBottomPushGuidePresenter = (FeedBottomPushGuidePresenter) aObserverS272S0100000_44.l0;
                feedBottomPushGuidePresenter.LJJJJZ(feedBottomPushGuidePresenter.LJJJJLI().LIZJ());
            } else {
                if (!PrivacyPermissionService.LIZIZ.LIZ(it.LIZIZ)) {
                    return;
                }
                ((FeedBottomPushGuidePresenter) aObserverS272S0100000_44.l0).LJJJJLL();
            }
        }
    }

    public static final void onChanged$35(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        boolean z;
        Integer numValueOf;
        C21630519eG data = (C21630519eG) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        WeChatTaskPresenter weChatTaskPresenter = (WeChatTaskPresenter) aObserverS272S0100000_44.l0;
        weChatTaskPresenter.getClass();
        if (data.LIZJ == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            weChatTaskPresenter.U(8);
            return;
        }
        if (data.LIZJ == 2) {
            if (!Intrinsics.areEqual(weChatTaskPresenter.c, data.LIZ)) {
                return;
            }
            weChatTaskPresenter.U(8);
        } else {
            if (TextUtils.isEmpty(weChatTaskPresenter.c) || !Intrinsics.areEqual(weChatTaskPresenter.c, data.LIZ) || data.LIZJ == 1 || (numValueOf = Integer.valueOf(data.LIZIZ)) == null || numValueOf.intValue() != 2) {
                return;
            }
            weChatTaskPresenter.U(0);
        }
    }

    public static final void onChanged$13(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        Aweme awemeLJJIJLIJ;
        String nickname;
        String aid;
        int iHashCode;
        String aid2;
        QLiveData<Boolean> qLiveData;
        User author;
        C788780Uq9 it = (C788780Uq9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ && (awemeLJJIJLIJ = ((FeedDislikePresenter) aObserverS272S0100000_44.l0).LJJIJLIJ()) != null && awemeLJJIJLIJ.getHasDislike()) {
            FeedDislikePresenter feedDislikePresenter = (FeedDislikePresenter) aObserverS272S0100000_44.l0;
            Aweme awemeLJJIJLIJ2 = feedDislikePresenter.LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                awemeLJJIJLIJ2.setHasDislike(false);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check state, aweme ");
            Aweme awemeLJJIJLIJ3 = feedDislikePresenter.LJJIJLIJ();
            String aid3 = null;
            if (awemeLJJIJLIJ3 != null && (author = awemeLJJIJLIJ3.getAuthor()) != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(" changeDislikeStatus");
            Logger.d("DislikeLottieAnimationView", StringBuilderCache.release(sb));
            DislikeLottieAnimationView dislikeLottieAnimationViewLJJL = feedDislikePresenter.LJJL();
            if (dislikeLottieAnimationViewLJJL != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DislikeLottie(");
                sb2.append(dislikeLottieAnimationViewLJJL.hashCode());
                sb2.append(")|cancelAnim");
                CrashlyticsWrapper.log(4, "DislikeLottieAnimationView", StringBuilderCache.release(sb2));
                dislikeLottieAnimationViewLJJL.cancelAnimation();
            }
            DislikeLottieAnimationView dislikeLottieAnimationViewLJJL2 = feedDislikePresenter.LJJL();
            if (dislikeLottieAnimationViewLJJL2 != null) {
                dislikeLottieAnimationViewLJJL2.LIZJ(Boolean.FALSE, "like");
            }
            Aweme awemeLJJIJLIJ4 = feedDislikePresenter.LJJIJLIJ();
            if (awemeLJJIJLIJ4 != null) {
                awemeLJJIJLIJ4.update(feedDislikePresenter.LJJIJLIJ());
            }
            FeedItemFragmentVM feedItemFragmentVM = feedDislikePresenter.w;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.B4) != null) {
                qLiveData.postValue(Boolean.FALSE);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("交互区like点击撤销dislike, aweme ");
            Aweme awemeLJJIJLIJ5 = feedDislikePresenter.LJJIJLIJ();
            if (awemeLJJIJLIJ5 != null) {
                aid = awemeLJJIJLIJ5.getAid();
            } else {
                aid = null;
            }
            sb3.append(aid);
            sb3.append(", VM ");
            FeedItemFragmentVM feedItemFragmentVM2 = feedDislikePresenter.w;
            if (feedItemFragmentVM2 != null) {
                iHashCode = feedItemFragmentVM2.hashCode();
            } else {
                iHashCode = 0;
            }
            sb3.append(iHashCode);
            StringBuilderCache.release(sb3);
            Aweme awemeLJJIJLIJ6 = feedDislikePresenter.LJJIJLIJ();
            if (awemeLJJIJLIJ6 == null || (aid2 = awemeLJJIJLIJ6.getAid()) == null) {
                aid2 = "";
            }
            EventBusWrapper.post(new C21625019dN(aid2, false));
            feedDislikePresenter.LJJLI("dislike_cancel_click", "like");
            Aweme awemeLJJJJI = feedDislikePresenter.LJJIZ().LJJJJI();
            if (awemeLJJJJI != null) {
                aid3 = awemeLJJJJI.getAid();
            }
            C840490WrM.LIZLLL(aid3);
        }
    }

    public static final void onChanged$18(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        Aweme aweme;
        MusicCardInfo musicCardInfo;
        String str;
        if (!((Boolean) obj).booleanValue()) {
            Aweme aweme2 = ((MusicCardFeedDiggPresenter) aObserverS272S0100000_44.l0).h;
            Intrinsics.checkNotNullExpressionValue(aweme2, "access$getMAweme$p$s-1068103472(...)");
            if (MusicCardExtKt.LIZIZ(aweme2) && (aweme = ((MusicCardFeedDiggPresenter) aObserverS272S0100000_44.l0).h) != null && (musicCardInfo = aweme.musicCardInfo) != null && musicCardInfo.tiggerDigg == 1 && aweme.isLike()) {
                MusicCardFeedDiggPresenter musicCardFeedDiggPresenter = (MusicCardFeedDiggPresenter) aObserverS272S0100000_44.l0;
                Aweme aweme3 = musicCardFeedDiggPresenter.h;
                MusicCardInfo musicCardInfo2 = aweme3.musicCardInfo;
                if (musicCardInfo2 != null) {
                    musicCardInfo2.tiggerDigg = 0;
                }
                String aid = aweme3.getAid();
                String str2 = "";
                if (aid == null) {
                    aid = "";
                }
                musicCardFeedDiggPresenter.LJJLIL(aid, ((MusicCardFeedDiggPresenter) aObserverS272S0100000_44.l0).h, 1);
                C02GB c02gb = C02GB.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("aweme_id", ((MusicCardFeedDiggPresenter) aObserverS272S0100000_44.l0).h.getGroupIdForMob());
                MusicCardInfo musicCardInfo3 = ((MusicCardFeedDiggPresenter) aObserverS272S0100000_44.l0).h.musicCardInfo;
                if (musicCardInfo3 != null && (str = musicCardInfo3.songId) != null) {
                    str2 = str;
                }
                eventMapBuilderNewBuilder.appendParam("track_id", str2);
                c02gb.onEvent("digg_by_server_auto_tigger", eventMapBuilderNewBuilder.builder());
            }
        }
    }

    public static final void onChanged$37(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        ViewGroup viewGroup;
        boolean z;
        final C1355760lH9 data = (C1355760lH9) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        final SocialGoldPresenter socialGoldPresenter = (SocialGoldPresenter) aObserverS272S0100000_44.l0;
        socialGoldPresenter.getClass();
        if (data.LIZJ != 2 && data.LIZJ != 3) {
            if (!TextUtils.isEmpty(socialGoldPresenter.c) && Intrinsics.areEqual(socialGoldPresenter.c, data.LIZ) && data.LIZJ != 1 && (viewGroup = socialGoldPresenter.a) != null) {
                if (viewGroup.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4cr_res_0x7f0ac518);
                if (textView != null) {
                    textView.setText(String.valueOf(C1GPY.LIZIZ.getAnchorAwardCount()));
                }
                Integer numValueOf = Integer.valueOf(data.LIZIZ);
                String str = "";
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 1) {
                        if (!SocialGoldPresenter.U(socialGoldPresenter.c)) {
                            socialGoldPresenter.d = true;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("social bindingAid:");
                            sb.append(socialGoldPresenter.c);
                            sb.append(" setModuleVisibility ");
                            sb.append(socialGoldPresenter);
                            C779860Ubl.LIZJ("SocialGoldPresenter", StringBuilderCache.release(sb));
                            socialGoldPresenter.V(0);
                            INativeGoldTaskManager iNativeGoldTaskManagerLIZ = DowngradeNativeGoldTaskManagerImpl.LIZ();
                            if (iNativeGoldTaskManagerLIZ != null) {
                                String str2 = socialGoldPresenter.c;
                                if (str2 != null) {
                                    str = str2;
                                }
                                iNativeGoldTaskManagerLIZ.setTaskDoing(str, C1GPY.LIZIZ.getTaskKey());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (numValueOf.intValue() != 3 || SocialGoldPresenter.U(socialGoldPresenter.c)) {
                        return;
                    }
                    if (!z) {
                        socialGoldPresenter.d = true;
                        TimonTransmit.android_view_View_postDelayed(socialGoldPresenter.getView(), new Runnable() { // from class: X.19eC
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SocialGoldPresenter socialGoldPresenter2 = socialGoldPresenter;
                                if (socialGoldPresenter2.d) {
                                    socialGoldPresenter2.d = false;
                                    socialGoldPresenter2.V(8);
                                    C1GPY.LIZIZ.taskLiveDate().postValue(new C1355760lH9(data.LIZ, 4, 0));
                                }
                            }
                        }, 500L);
                    }
                    socialGoldPresenter.V(0);
                    INativeGoldTaskManager iNativeGoldTaskManagerLIZ2 = DowngradeNativeGoldTaskManagerImpl.LIZ();
                    if (iNativeGoldTaskManagerLIZ2 == null) {
                        return;
                    }
                    String str3 = socialGoldPresenter.c;
                    if (str3 != null) {
                        str = str3;
                    }
                    iNativeGoldTaskManagerLIZ2.setTaskDoing(str, C1GPY.LIZIZ.getTaskKey());
                    return;
                }
                return;
            }
            return;
        }
        socialGoldPresenter.V(8);
    }

    public static final void onChanged$6(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        Fragment fragment;
        InterfaceC21562519Ka interfaceC21562519Ka;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (((AnchorChangeModelController) aObserverS272S0100000_44.l0).LIZIZ) {
            if (zBooleanValue) {
                C146D c146d = ((AnchorChangeModelController) aObserverS272S0100000_44.l0).LJIIIZ;
                if (c146d != null && (fragment = c146d.getFragment()) != null) {
                    AnchorChangeModelController anchorChangeModelController = (AnchorChangeModelController) aObserverS272S0100000_44.l0;
                    if (anchorChangeModelController.LIZIZ && (interfaceC21562519Ka = (InterfaceC21562519Ka) C1328480kZ9.LIZ(fragment).getAbility(InterfaceC21562519Ka.class)) != null) {
                        interfaceC21562519Ka.k(anchorChangeModelController.LIZLLL);
                    }
                    if (anchorChangeModelController.LIZJ) {
                        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS875S0100000_44(anchorChangeModelController, 264));
                        anchorChangeModelController.LIZJ = false;
                    } else {
                        C19BE c19be = anchorChangeModelController.LJIIIIZZ;
                        if (c19be != null) {
                            ALambdaS928S0100000_44 aLambdaS928S0100000_44 = new ALambdaS928S0100000_44(anchorChangeModelController, 70);
                            if (c19be.LIZ > 0 && c19be.LIZIZ > 0) {
                                if (!ThreadMethodProxy.isAlive(c19be.LIZLLL)) {
                                    AdALogHelper.LIZJ("RetryTaskWorker", "start: failed handler thread is not alive");
                                    aLambdaS928S0100000_44.invoke(Boolean.FALSE);
                                } else {
                                    c19be.LJFF = 1;
                                    c19be.LJ.postDelayed(new RetryTaskWorker$attemptTask$1(c19be, aLambdaS928S0100000_44), c19be.LIZIZ);
                                }
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("start: failed maxAttempts = ");
                                sb.append(c19be.LIZ);
                                sb.append(", retryIntervalMs = ");
                                sb.append(c19be.LIZIZ);
                                AdALogHelper.LIZJ("RetryTaskWorker", StringBuilderCache.release(sb));
                                aLambdaS928S0100000_44.invoke(Boolean.FALSE);
                            }
                        }
                    }
                }
                ((AnchorChangeModelController) aObserverS272S0100000_44.l0).LJIIJJI = System.currentTimeMillis();
                return;
            }
            AnchorChangeModelController anchorChangeModelController2 = (AnchorChangeModelController) aObserverS272S0100000_44.l0;
            C19BE c19be2 = anchorChangeModelController2.LJIIIIZZ;
            if (c19be2 != null) {
                QmiHandler.removeCallbacksAndMessages2(c19be2.LJ, null);
                c19be2.LIZLLL.quitSafely();
            }
            anchorChangeModelController2.LJIIIIZZ = null;
        }
    }

    public static final void onChanged$9(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) {
        C0LMC c0lmc;
        IFeedViewHolder curFeedViewHolder;
        String aid;
        DetailFragment detailFragment = (DetailFragment) aObserverS272S0100000_44.l0;
        Integer num = (Integer) obj;
        String pagerNameByIndex = detailFragment.e.getPagerNameByIndex(num.intValue());
        if ("page_profile".equals(pagerNameByIndex)) {
            C21626919dg c21626919dg = detailFragment.f;
            String str = c21626919dg.d;
            Aweme aweme = c21626919dg.e;
            String str2 = "";
            if (aweme == null) {
                aid = "";
            } else {
                aid = aweme.getAid();
            }
            C1351660lAX.LIZIZ = str;
            if (aid != null) {
                str2 = aid;
            }
            C1351660lAX.LIZJ = str2;
            C1351660lAX.LIZ = SystemClock.uptimeMillis();
        }
        String pagerNameByIndex2 = detailFragment.e.getPagerNameByIndex(num.intValue());
        if ("page_feed".equals(pagerNameByIndex2) || "page_profile".equals(pagerNameByIndex2)) {
            if (num.intValue() == 0) {
                EventBusWrapper.post(new C21615919bu());
                if (detailFragment.q != null && detailFragment.AV()) {
                    detailFragment.q.onResume();
                }
            } else if (num.intValue() == 1) {
                if (detailFragment.q != null && detailFragment.AV()) {
                    detailFragment.q.onPause();
                }
                C1339660krB.LIZIZ = String.valueOf(num);
                C1351240l9r c1351240l9rCV = detailFragment.CV();
                if (c1351240l9rCV != null && (c0lmc = c1351240l9rCV.u) != null && (curFeedViewHolder = c0lmc.getCurFeedViewHolder()) != null) {
                    curFeedViewHolder.onHolderPause(6);
                }
            }
        }
        if (!detailFragment.f.j && detailFragment.c != null && TextUtils.equals(pagerNameByIndex, "page_profile") && detailFragment.n != null) {
            detailFragment.k.LJIIJJI();
        }
    }

    public static final void onChanged$29(AObserverS272S0100000_44 aObserverS272S0100000_44, Object obj) throws JSONException {
        View viewShareIncentiveView;
        C1350640l8t c1350640l8tLLJI;
        String aid;
        String eventType;
        Aweme aweme;
        PTYTaskData pTYTaskData;
        Double dValueOf;
        String aid2;
        Aweme aweme2;
        Aweme aweme3;
        if (((Boolean) obj).booleanValue()) {
            final IMIncentiveShareIconPresenter iMIncentiveShareIconPresenter = (IMIncentiveShareIconPresenter) aObserverS272S0100000_44.l0;
            RemoteImageView remoteImageViewLJJJJI = iMIncentiveShareIconPresenter.LJJJJI();
            if (remoteImageViewLJJJJI != null) {
                remoteImageViewLJJJJI.setVisibility(8);
            }
            VideoItemParams videoItemParams = iMIncentiveShareIconPresenter.g;
            if (videoItemParams != null && (aweme3 = videoItemParams.getAweme()) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            VideoItemParams videoItemParams2 = iMIncentiveShareIconPresenter.g;
            String str = "";
            if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
                eventType = "";
            }
            if (iMIncentiveShareIconPresenter.LJIL(aid, eventType)) {
                C1737540vCv.LIZ();
                if (C098S.LIZIZ(null)) {
                    VideoItemParams videoItemParams3 = iMIncentiveShareIconPresenter.g;
                    if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    iMIncentiveShareIconPresenter.w = aid2;
                } else {
                    VideoItemParams videoItemParams4 = iMIncentiveShareIconPresenter.g;
                    if (videoItemParams4 != null) {
                        aweme = videoItemParams4.getAweme();
                    } else {
                        aweme = null;
                    }
                    IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(C840820Wrt.LIZIZ()));
                    if (LiteHostSetupWatcher.INSTANCE.isLiteHostSetup() || HostSetupWatcher.INSTANCE.isHostSetup()) {
                        Aweme aweme4 = iMIncentiveShareIconPresenter.g.getAweme();
                        if (aweme4 != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                String eventType2 = iMIncentiveShareIconPresenter.g.getEventType();
                                if (eventType2 != null) {
                                    str = eventType2;
                                }
                                jSONObject.put("feed_scene", str);
                                Aweme aweme5 = iMIncentiveShareIconPresenter.g.getAweme();
                                if (aweme5 != null && aweme5.lowActiveRecommendShareScoreRate >= 1.0E-8d) {
                                    Aweme aweme6 = iMIncentiveShareIconPresenter.g.getAweme();
                                    if (aweme6 != null) {
                                        dValueOf = Double.valueOf(aweme6.lowActiveRecommendShareScoreRate);
                                    } else {
                                        dValueOf = null;
                                    }
                                    jSONObject.put("share_rate", dValueOf);
                                }
                                jSONObject.put("freq_hours", C1D98.LJFF);
                                jSONObject.put("show_count", C1D98.LJI);
                                jSONObject.put("guide_btn_type", aweme4.getGuideBtnType());
                                C1849400y7L c1849400y7L = FeedImShareGuidePresenterV2.Companion;
                                VideoItemParams videoItemParams5 = iMIncentiveShareIconPresenter.g;
                                Intrinsics.checkNotNullExpressionValue(videoItemParams5, "videoItemParams");
                                c1849400y7L.getClass();
                                jSONObject.put("share_btn_recall_type", C1849400y7L.LIZ(videoItemParams5));
                                jSONObject.put("share_rec_extra", aweme4.shareRecExtra);
                                pTYTaskData = new PTYTaskData(jSONObject);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.inc4.IMIncentiveShareIconPresenter", "gptytad", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            IPitayaCore.DefaultImpls.runTask$default(core, "incentive_share_task", pTYTaskData, null, new IMIncentiveShareIconPresenter.PitayaCallback(aweme, iMIncentiveShareIconPresenter), 4, null);
                        } else {
                            pTYTaskData = null;
                            IPitayaCore.DefaultImpls.runTask$default(core, "incentive_share_task", pTYTaskData, null, new IMIncentiveShareIconPresenter.PitayaCallback(aweme, iMIncentiveShareIconPresenter), 4, null);
                        }
                    }
                }
            }
            C1737540vCv.LIZ();
            if (C098S.LIZIZ(null)) {
                FamiliarFeedCommonExtensionsKt.LIZJ(new Runnable() { // from class: X.0Uq8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        iMIncentiveShareIconPresenter.LJJJJL();
                    }
                }, 1000L);
                return;
            }
            return;
        }
        IMIncentiveShareIconPresenter iMIncentiveShareIconPresenter2 = (IMIncentiveShareIconPresenter) aObserverS272S0100000_44.l0;
        C19ZV c19zvLJJJJ = iMIncentiveShareIconPresenter2.LJJJJ(iMIncentiveShareIconPresenter2.g);
        if (c19zvLJJJJ != null && (c1350640l8tLLJI = c19zvLJJJJ.LLJI()) != null) {
            viewShareIncentiveView = c1350640l8tLLJI.shareIncentiveView();
        } else {
            viewShareIncentiveView = null;
        }
        if (!(viewShareIncentiveView instanceof ViewStub)) {
            if (viewShareIncentiveView != null) {
                viewShareIncentiveView.setVisibility(8);
            }
            iMIncentiveShareIconPresenter2.u = false;
        }
        C20612815eV c20612815eV = iMIncentiveShareIconPresenter2.v;
        if (c20612815eV != null) {
            c20612815eV.LIZ();
        }
        iMIncentiveShareIconPresenter2.v = null;
    }
}
