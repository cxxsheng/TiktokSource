package Y;

import X.AbstractC1074670dxm;
import X.C03VX;
import X.C1014403r9;
import X.C1014603rB;
import X.C1014803rD;
import X.C1020003s3;
import X.C1072310dty;
import X.C1092630eQk;
import X.C1115700f1x;
import X.C112J;
import X.C1316710kGA;
import X.C1316730kGC;
import X.C1318010kIG;
import X.C1318450kIy;
import X.C146D;
import X.C1554520qRj;
import X.C1655360t4N;
import X.C1655460t4X;
import X.C1655700t4v;
import X.C1657280t7T;
import X.C1659900tBh;
import X.C1661240tDr;
import X.C1661680tEZ;
import X.C1661790tEk;
import X.C1664210tIe;
import X.C1670960tTX;
import X.C1670970tTY;
import X.C1671000tTb;
import X.C1672940tWj;
import X.C1672950tWk;
import X.C1673020tWr;
import X.C1673100tWz;
import X.C1673230tXC;
import X.C1673410tXU;
import X.C1675200taN;
import X.C1676120tbr;
import X.C1676130tbs;
import X.C1676140tbt;
import X.C1676200tbz;
import X.C1676240tc3;
import X.C1676250tc4;
import X.C1676310tcA;
import X.C1676390tcI;
import X.C1679440thD;
import X.C1697090u9g;
import X.C191Z;
import X.C19434410tv;
import X.C1BRK;
import X.C21400218iD;
import X.C21629519e6;
import X.C549160LYx;
import X.C554370Lhw;
import X.C856600XcF;
import X.C921860ZzJ;
import X.C921870ZzK;
import X.C921910ZzO;
import X.C921940ZzR;
import X.C960190az8;
import X.C961880b1r;
import X.InterfaceC1655340t4L;
import X.InterfaceC1655640t4p;
import X.InterfaceC1659530tB6;
import X.InterfaceC1673490tXc;
import X.RunnableC8382039d;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.MusicPlayPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchFixedPresenter;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.feed.gesture.AdFeedGestureComponent;
import com.ss.android.ugc.aweme.aggregation.ui.FeedAggregatedPlayerView;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedPhotoSubLokiController;
import com.ss.android.ugc.aweme.commercialize.feed.photo.AdPhotoCommonControlComponent;
import com.ss.android.ugc.aweme.commercialize.feed.photo.slide.horizon.HorizonAdPhotoDetailPresenter;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.SlidesVideoPlayerPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.SlidesDetailPhotoItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.SlidesDetailVideoItemViewHolder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType;
import com.ss.android.ugc.aweme.feed.component.FollowUpRevisitComponent;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceSwitchExperiment;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.AntiAddictionMask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import com.ss.android.ugc.aweme.feed.multi_device_resume.MultiDeviceResumeComponent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.component.AntiAddictionComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.vm.RevisitAutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedInnerLandscapeAnimEvent;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletVideoAutoPlayComponent;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.pocket.lynx.AnnieXSeriesPocketDialog;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.util.UnPeekLiveData;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class AObjectS87S0200000_33 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onChanged$5(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        if (!((Fragment) aObjectS87S0200000_33.l0).isDetached() && ((Fragment) aObjectS87S0200000_33.l0).getActivity() != null) {
            FeedAggregatedPlayerView feedAggregatedPlayerView = (FeedAggregatedPlayerView) aObjectS87S0200000_33.l1;
            feedAggregatedPlayerView.LLILZIL(feedAggregatedPlayerView.LJIIJ, false);
        }
    }

    public static final void onChanged$0(AObjectS87S0200000_33 aObjectS87S0200000_33, Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            ((AbstractC1074670dxm) aObjectS87S0200000_33.l0).removeObserver(aObjectS87S0200000_33);
            MusicPlayPresenter musicPlayPresenter = (MusicPlayPresenter) aObjectS87S0200000_33.l1;
            musicPlayPresenter.onPausePlay(musicPlayPresenter.p);
            ((MusicPlayPresenter) aObjectS87S0200000_33.l1).LJJL();
        }
    }

    public static final void onChanged$13(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        int iIntValue;
        AdPhotoCommonControlComponent adPhotoCommonControlComponent = (AdPhotoCommonControlComponent) aObjectS87S0200000_33.l0;
        if (adPhotoCommonControlComponent.E) {
            Integer num = (Integer) ((LinkedHashMap) adPhotoCommonControlComponent.G).get(obj);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            FeedRawAdLogServiceImpl.LJLLI().LJJIII(((C146D) aObjectS87S0200000_33.l1).getContext(), ((C146D) aObjectS87S0200000_33.l1).getAweme(), C1672940tWj.LIZ(), iIntValue);
        }
    }

    public static final void onChanged$17(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        int iHashCode;
        FragmentActivity activity;
        Pair pair = (Pair) obj;
        if (((Number) pair.getFirst()).intValue() != 0) {
            int iIntValue = ((Number) pair.getFirst()).intValue();
            Fragment fragment = ((C1661240tDr) aObjectS87S0200000_33.l0).LIZIZ;
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                iHashCode = activity.hashCode();
            } else {
                iHashCode = 0;
            }
            if (iIntValue != iHashCode) {
                return;
            }
        }
        ((SlidesDetailPhotoItemViewHolder) aObjectS87S0200000_33.l1).LJIIIZ();
    }

    public static final void onChanged$28(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        if (((C554370Lhw) obj) != null && (!((ArrayList) r6.LIZIZ).isEmpty())) {
            AnnieXSeriesPocketDialog annieXSeriesPocketDialog = (AnnieXSeriesPocketDialog) aObjectS87S0200000_33.l0;
            annieXSeriesPocketDialog.dialogRegister.LJIIIZ(annieXSeriesPocketDialog.currentAweme, annieXSeriesPocketDialog.getPocketActivity(), ((AnnieXSeriesPocketDialog) aObjectS87S0200000_33.l0).isShareViewModel(), true);
            ((SeriesViewModel) aObjectS87S0200000_33.l1).ol1().removeObserver(aObjectS87S0200000_33);
        }
    }

    public static final void onChanged$32(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        QLiveData<Boolean> qLiveData;
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            ((C856600XcF) aObjectS87S0200000_33.l0).LIZIZ();
            C1670970tTY c1670970tTY = C1670960tTX.b;
            FragmentActivity fragmentActivityLIZJ = ((C112J) aObjectS87S0200000_33.l1).LIZJ();
            c1670970tTY.getClass();
            C1670960tTX c1670960tTXLIZ = C1670970tTY.LIZ(fragmentActivityLIZJ);
            if (c1670960tTXLIZ != null && (qLiveData = c1670960tTXLIZ.a) != null) {
                qLiveData.removeObserver(aObjectS87S0200000_33);
            }
        }
    }

    public static final void onChanged$10(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        ILokiBus iLokiBusLIZ;
        C1673100tWz c1673100tWz = (C1673100tWz) obj;
        AsyncFeedPhotoSubLokiController asyncFeedPhotoSubLokiController = (AsyncFeedPhotoSubLokiController) aObjectS87S0200000_33.l1;
        try {
            for (Map.Entry<Runnable, C961880b1r> entry : asyncFeedPhotoSubLokiController.e.entrySet()) {
                if (!entry.getValue().LIZIZ && c1673100tWz.LIZIZ >= entry.getValue().LIZ) {
                    asyncFeedPhotoSubLokiController.d.postDelayed(entry.getKey(), 1000L);
                    entry.getValue().LIZIZ = true;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.con2.asy.AsyncFeedPhotoSubLokiController$onPageChangeEvent$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C191Z c191zLIZIZ = ((InterfaceC1673490tXc) aObjectS87S0200000_33.l0).LIZIZ();
        if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
            iLokiBusLIZ.LJ("onPageChangeEvent", c1673100tWz.LIZIZ());
        }
    }

    public static final void onChanged$11(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        ILokiBus iLokiBusLIZ;
        C1673100tWz c1673100tWz = (C1673100tWz) obj;
        C1673410tXU c1673410tXU = (C1673410tXU) aObjectS87S0200000_33.l1;
        try {
            for (Map.Entry<Runnable, C960190az8> entry : c1673410tXU.A.entrySet()) {
                if (!entry.getValue().LIZIZ && c1673100tWz.LIZIZ >= entry.getValue().LIZ) {
                    c1673410tXU.z.postDelayed(entry.getKey(), 1000L);
                    entry.getValue().LIZIZ = true;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.con2.FeedPhotoSubLokiController$onPageChangeEvent$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C191Z c191zLIZIZ = ((InterfaceC1673490tXc) aObjectS87S0200000_33.l0).LIZIZ();
        if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
            iLokiBusLIZ.LJ("onPageChangeEvent", c1673100tWz.LIZIZ());
        }
    }

    public static final void onChanged$12(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        Integer num = (Integer) obj;
        Intrinsics.checkNotNull(num);
        C1672940tWj.LIZ = num.intValue();
        AdPhotoCommonControlComponent adPhotoCommonControlComponent = (AdPhotoCommonControlComponent) aObjectS87S0200000_33.l0;
        if (!adPhotoCommonControlComponent.F && adPhotoCommonControlComponent.E && !adPhotoCommonControlComponent.D) {
            if (num.intValue() == 0) {
                C1672940tWj.LIZJ++;
                FeedRawAdLogServiceImpl.LJLLI().LJJIIJ(((C146D) aObjectS87S0200000_33.l1).getContext(), ((C146D) aObjectS87S0200000_33.l1).getAweme(), C1672940tWj.LIZJ);
            }
            if (num.intValue() == ((AdPhotoCommonControlComponent) aObjectS87S0200000_33.l0).A - 1) {
                FeedRawAdLogServiceImpl.LJLLI().LJJIII(((C146D) aObjectS87S0200000_33.l1).getContext(), ((C146D) aObjectS87S0200000_33.l1).getAweme(), C1672940tWj.LIZ(), C1672940tWj.LIZJ);
            }
        }
    }

    public static final void onChanged$14(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        int iIntValue;
        AdPhotoCommonControlComponent adPhotoCommonControlComponent = (AdPhotoCommonControlComponent) aObjectS87S0200000_33.l0;
        if (adPhotoCommonControlComponent.E) {
            Integer num = (Integer) ((LinkedHashMap) adPhotoCommonControlComponent.G).get(obj);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int i = iIntValue + 1;
            ((AdPhotoCommonControlComponent) aObjectS87S0200000_33.l0).G.put(obj, Integer.valueOf(i));
            FeedRawAdLogServiceImpl.LJLLI().LJJIIJ(((C146D) aObjectS87S0200000_33.l1).getContext(), ((C146D) aObjectS87S0200000_33.l1).getAweme(), i);
        }
    }

    public static final void onChanged$16(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        String aid;
        MediaError mediaError = (MediaError) obj;
        SlidesVideoPlayerPresenter slidesVideoPlayerPresenter = (SlidesVideoPlayerPresenter) aObjectS87S0200000_33.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mPlayErrorObserver ");
        sb.append(mediaError);
        sb.append(' ');
        slidesVideoPlayerPresenter.LJI(StringBuilderCache.release(sb));
        C1661680tEZ c1661680tEZLJFF = ((SlidesVideoPlayerPresenter) aObjectS87S0200000_33.l0).LJFF();
        if (c1661680tEZLJFF != null && c1661680tEZLJFF.LIZIZ(((SlidesVideoPlayerPresenter) aObjectS87S0200000_33.l0).n) && ((SlidesVideoPlayerPresenter) aObjectS87S0200000_33.l0).l) {
            C1661790tEk c1661790tEk = new C1661790tEk();
            Aweme aweme = ((C1661240tDr) aObjectS87S0200000_33.l1).LIZLLL;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1661790tEk.LIZ = aid;
            c1661790tEk.LIZJ = ((C1661240tDr) aObjectS87S0200000_33.l1).LIZ;
            c1661790tEk.LIZIZ = ((SlidesVideoPlayerPresenter) aObjectS87S0200000_33.l0).f.d;
            c1661790tEk.LIZLLL = String.valueOf(mediaError.errorCode);
            C1664210tIe.LIZIZ(c1661790tEk);
        }
    }

    public static final void onChanged$2(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        int size;
        List<ImageUrlStruct> list;
        Integer num = (Integer) obj;
        Aweme aweme = ((C146D) aObjectS87S0200000_33.l0).getAweme();
        if (aweme != null && (list = aweme.images) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        int i = size - 1;
        if (num != null && num.intValue() == i) {
            String str = ((AdFeedGestureComponent) aObjectS87S0200000_33.l1).A;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("image ad last image (");
            sb.append(num);
            sb.append(')');
            AdALogHelper.LJIIIIZZ(str, StringBuilderCache.release(sb));
            ((AdFeedGestureComponent) aObjectS87S0200000_33.l1).LJJLIIIJJIZ();
            return;
        }
        String str2 = ((AdFeedGestureComponent) aObjectS87S0200000_33.l1).A;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("image ad other image (");
        sb2.append(num);
        sb2.append(')');
        AdALogHelper.LJIIIIZZ(str2, StringBuilderCache.release(sb2));
        ((AdFeedGestureComponent) aObjectS87S0200000_33.l1).LJJLIIIJL();
    }

    public static final void onChanged$23(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        String aid;
        QLiveData<Integer> qLiveData;
        AutoPlayComponent autoPlayComponent = (AutoPlayComponent) aObjectS87S0200000_33.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger move to next by ");
        sb.append((String) obj);
        sb.append(", currentAid = ");
        Aweme currentItem = ((InterfaceC1659530tB6) aObjectS87S0200000_33.l1).feedDataContext().getCurrentItem();
        if (currentItem != null) {
            aid = currentItem.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        autoPlayComponent.LJZ(StringBuilderCache.release(sb));
        AutoPlayViewModel autoPlayViewModelLJLJL = ((AutoPlayComponent) aObjectS87S0200000_33.l0).LJLJL();
        if (autoPlayViewModelLJLJL != null && (qLiveData = autoPlayViewModelLJLJL.f) != null) {
            qLiveData.setValue(Integer.valueOf(((InterfaceC1659530tB6) aObjectS87S0200000_33.l1).feedDataContext().getCurrentPosition() + 1));
        }
        ((InterfaceC1659530tB6) aObjectS87S0200000_33.l1).feedViewPagerContext().moveViewPagerToNext(true);
    }

    public static final void onChanged$3(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        View view;
        if (FamiliarFeedService.INSTANCE.isMixWrappedAweme(((C1655360t4N) aObjectS87S0200000_33.l0).LJIIIIZZ()) && FeedPinchService.INSTANCE.isUnderPinchDependentActivity(((C1655360t4N) aObjectS87S0200000_33.l0).LIZJ(), ((C1655360t4N) aObjectS87S0200000_33.l0).LJI())) {
            Object obj2 = (InterfaceC1655640t4p) ((C1655360t4N) aObjectS87S0200000_33.l0).LJFF.getValue();
            if ((obj2 instanceof View) && (view = (View) obj2) != null) {
                final C1655360t4N c1655360t4N = (C1655360t4N) aObjectS87S0200000_33.l0;
                final InterfaceC1655340t4L interfaceC1655340t4L = (InterfaceC1655340t4L) aObjectS87S0200000_33.l1;
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0t4H
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StoryGroupStruct storyGroup;
                        Aweme awemeLJIIIIZZ = c1655360t4N.LJIIIIZZ();
                        if (awemeLJIIIIZZ != null) {
                            storyGroup = awemeLJIIIIZZ.getStoryGroup();
                        } else {
                            storyGroup = null;
                        }
                        Intrinsics.checkNotNull(storyGroup, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct");
                        if (((MixGroupStruct) storyGroup).getFixedTotalCount()) {
                            FamiliarFeedService.INSTANCE.handleMixData(c1655360t4N.LJIIIIZZ(), false);
                            c1655360t4N.LJII().px(c1655360t4N.LJIIIIZZ(), true, null);
                            interfaceC1655340t4L.LLILZ(c1655360t4N.LJII().Vq(c1655360t4N.LJIIIIZZ()));
                            interfaceC1655340t4L.LLILLL();
                        }
                    }
                }, 300L);
            }
        }
    }

    public static final void onChanged$30(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        String aid;
        if (((Boolean) obj).booleanValue()) {
            ((CommonHorizonPresenter) aObjectS87S0200000_33.l0).a0().setCurrentPosition(0, false, 300L);
            if (!FamiliarFeedService.INSTANCE.isFeedShareCurrentUserNotOperator((Fragment) aObjectS87S0200000_33.l1) && !CommonAdDataBaseUtils.LJL(((CommonHorizonPresenter) aObjectS87S0200000_33.l0).j)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SPPresenter onRefresh startLoop call ");
                Aweme aweme = ((CommonHorizonPresenter) aObjectS87S0200000_33.l0).j;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                ALog.i("slides_clip", StringBuilderCache.release(sb));
                ((CommonHorizonPresenter) aObjectS87S0200000_33.l0).v0(true);
            }
        }
    }

    public static final void onChanged$31(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        String authorUid;
        FollowStatus followStatus = (FollowStatus) obj;
        Aweme aweme = ((C146D) aObjectS87S0200000_33.l0).getAweme();
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null && TextUtils.equals(followStatus.getUserId(), authorUid) && followStatus.isFollowSuccess()) {
            if (followStatus.getFollowStatus() != 1 && followStatus.getFollowStatus() != 2 && followStatus.getFollowStatus() != 4) {
                TagLayout tagLayout = ((C1673020tWr) aObjectS87S0200000_33.l1).D;
                if (tagLayout != null) {
                    tagLayout.setVisibility(8);
                    return;
                }
                return;
            }
            TagLayout tagLayout2 = ((C1673020tWr) aObjectS87S0200000_33.l1).D;
            if (tagLayout2 == null) {
                return;
            }
            tagLayout2.setVisibility(0);
        }
    }

    public static final void onChanged$4(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        String aid;
        int currentPosition;
        C1655700t4v c1655700t4v = (C1655700t4v) obj;
        String str = c1655700t4v.LIZIZ;
        Aweme awemeLJIIIIZZ = ((C1655460t4X) aObjectS87S0200000_33.l0).LJIIIIZZ();
        if (awemeLJIIIIZZ != null) {
            aid = awemeLJIIIIZZ.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            int i = c1655700t4v.LIZ;
            if (i != 1) {
                if (i == 2 && (currentPosition = ((InterfaceC1655340t4L) aObjectS87S0200000_33.l1).getCurrentPosition()) > 0) {
                    ((InterfaceC1655340t4L) aObjectS87S0200000_33.l1).LLILZLL(currentPosition - 1);
                    return;
                }
                return;
            }
            ((InterfaceC1655340t4L) aObjectS87S0200000_33.l1).LLILLIZIL(!c1655700t4v.LIZJ);
        }
    }

    public static final void onChanged$6(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) throws JSONException {
        Long lValueOf;
        AwemeStatistics statistics;
        String str = (String) obj;
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(UGCMonitor.EVENT_COMMENT, str);
                Aweme aweme = ((C146D) aObjectS87S0200000_33.l0).getAweme();
                if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                    lValueOf = Long.valueOf(statistics.getCommentCount());
                } else {
                    lValueOf = null;
                }
                jSONObject.put("commentCount", lValueOf);
                ((AsyncLokiComponent) aObjectS87S0200000_33.l1).LJLIIIL("commentObserver", jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.AsyncLokiComponent$onCommentEvent$1", "ocha1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static final void onChanged$7(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) throws JSONException {
        Long lValueOf;
        AwemeStatistics statistics;
        C1673230tXC c1673230tXC = (C1673230tXC) obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", c1673230tXC.LIZIZ);
            Aweme aweme = ((C146D) aObjectS87S0200000_33.l0).getAweme();
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                lValueOf = Long.valueOf(statistics.getDiggCount());
            } else {
                lValueOf = null;
            }
            jSONObject.put("diggCount", lValueOf);
            ((AsyncLokiComponent) aObjectS87S0200000_33.l1).LJLIIIL("diggUserObserver", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.AsyncLokiComponent$onDiggUpdateEvent$1", "ocha1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void onChanged$8(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) throws JSONException {
        Long lValueOf;
        ILokiBus iLokiBusLIZ;
        AwemeStatistics statistics;
        String str = (String) obj;
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(UGCMonitor.EVENT_COMMENT, str);
                Aweme aweme = ((C146D) aObjectS87S0200000_33.l0).getAweme();
                if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                    lValueOf = Long.valueOf(statistics.getCommentCount());
                } else {
                    lValueOf = null;
                }
                jSONObject.put("commentCount", lValueOf);
                C191Z c191z = ((LokiComponent) aObjectS87S0200000_33.l1).B;
                if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
                    iLokiBusLIZ.LJ("commentObserver", jSONObject);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.LokiComponent$onCommentEvent$1", "ocha1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static final void onChanged$9(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) throws JSONException {
        Long lValueOf;
        ILokiBus iLokiBusLIZ;
        AwemeStatistics statistics;
        C1672950tWk c1672950tWk = (C1672950tWk) obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", c1672950tWk.LIZ);
            Aweme aweme = ((C146D) aObjectS87S0200000_33.l0).getAweme();
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                lValueOf = Long.valueOf(statistics.getDiggCount());
            } else {
                lValueOf = null;
            }
            jSONObject.put("diggCount", lValueOf);
            C191Z c191z = ((LokiComponent) aObjectS87S0200000_33.l1).B;
            if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
                iLokiBusLIZ.LJ("diggUserObserver", jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.LokiComponent$onDiggIconClickEvent$1", "ocha1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void onChanged$1(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        Pair pair = (Pair) obj;
        if (((PinchFixedPresenter) aObjectS87S0200000_33.l0).B && PhotosScaleService.INSTANCE.LJIILL() == 1 && C21629519e6.LJJJIL(((C1072310dty) aObjectS87S0200000_33.l1).LIZ)) {
            int iIntValue = ((Number) pair.getSecond()).intValue();
            if (iIntValue != 0) {
                if (iIntValue != 3 && iIntValue != 5 && iIntValue != 6 && iIntValue != 7 && iIntValue != 8) {
                    return;
                }
                ((PinchFixedPresenter) aObjectS87S0200000_33.l0).LJJJJLI().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((PinchFixedPresenter) aObjectS87S0200000_33.l0).getContext(), R.color.transparent));
                ((PinchFixedPresenter) aObjectS87S0200000_33.l0).LJJJJLI().LJFF(true);
                return;
            }
            ((PinchFixedPresenter) aObjectS87S0200000_33.l0).LJJJJLI().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((PinchFixedPresenter) aObjectS87S0200000_33.l0).getContext(), R.color.ConstBGInverse));
            ((PinchFixedPresenter) aObjectS87S0200000_33.l0).LJJJJLI().LJFF(false);
        }
    }

    public static final void onChanged$15(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        String aid;
        HandyViewPager handyViewPager;
        HandyViewPager handyViewPager2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ICommonHorizonView commonHorizonView;
        HorizonPagerAdapter.Holder childViewHolder;
        HorizonAdPhotoDetailPresenter horizonAdPhotoDetailPresenter = (HorizonAdPhotoDetailPresenter) aObjectS87S0200000_33.l0;
        Aweme aweme = ((CommonHorizonParams) aObjectS87S0200000_33.l1).getAweme();
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Pair<String, Integer> pair = new Pair<>(aid, obj);
        horizonAdPhotoDetailPresenter.getClass();
        String first = pair.getFirst();
        Aweme aweme2 = horizonAdPhotoDetailPresenter.getParams().getAweme();
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (TextUtils.equals(first, aid2)) {
            C1659900tBh c1659900tBhLJJIJIIJI = horizonAdPhotoDetailPresenter.LJJIJIIJI();
            if (c1659900tBhLJJIJIIJI != null) {
                c1659900tBhLJJIJIIJI.LIZ = pair;
            }
            ICommonHorizonView commonHorizonView2 = horizonAdPhotoDetailPresenter.getParams().getCommonHorizonView();
            if (commonHorizonView2 != null && (handyViewPager = commonHorizonView2.getHandyViewPager()) != null) {
                int childCount = handyViewPager.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ICommonHorizonView commonHorizonView3 = horizonAdPhotoDetailPresenter.getParams().getCommonHorizonView();
                    if (commonHorizonView3 != null && (handyViewPager2 = commonHorizonView3.getHandyViewPager()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(handyViewPager2, i)) != null && (commonHorizonView = horizonAdPhotoDetailPresenter.getParams().getCommonHorizonView()) != null && (childViewHolder = commonHorizonView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null) {
                        ViewModel viewModel = new ViewModelProvider(childViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
                        Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
                        HolderAbilityVM holderAbilityVM = (HolderAbilityVM) viewModel;
                        if (holderAbilityVM != null) {
                            holderAbilityVM.h.LJI(pair);
                        }
                    }
                }
            }
        }
    }

    public static final void onChanged$18(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        String aid;
        Pair pair = (Pair) obj;
        try {
            C1661680tEZ c1661680tEZ = (C1661680tEZ) ((SlidesDetailVideoItemViewHolder) aObjectS87S0200000_33.l0).f9443t.getValue();
            if (c1661680tEZ != null) {
                SlidesDetailVideoItemViewHolder slidesDetailVideoItemViewHolder = (SlidesDetailVideoItemViewHolder) aObjectS87S0200000_33.l0;
                if (c1661680tEZ.LIZIZ(C1657280t7T.LIZ(slidesDetailVideoItemViewHolder.g.Zk1(slidesDetailVideoItemViewHolder.h))) && ((Boolean) pair.getSecond()).booleanValue() && ((SlidesDetailVideoItemViewHolder) aObjectS87S0200000_33.l0).n.getVisibility() == 0) {
                    ((SlidesDetailVideoItemViewHolder) aObjectS87S0200000_33.l0).LJIIIZ();
                    StringBuilder sb = new StringBuilder("VHCode:");
                    sb.append(((SlidesDetailVideoItemViewHolder) aObjectS87S0200000_33.l0).hashCode());
                    sb.append(" position:");
                    sb.append(((SlidesDetailVideoItemViewHolder) aObjectS87S0200000_33.l0).h);
                    sb.append(" hideCover ");
                    Aweme aweme = ((C1661240tDr) aObjectS87S0200000_33.l1).LIZLLL;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    ALog.i("slides_clip", sb.toString());
                }
            }
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.pho3.vie.SlidesDetailVideoItemViewHolder$mFirstFrameRenderObserver$1", "ocha1", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public static final void onChanged$19(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        boolean z;
        IPinchViewModel iPinchViewModel;
        RevisitAutoPlayViewModel revisitAutoPlayViewModel;
        QLiveData<Boolean> qLiveDataYk1;
        RevisitAutoPlayViewModel revisitAutoPlayViewModel2;
        QLiveData<Boolean> qLiveDataYk12;
        if (FollowUpPlaybackSequenceSwitchExperiment.LIZ() && FollowUpPlaybackSequenceSwitchExperiment.LIZJ(((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).getEventType(), ((InterfaceC1659530tB6) aObjectS87S0200000_33.l1).getFeedParamP().getTabName()) && ((revisitAutoPlayViewModel2 = ((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).f9821m) == null || (qLiveDataYk12 = revisitAutoPlayViewModel2.Yk1()) == null || !Intrinsics.areEqual(qLiveDataYk12.getValue(), Boolean.TRUE))) {
            return;
        }
        if ((Intrinsics.areEqual(((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).getEventType(), "homepage_mediumvideo") && C1092630eQk.LIZ && ((revisitAutoPlayViewModel = ((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).f9821m) == null || (qLiveDataYk1 = revisitAutoPlayViewModel.Yk1()) == null || !Intrinsics.areEqual(qLiveDataYk1.getValue(), Boolean.TRUE))) || C21629519e6.LJJJJI(((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).getCurrentAweme())) {
            return;
        }
        if ((!Intrinsics.areEqual(((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).getEventType(), "personal_homepage") || !Intrinsics.areEqual(((InterfaceC1659530tB6) aObjectS87S0200000_33.l1).getFeedParamP().getTabName(), "collection")) && !Intrinsics.areEqual(((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).getEventType(), "douyinselect_homepage_my_tab")) {
            z = false;
        } else {
            z = true;
        }
        if (FollowUpPlaybackSequenceExperiment.LIZJ() == 1 && !z) {
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).getEventType(), "watch_later_play");
        if (FollowUpPlaybackSequenceExperiment.LIZJ() == 3 && (iPinchViewModel = ((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).l) != null && iPinchViewModel.Eg1() && (z || zAreEqual)) {
            return;
        }
        ((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).LJJZ();
    }

    public static final void onChanged$20(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        boolean z;
        IPinchViewModel iPinchViewModel;
        RevisitAutoPlayViewModel revisitAutoPlayViewModel;
        QLiveData<Boolean> qLiveDataYk1;
        RevisitAutoPlayViewModel revisitAutoPlayViewModel2;
        QLiveData<Boolean> qLiveDataYk12;
        if (FollowUpPlaybackSequenceSwitchExperiment.LIZ() && FollowUpPlaybackSequenceSwitchExperiment.LIZJ(((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).getEventType(), ((InterfaceC1659530tB6) aObjectS87S0200000_33.l1).getFeedParamP().getTabName()) && ((revisitAutoPlayViewModel2 = ((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).f9821m) == null || (qLiveDataYk12 = revisitAutoPlayViewModel2.Yk1()) == null || !Intrinsics.areEqual(qLiveDataYk12.getValue(), Boolean.TRUE))) {
            return;
        }
        if (Intrinsics.areEqual(((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).getEventType(), "homepage_mediumvideo") && C1092630eQk.LIZ && ((revisitAutoPlayViewModel = ((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).f9821m) == null || (qLiveDataYk1 = revisitAutoPlayViewModel.Yk1()) == null || !Intrinsics.areEqual(qLiveDataYk1.getValue(), Boolean.TRUE))) {
            return;
        }
        if ((!Intrinsics.areEqual(((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).getEventType(), "personal_homepage") || !Intrinsics.areEqual(((InterfaceC1659530tB6) aObjectS87S0200000_33.l1).getFeedParamP().getTabName(), "collection")) && !Intrinsics.areEqual(((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).getEventType(), "douyinselect_homepage_my_tab")) {
            z = false;
        } else {
            z = true;
        }
        if (FollowUpPlaybackSequenceExperiment.LIZJ() == 1 && !z) {
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).getEventType(), "watch_later_play");
        if (FollowUpPlaybackSequenceExperiment.LIZJ() == 3 && (iPinchViewModel = ((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).l) != null && iPinchViewModel.Eg1() && (z || zAreEqual)) {
            return;
        }
        ((FollowUpRevisitComponent) aObjectS87S0200000_33.l0).LJJZ();
    }

    public static final void onChanged$21(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        Aweme awemeLIZIZ;
        long jLJFF;
        FeedPlayBaseParam feedPlayBaseParam = (FeedPlayBaseParam) obj;
        C1679440thD c1679440thD = ((MultiDeviceResumeComponent) aObjectS87S0200000_33.l0).n;
        if (c1679440thD != null && (awemeLIZIZ = c1679440thD.LIZIZ()) != null) {
            MultiDeviceResumeComponent multiDeviceResumeComponent = (MultiDeviceResumeComponent) aObjectS87S0200000_33.l0;
            InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aObjectS87S0200000_33.l1;
            if (Intrinsics.areEqual(awemeLIZIZ.getAid(), feedPlayBaseParam.getId())) {
                C1679440thD c1679440thD2 = multiDeviceResumeComponent.n;
                if (c1679440thD2 != null) {
                    jLJFF = c1679440thD2.LJFF();
                } else {
                    jLJFF = 0;
                }
                long duration = interfaceC1659530tB6.feedPlayerContext().LJIIJ().getDuration();
                int iLJFF = FeedDescExternalKt.LJFF(((jLJFF * 1000.0f) / duration) * 100);
                if (1 <= iLJFF && iLJFF < 100) {
                    interfaceC1659530tB6.feedPlayerContext().seek(awemeLIZIZ, iLJFF + 0.0f);
                }
                QPlayVM qPlayVM = (QPlayVM) multiDeviceResumeComponent.f9917t.getValue();
                if (qPlayVM != null) {
                    qPlayVM.c.removeObserver((androidx.lifecycle.Observer) multiDeviceResumeComponent.s.getValue());
                }
                multiDeviceResumeComponent.n = null;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insertContentRenderObserver: secondProgress: ");
                sb.append(jLJFF);
                sb.append(", totalMSProgress: ");
                sb.append(duration);
                sb.append(", p: ");
                sb.append(iLJFF);
                ALog.i("MDRComponent", StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$25(Y.AObjectS87S0200000_33 r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.feed.model.MixStruct r7 = (com.ss.android.ugc.aweme.feed.model.MixStruct) r7
            if (r7 == 0) goto L8b
            java.lang.Object r1 = r6.l0
            androidx.lifecycle.MutableLiveData r1 = (androidx.lifecycle.MutableLiveData) r1
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment r0 = (com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment) r0
            r1.removeObserver(r6)
            com.ss.android.ugc.aweme.mix.refactor.dialog.RecTabPresenter r5 = r0.GV()
            if (r5 == 0) goto L8b
            boolean r0 = X.C1699130uCy.LJIILJJIL(r7)
            r6 = 0
            r2 = 0
            r4 = 1
            if (r0 == 0) goto La4
            int r0 = r7.hasRecommendMix
            if (r0 == 0) goto La4
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.author
            if (r0 == 0) goto L3e
            java.lang.String r0 = r0.getUid()
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.account.service.IAccountUserService r1 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.author
            if (r0 == 0) goto La2
            java.lang.String r0 = r0.getUid()
        L38:
            boolean r0 = r1.isMe(r0)
            if (r0 != 0) goto La4
        L3e:
            r0 = 1
        L3f:
            r5.LJIIL = r0
            X.0uDS r0 = r5.LIZIZ
            com.ss.android.ugc.aweme.mix.dialog.SCENE r0 = r0.LIZ
            boolean r3 = r0.isDetail()
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.author
            if (r0 == 0) goto L51
            java.lang.String r2 = r0.getUid()
        L51:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            com.ss.android.ugc.aweme.feed.model.MixStatusStruct r0 = r7.status
            if (r0 == 0) goto La0
            int r1 = r0.getStatus()
            r0 = 3
            if (r1 != r0) goto La0
            r0 = 1
        L69:
            if (r3 == 0) goto L71
            if (r2 != 0) goto L71
            if (r0 == 0) goto L71
            r5.LJIIL = r6
        L71:
            boolean r0 = r5.LJFF()
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.mix.videodetail.CompilationTabView r0 = r5.LJ()
            if (r0 == 0) goto L80
            r0.setVisibility(r6)
        L80:
            X.0uE2 r0 = r5.LIZ()
            if (r0 == 0) goto L88
            r0.B = r4
        L88:
            r5.LJII(r4)
        L8b:
            return
        L8c:
            X.0uE2 r0 = r5.LIZ()
            if (r0 == 0) goto L94
            r0.B = r6
        L94:
            com.ss.android.ugc.aweme.mix.videodetail.CompilationTabView r1 = r5.LJ()
            if (r1 == 0) goto L8b
            r0 = 8
            r1.setVisibility(r0)
            return
        La0:
            r0 = 0
            goto L69
        La2:
            r0 = r2
            goto L38
        La4:
            r0 = 0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS87S0200000_33.onChanged$25(Y.AObjectS87S0200000_33, java.lang.Object):void");
    }

    public static final void onChanged$26(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        String eventType;
        String aid;
        String seriesId;
        if (((SeriesFlowVM) aObjectS87S0200000_33.l0).Ml1(((PlayletVideoAutoPlayComponent) aObjectS87S0200000_33.l1).getCurrentAweme())) {
            PlayletVideoAutoPlayComponent playletVideoAutoPlayComponent = (PlayletVideoAutoPlayComponent) aObjectS87S0200000_33.l1;
            String eventType2 = playletVideoAutoPlayComponent.getEventType();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            FeedParam paramP = playletVideoAutoPlayComponent.a.getParamP();
            if (paramP != null) {
                eventType = paramP.getEventType();
            } else {
                eventType = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            Aweme currentAweme = playletVideoAutoPlayComponent.getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("current_aweme_id", aid);
            Aweme currentAweme2 = playletVideoAutoPlayComponent.getCurrentAweme();
            if (currentAweme2 != null) {
                seriesId = currentAweme2.getSeriesId();
            } else {
                seriesId = null;
            }
            eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
            C1697090u9g.LJIILJJIL(eventType2, "playlet_auto_play_prerequest_success", eventMapBuilderNewBuilder.builder(), playletVideoAutoPlayComponent.getCurrentAweme(), null);
            ((PlayletVideoAutoPlayComponent) aObjectS87S0200000_33.l1).LLIFFJFJJ("trigger fetch success go preload");
            ((PlayletVideoAutoPlayComponent) aObjectS87S0200000_33.l1).LLFZ((SeriesFlowVM) aObjectS87S0200000_33.l0);
            ((SeriesFlowVM) aObjectS87S0200000_33.l0).ol1().removeObserver(aObjectS87S0200000_33);
            ((PlayletVideoAutoPlayComponent) aObjectS87S0200000_33.l1).R = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$27(Y.AObjectS87S0200000_33 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS87S0200000_33.onChanged$27(Y.AObjectS87S0200000_33, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, java.lang.String] */
    public static final void onChanged$29(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        String[] stringArray;
        Observable observableSubscribeOn;
        List<StoryIdStruct> storyIdList;
        List listTakeLast;
        List<StoryIdStruct> listReversed;
        List list = (List) obj;
        ((UnPeekLiveData) aObjectS87S0200000_33.l0).removeObserver(aObjectS87S0200000_33);
        if (list != null && !list.isEmpty()) {
            if (C1115700f1x.LIZ(CameraPositionSearchWaitTime.DEFAULT)) {
                stringArray = new String[0];
            } else {
                Keva repo = Keva.getRepo("PROFILE_SHOWED_CHANGE_MUSIC_INFO");
                ((C19434410tv) aObjectS87S0200000_33.l1).getClass();
                stringArray = repo.getStringArray(C19434410tv.LJFF(), new String[0]);
            }
            C19434410tv c19434410tv = (C19434410tv) aObjectS87S0200000_33.l1;
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            c19434410tv.getClass();
            if (((Aweme) mutableList.get(0)).getStoryGroup() != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                StoryGroupStruct storyGroup = ((Aweme) mutableList.get(0)).getStoryGroup();
                if (storyGroup != null && (storyIdList = storyGroup.getStoryIdList()) != null && (listTakeLast = CollectionsKt___CollectionsKt.takeLast(storyIdList, 20)) != null && (listReversed = CollectionsKt___CollectionsKt.reversed(listTakeLast)) != null) {
                    for (StoryIdStruct storyIdStruct : listReversed) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((String) objectRef.element);
                        sb.append(storyIdStruct.getStoryId());
                        sb.append(',');
                        objectRef.element = StringBuilderCache.release(sb);
                    }
                }
                observableSubscribeOn = Observable.create(new AOSubscribeS360S0200000_8(objectRef, mutableList, 1)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            } else {
                observableSubscribeOn = Observable.just(mutableList).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            }
            observableSubscribeOn.subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS501S0200000_28((C19434410tv) aObjectS87S0200000_33.l1, stringArray, 66), 81), new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33((C19434410tv) aObjectS87S0200000_33.l1, 600), 81));
            return;
        }
        C549160LYx.LIZ((C19434410tv) aObjectS87S0200000_33.l1, false);
    }

    public static final void onChanged$22(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        String string;
        String aid;
        AntiAddictionMask.AntiAddictionMaskType antiAddictionMaskType;
        boolean z;
        String str;
        String str2;
        View.OnClickListener onClickListener;
        String str3;
        View.OnClickListener onClickListener2;
        int i;
        int i2;
        String str4;
        RemindEvent remindEvent;
        Aweme item;
        Integer numValueOf;
        C1318010kIG c1318010kIG;
        Aweme aweme;
        RemindEvent remindEvent2 = (RemindEvent) obj;
        AntiAddictionComponent antiAddictionComponent = (AntiAddictionComponent) aObjectS87S0200000_33.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remindEventObserver: receive(");
        if (remindEvent2 == null || (string = remindEvent2.toString()) == null) {
            string = "null";
        }
        sb.append(string);
        sb.append(')');
        StringBuilderCache.release(sb);
        antiAddictionComponent.getClass();
        AntiAddictionComponent antiAddictionComponent2 = (AntiAddictionComponent) aObjectS87S0200000_33.l0;
        if (remindEvent2 == null || !remindEvent2.LJIILIIL()) {
            remindEvent2 = null;
        }
        antiAddictionComponent2.l = remindEvent2;
        List<Aweme> listV3 = ((InterfaceC1659530tB6) aObjectS87S0200000_33.l1).feedDataContext().v3();
        int i3 = -1;
        boolean z2 = false;
        for (int size = listV3.size() - 1; -1 < size; size--) {
            if (C03VX.LIZ(listV3.get(size))) {
                i3 = size;
                z2 = true;
            }
        }
        AntiAddictionComponent antiAddictionComponent3 = (AntiAddictionComponent) aObjectS87S0200000_33.l0;
        if (antiAddictionComponent3.l == null) {
            if (z2 && i3 != antiAddictionComponent3.LJJLIL() && !C1671000tTb.LIZ(((AntiAddictionComponent) aObjectS87S0200000_33.l0).getCurrentAweme())) {
                AntiAddictionComponent antiAddictionComponent4 = (AntiAddictionComponent) aObjectS87S0200000_33.l0;
                antiAddictionComponent4.k.post(new RunnableC8382039d(antiAddictionComponent4, listV3.get(i3)));
            }
            CrashlyticsWrapper.log(4, "AntiAddiction_Test", "mRemindEvent == null");
            return;
        }
        IAntiAddictionService iAntiAddictionServiceAntiAddictionService = ComplianceServiceProvider.antiAddictionService();
        RemindEvent remindEvent3 = ((AntiAddictionComponent) aObjectS87S0200000_33.l0).l;
        Intrinsics.checkNotNull(remindEvent3);
        antiAddictionComponent3.f9925m = iAntiAddictionServiceAntiAddictionService.LJI(remindEvent3);
        AntiAddictionComponent antiAddictionComponent5 = (AntiAddictionComponent) aObjectS87S0200000_33.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("get mReminderUXStyle (");
        C1316710kGA c1316710kGA = ((AntiAddictionComponent) aObjectS87S0200000_33.l0).f9925m;
        if (c1316710kGA != null && (c1318010kIG = c1316710kGA.LJFF) != null && (aweme = c1318010kIG.LIZ) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb2.append(aid);
        sb2.append(')');
        StringBuilderCache.release(sb2);
        antiAddictionComponent5.getClass();
        AntiAddictionComponent antiAddictionComponent6 = (AntiAddictionComponent) aObjectS87S0200000_33.l0;
        C1316710kGA c1316710kGA2 = antiAddictionComponent6.f9925m;
        if (c1316710kGA2 != null && c1316710kGA2.LJFF != null) {
            RemindEvent remindEvent4 = antiAddictionComponent6.l;
            Intrinsics.checkNotNull(remindEvent4);
            C1316710kGA c1316710kGA3 = ((AntiAddictionComponent) aObjectS87S0200000_33.l0).f9925m;
            Intrinsics.checkNotNull(c1316710kGA3);
            C1318010kIG c1318010kIG2 = c1316710kGA3.LJFF;
            Intrinsics.checkNotNull(c1318010kIG2);
            Aweme aweme2 = c1318010kIG2.LIZ;
            aweme2.setAwemeType(7000);
            if (remindEvent4.LJIIIZ() == 3) {
                antiAddictionMaskType = AntiAddictionMask.AntiAddictionMaskType.REMIND_BLOCK;
            } else {
                C1318010kIG c1318010kIG3 = c1316710kGA3.LJFF;
                if (c1318010kIG3 != null && c1318010kIG3.LIZIZ == 2) {
                    antiAddictionMaskType = AntiAddictionMask.AntiAddictionMaskType.REMIND_STYLE_2;
                } else {
                    antiAddictionMaskType = AntiAddictionMask.AntiAddictionMaskType.REMIND_STYLE_1;
                }
            }
            if (remindEvent4.LJIIJ() == 2) {
                z = true;
            } else {
                z = false;
            }
            int iLJIIJ = remindEvent4.LJIIJ();
            int iLJIIIZ = remindEvent4.LJIIIZ();
            C1318010kIG c1318010kIG4 = c1316710kGA3.LJFF;
            if (c1318010kIG4 != null) {
                str = c1318010kIG4.LJ;
            } else {
                str = null;
            }
            String str5 = c1316710kGA3.LIZIZ;
            String str6 = c1316710kGA3.LIZJ;
            C1316730kGC c1316730kGC = c1316710kGA3.LIZLLL;
            if (c1316730kGC != null) {
                str2 = c1316730kGC.LIZ;
            } else {
                str2 = null;
            }
            String strValueOf = String.valueOf(str2);
            C1316730kGC c1316730kGC2 = c1316710kGA3.LIZLLL;
            if (c1316730kGC2 != null) {
                onClickListener = c1316730kGC2.LIZIZ;
            } else {
                onClickListener = null;
            }
            Pair pair = TuplesKt.to(strValueOf, onClickListener);
            C1316730kGC c1316730kGC3 = c1316710kGA3.LJ;
            if (c1316730kGC3 != null) {
                str3 = c1316730kGC3.LIZ;
            } else {
                str3 = null;
            }
            String strValueOf2 = String.valueOf(str3);
            C1316730kGC c1316730kGC4 = c1316710kGA3.LJ;
            if (c1316730kGC4 != null) {
                onClickListener2 = c1316730kGC4.LIZIZ;
            } else {
                onClickListener2 = null;
            }
            Pair pair2 = TuplesKt.to(strValueOf2, onClickListener2);
            long jLJIIJJI = remindEvent4.LJIIJJI();
            boolean z3 = c1316710kGA3.LJI;
            long jLJII = remindEvent4.LJII();
            C1318010kIG c1318010kIG5 = c1316710kGA3.LJFF;
            if (c1318010kIG5 != null) {
                i = c1318010kIG5.LIZJ;
            } else {
                i = 0;
            }
            aweme2.setAntiAddictionMask(new AntiAddictionMask(c1316710kGA3, antiAddictionMaskType, z, iLJIIIZ, iLJIIJ, str, str5, str6, pair, pair2, jLJIIJJI, jLJII, z3, i));
            if (z2) {
                if (i3 > ((InterfaceC1659530tB6) aObjectS87S0200000_33.l1).feedDataContext().getCurrentPosition()) {
                    if (C1020003s3.LIZ(listV3.get(i3).getAid(), aweme2.getAid())) {
                        CrashlyticsWrapper.log(4, "AntiAddiction_Test", "antiAid == inListItemAid");
                        return;
                    }
                    if (((InterfaceC1659530tB6) aObjectS87S0200000_33.l1).feedViewPagerContext().LJIIL()) {
                        CrashlyticsWrapper.log(4, "AntiAddiction_Test", "not replace:isScrollUp()");
                        return;
                    }
                    String eventType = ((AntiAddictionComponent) aObjectS87S0200000_33.l0).getEventType();
                    AntiAddictionComponent antiAddictionComponent7 = (AntiAddictionComponent) aObjectS87S0200000_33.l0;
                    C1318450kIy.LIZIZ(eventType, antiAddictionComponent7.l, antiAddictionComponent7.f9925m, 0, "replace", antiAddictionComponent7.j, "");
                    ReplaceResult replaceResultLJIILJJIL = ((AntiAddictionComponent) aObjectS87S0200000_33.l0).a.feedDataContext().LJIILJJIL("anti_addiction", aweme2, i3);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("replaceResult: ");
                    if (replaceResultLJIILJJIL != null) {
                        numValueOf = Integer.valueOf(replaceResultLJIILJJIL.LIZ);
                    } else {
                        numValueOf = null;
                    }
                    sb3.append(numValueOf);
                    CrashlyticsWrapper.log(4, "AntiAddiction_Test", StringBuilderCache.release(sb3));
                    return;
                }
                CrashlyticsWrapper.log(4, "AntiAddiction_Test", "antiVideoIndex <= currentPosition");
                return;
            }
            AntiAddictionComponent antiAddictionComponent8 = (AntiAddictionComponent) aObjectS87S0200000_33.l0;
            antiAddictionComponent8.getClass();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("insertAntiAddictionAweme, total(");
            sb4.append(antiAddictionComponent8.a.feedDataContext().getItemCount());
            sb4.append(") currentIndex(");
            sb4.append(antiAddictionComponent8.LJJLIL());
            sb4.append(')');
            StringBuilderCache.release(sb4);
            if (antiAddictionComponent8.a.feedDataContext().getItemCount() <= 0) {
                str4 = "itemCount <= 0";
            } else {
                LoadMoreFrameLayout loadMoreLayout = antiAddictionComponent8.a.feedViewPagerContext().a.getLoadMoreLayout();
                if (loadMoreLayout != null && loadMoreLayout.getIsDragged()) {
                    str4 = "loadMoreLayoutIsDragged";
                } else {
                    LoadMoreFrameLayout loadMoreLayout2 = antiAddictionComponent8.a.feedViewPagerContext().a.getLoadMoreLayout();
                    if (loadMoreLayout2 != null && loadMoreLayout2.l == 0) {
                        str4 = "loadMoreLayoutIsLoading";
                    } else if (CommonAdDataBaseUtils.LJJJ(antiAddictionComponent8.getCurrentAweme())) {
                        str4 = "isAwesomeSplashAd";
                    } else {
                        if (antiAddictionComponent8.LJJLIL() + 1 < antiAddictionComponent8.a.feedDataContext().getItemCount() && ((remindEvent = antiAddictionComponent8.l) == null || remindEvent.LJIIJ() != 2 ? !(((item = antiAddictionComponent8.a.feedDataContext().getItem(antiAddictionComponent8.LJJLIL() + 1)) == null || !item.isAd()) && !antiAddictionComponent8.a.feedViewPagerContext().LJIIL()) : antiAddictionComponent8.a.feedViewPagerContext().LJIIL())) {
                            i2 = 2;
                        } else {
                            i2 = 1;
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("insertAntiAddictionAweme,insertDistance(");
                        sb5.append(i2);
                        sb5.append(") currentIndex(");
                        sb5.append(antiAddictionComponent8.LJJLIL());
                        sb5.append(')');
                        StringBuilderCache.release(sb5);
                        antiAddictionComponent8.a.feedDataContext().LJIILL("anti_insert_aweme", aweme2, antiAddictionComponent8.LJJLIL() + i2);
                        CrashlyticsWrapper.log(4, "AntiAddiction_Test", "insertResult: end");
                        if (i2 == 1) {
                            antiAddictionComponent8.a.feedPlayerContext().LJJIJLIJ();
                        }
                        str4 = "success";
                    }
                }
            }
            String eventType2 = ((AntiAddictionComponent) aObjectS87S0200000_33.l0).getEventType();
            AntiAddictionComponent antiAddictionComponent9 = (AntiAddictionComponent) aObjectS87S0200000_33.l0;
            C1318450kIy.LIZIZ(eventType2, antiAddictionComponent9.l, antiAddictionComponent9.f9925m, 0, "insert", antiAddictionComponent9.j, str4);
            return;
        }
        CrashlyticsWrapper.log(4, "AntiAddiction_Test", "reminderUXStyle?.awemeConfig == null");
        String eventType3 = ((AntiAddictionComponent) aObjectS87S0200000_33.l0).getEventType();
        AntiAddictionComponent antiAddictionComponent10 = (AntiAddictionComponent) aObjectS87S0200000_33.l0;
        C1318450kIy.LIZIZ(eventType3, antiAddictionComponent10.l, antiAddictionComponent10.f9925m, 1, "", antiAddictionComponent10.j, "awemeConfig == null");
    }

    public static final void onChanged$24(AObjectS87S0200000_33 aObjectS87S0200000_33, Object obj) {
        String aid;
        boolean z;
        int i;
        QLiveData<FeedInnerLandscapeAnimEvent> qLiveData;
        QLiveData<FeedInnerLandscapeAnimEvent> qLiveData2;
        C1676390tcI c1676390tcIW;
        final AlienCardClickEventType alienCardClickEventType = (AlienCardClickEventType) obj;
        Aweme aweme = ((C1676140tbt) aObjectS87S0200000_33.l0).getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C1676200tbz c1676200tbzLJIILL = C1676310tcA.LJIILL(aid);
        if (c1676200tbzLJIILL != null && c1676200tbzLJIILL.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        String str = "button";
        if (z) {
            if (alienCardClickEventType == AlienCardClickEventType.COMMON_ENTER_BUTTON) {
                AdRouterTaskFactoryServiceImpl adRouterTaskFactoryServiceImpl = (AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL();
                C1554520qRj c1554520qRjLJIIIIZZ = adRouterTaskFactoryServiceImpl.LJIIIIZZ(((C1676140tbt) aObjectS87S0200000_33.l0).getAweme(), "draw_ad");
                c1554520qRjLJIIIIZZ.LIZIZ.LJIILJJIL = true;
                Context activity = ((Fragment) aObjectS87S0200000_33.l1).getActivity();
                if (activity == null) {
                    activity = UGFileUtilsKt.getContext();
                }
                adRouterTaskFactoryServiceImpl.LJI(c1554520qRjLJIIIIZZ, activity).execute();
                C1676310tcA.LIZ(((C1676140tbt) aObjectS87S0200000_33.l0).U(), "background_ad", "otherclick", "button");
                C1676310tcA.LJ("mp_click", ((C1676140tbt) aObjectS87S0200000_33.l0).U());
                return;
            }
            return;
        }
        final C1676140tbt c1676140tbt = (C1676140tbt) aObjectS87S0200000_33.l0;
        Intrinsics.checkNotNull(alienCardClickEventType);
        FeedDirectPlayCardInfo feedDirectPlayCardInfo = c1676140tbt.d;
        if (feedDirectPlayCardInfo != null && Intrinsics.areEqual(feedDirectPlayCardInfo.isTestUser(), Boolean.TRUE) && (c1676390tcIW = c1676140tbt.W()) != null && !c1676390tcIW.LJI) {
            c1676390tcIW.LJI = true;
            c1676390tcIW.LIZLLL(null, "command_upload_feed_game_screenshot");
        }
        FeedDirectPlayCardInfo feedDirectPlayCardInfo2 = c1676140tbt.d;
        if (feedDirectPlayCardInfo2 != null && Intrinsics.areEqual(feedDirectPlayCardInfo2.isLandScape(), Boolean.TRUE) && !C1676140tbt.X()) {
            FeedDirectPlayCardInfo feedDirectPlayCardInfo3 = c1676140tbt.d;
            if (feedDirectPlayCardInfo3 != null && Intrinsics.areEqual(feedDirectPlayCardInfo3.isFeedInner(), Boolean.TRUE)) {
                FeedDirectPlayCardViewModel feedDirectPlayCardViewModel = c1676140tbt.c;
                if (feedDirectPlayCardViewModel != null && (qLiveData2 = feedDirectPlayCardViewModel.c) != null) {
                    Fragment fragment = c1676140tbt.videoItemParams.fragment;
                    Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
                    qLiveData2.observe(fragment, new AObserverS263S0100000_33(c1676140tbt, 142));
                }
                FeedDirectPlayCardViewModel feedDirectPlayCardViewModel2 = c1676140tbt.c;
                if (feedDirectPlayCardViewModel2 != null && (qLiveData = feedDirectPlayCardViewModel2.c) != null) {
                    qLiveData.postValue(FeedInnerLandscapeAnimEvent.ENTER_ANIM_EVENT);
                }
            } else {
                Fragment fragment2 = c1676140tbt.videoItemParams.fragment;
                C1BRK homepageContainerAbility = EzHomePage.INSTANCE.getHomepageContainerAbility();
                if (homepageContainerAbility != null) {
                    C921860ZzJ c921860ZzJ = new C921860ZzJ("direct_play");
                    c921860ZzJ.LIZIZ = Boolean.TRUE;
                    C921910ZzO c921910ZzO = new C921910ZzO();
                    C921870ZzK c921870ZzK = new C921870ZzK(2);
                    c921870ZzK.LIZIZ(50L);
                    c921910ZzO.LIZ = c921870ZzK.LIZ();
                    C921870ZzK c921870ZzK2 = new C921870ZzK(2);
                    c921870ZzK2.LIZIZ(50L);
                    c921860ZzJ.LIZJ = new C1014603rB(c921910ZzO.LIZ, c921870ZzK2.LIZ());
                    C921910ZzO c921910ZzO2 = new C921910ZzO();
                    C921870ZzK c921870ZzK3 = new C921870ZzK(1);
                    c921870ZzK3.LIZIZ(50L);
                    c921910ZzO2.LIZ = c921870ZzK3.LIZ();
                    C921870ZzK c921870ZzK4 = new C921870ZzK(1);
                    c921870ZzK4.LIZIZ(50L);
                    c921860ZzJ.LIZLLL = new C1014603rB(c921910ZzO2.LIZ, c921870ZzK4.LIZ());
                    Intrinsics.checkNotNull(fragment2);
                    C1014803rD c1014803rD = new C1014803rD(new C921940ZzR(fragment2).LIZ);
                    C1676120tbr c1676120tbr = c1676140tbt.l;
                    c921860ZzJ.LJFF = c1676120tbr;
                    C1676130tbs c1676130tbs = c1676140tbt.k;
                    c921860ZzJ.LJ = c1676130tbs;
                    homepageContainerAbility.Cn(new C1014403r9(c921860ZzJ.LIZ, c921860ZzJ.LIZIZ, c921860ZzJ.LIZJ, c921860ZzJ.LIZLLL, c1014803rD, c1676130tbs, c1676120tbr));
                }
            }
        }
        FeedDirectPlayCardInfo feedDirectPlayCardInfo4 = c1676140tbt.d;
        if (feedDirectPlayCardInfo4 != null && Intrinsics.areEqual(feedDirectPlayCardInfo4.isLandScape(), Boolean.TRUE) && !C1676140tbt.X()) {
            ThreadUtils.LIZJ(350L, new Runnable() { // from class: X.0tbw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1676140tbt.Z(alienCardClickEventType);
                }
            });
        } else {
            c1676140tbt.Z(alienCardClickEventType);
        }
        if (c1676200tbzLJIILL == null || !c1676200tbzLJIILL.LIZ()) {
            EventJsonBuilder eventJsonBuilderLJIIJJI = C1676310tcA.LJIIJJI(((C1676140tbt) aObjectS87S0200000_33.l0).U(), null);
            if (alienCardClickEventType == null) {
                i = -1;
            } else {
                i = C1676250tc4.LIZ[alienCardClickEventType.ordinal()];
            }
            if (i != 1) {
                if (i == 2) {
                    eventJsonBuilderLJIIJJI.addValuePair("enter_type", "feedplay_game");
                }
            } else {
                eventJsonBuilderLJIIJJI.addValuePair("enter_type", "feedplay_btn");
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventJsonBuilderLJIIJJI.build(), "com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardManager", "com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardManager", "commitActionEvent", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/alien_card/template/util/AlienCardClickEventType;Ljava/util/Map;)V", "0");
        }
        if (alienCardClickEventType == AlienCardClickEventType.COMMON_ENTER_CARD || alienCardClickEventType == AlienCardClickEventType.COMMON_TITLE) {
            C1675200taN.LIZIZ(((C1676140tbt) aObjectS87S0200000_33.l0).getAweme(), ((C1676140tbt) aObjectS87S0200000_33.l0).videoItemParams.getEventType(), "enter_scene", alienCardClickEventType);
        }
        Aweme aweme2 = ((C1676140tbt) aObjectS87S0200000_33.l0).getAweme();
        if (aweme2 == null || !aweme2.isAd()) {
            return;
        }
        int i2 = C1676240tc3.LIZ[alienCardClickEventType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    return;
                } else {
                    str = MiPushMessage.KEY_TITLE;
                }
            } else {
                str = "game";
            }
        }
        C1676310tcA.LIZ(((C1676140tbt) aObjectS87S0200000_33.l0).U(), "draw_ad", "realtime_click", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS87S0200000_33(Object obj, MutableLiveData<MixStruct> mutableLiveData, CompilationListFragment compilationListFragment) {
        this.$t = compilationListFragment;
        this.l0 = obj;
        this.l1 = mutableLiveData;
    }
}
