package Y;

import X.AbstractActivityC819310VyI;
import X.C0G0D;
import X.C1229410hzM;
import X.C1314450kCW;
import X.C1315250kDo;
import X.C1315610kEO;
import X.C1315620kEP;
import X.C1316930kGW;
import X.C1317080kGl;
import X.C1317540kHV;
import X.C1317560kHX;
import X.C1317570kHY;
import X.C1317600kHb;
import X.C1317630kHe;
import X.C1317770kHs;
import X.C1317910kI6;
import X.C1317940kI9;
import X.C1317950kIA;
import X.C1317980kID;
import X.C1318000kIF;
import X.C1320800kMl;
import X.C1322520kPX;
import X.C1331290kdg;
import X.C1332070kew;
import X.C1338870kpu;
import X.C1339200kqR;
import X.C1341450ku4;
import X.C1384140m0v;
import X.C16DU;
import X.C1700060uET;
import X.C780180UcH;
import X.C969440bE3;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ui.select.recommend.ChallengeRecommendGetter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AddictionMaskFetchLimit;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AddictionMaskStructList;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.RemindIdentifierUtilsKt;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockFragmentFactory;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.videofrompreference.tag.persistence.PreferenceTagShowPersistence;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomVisionSearchEntrancePresenter;
import com.ss.android.ugc.aweme.feed.ui.bottom.widget.helper.PoiFeedHelper;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.FeedBottomHotListBasePresenter;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.utils.YellowBarUtil;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.impl.AppUpdateService;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.music.api.MusicAwemeApi;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.ImService_extension;
import com.ss.android.ugc.aweme.profile.api.SchoolApiManager;
import com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMob4ServerPresenter;
import com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobFreqManager;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.teen.fallback.TeenMainFallbackFragment$checkGrayscaleUpdate$requestTagProvider$1;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment$checkGrayscaleUpdate$requestTagProvider$1;
import com.ss.android.ugc.aweme.tools.external.parse.ComposerDownloadHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.BtnPropertyStruct;
import com.ss.ugc.aweme.ChimeVideoInfo;
import com.ss.ugc.aweme.GuideBtnStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;

/* loaded from: classes22.dex */
public class ACallableS415S0100000_28 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$25(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        return ((Function0) aCallableS415S0100000_28.l0).invoke();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            case 26:
                return call$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return call$27(this);
            case 28:
                return call$28(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        return ChallengeRecommendGetter.LIZIZ(((C1332070kew) aCallableS415S0100000_28.l0).a);
    }

    public static final Object call$13(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        C1339200kqR.LIZ((C780180UcH) aCallableS415S0100000_28.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$18(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        return MusicAwemeApi.LIZ((C1338870kpu) aCallableS415S0100000_28.l0);
    }

    public static final Object call$23(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        AppUpdateService.LIZ().checkForUpdateNew((TeenMainFallbackFragment$checkGrayscaleUpdate$requestTagProvider$1) aCallableS415S0100000_28.l0, false);
        return Unit.INSTANCE;
    }

    public static final Object call$24(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        AppUpdateService.LIZ().checkForUpdateNew((TeenHomePageFragment$checkGrayscaleUpdate$requestTagProvider$1) aCallableS415S0100000_28.l0, false);
        return Unit.INSTANCE;
    }

    public static final Object call$28(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        return ImService_extension.getAllFriends(IMProxy.get(), (OfgToken) aCallableS415S0100000_28.l0);
    }

    public static final Object call$6(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        ((C1341450ku4) aCallableS415S0100000_28.l0).a.onSuccess();
        return null;
    }

    public static final Object call$12(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter = (FeedBottomVisionSearchEntrancePresenter) aCallableS415S0100000_28.l0;
        handlerMain.post(new Runnable() { // from class: X.0kNX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = feedBottomVisionSearchEntrancePresenter.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter2 = feedBottomVisionSearchEntrancePresenter;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0kNW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String aid;
                            Long l;
                            feedBottomVisionSearchEntrancePresenter2.getClass();
                            FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter3 = feedBottomVisionSearchEntrancePresenter2;
                            String str = "";
                            if (!Intrinsics.areEqual(feedBottomVisionSearchEntrancePresenter3.q, "")) {
                                String str2 = feedBottomVisionSearchEntrancePresenter3.h;
                                if (str2 != null) {
                                    str = str2;
                                }
                                String str3 = feedBottomVisionSearchEntrancePresenter3.q;
                                Aweme awemeLJJIJLIJ = feedBottomVisionSearchEntrancePresenter3.LJJIJLIJ();
                                if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                                    aid = GeckoXAdapter.INVALID_BUCKET_ID;
                                }
                                Aweme awemeLJJIJLIJ2 = feedBottomVisionSearchEntrancePresenter3.LJJIJLIJ();
                                if (awemeLJJIJLIJ2 != null) {
                                    l = awemeLJJIJLIJ2.authorUserId;
                                } else {
                                    l = null;
                                }
                                C1320800kMl.LJ(str, str3, aid, String.valueOf(l), "2", "", null, new ALambdaS928S0100000_44(feedBottomVisionSearchEntrancePresenter3, NitaOptAB.OPEN_ALL));
                            }
                        }
                    });
                }
            }
        });
        return null;
    }

    public static final Object call$19(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        return MusicAwemeApi.LIZIZ.queryMusicRelatedDetailInfo(MusicAwemeApi.LJ, ((C1338870kpu) aCallableS415S0100000_28.l0).LJ()).get();
    }

    public static final Object call$2(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        C1317080kGl c1317080kGl = (C1317080kGl) aCallableS415S0100000_28.l0;
        int i = c1317080kGl.LJ;
        if (i <= 0) {
            i = C1317080kGl.LJIIIIZZ.getInt(c1317080kGl.LIZ, 0);
        }
        int i2 = i + 10;
        c1317080kGl.LJ = i2;
        C1317080kGl.LJIIIIZZ.storeInt(c1317080kGl.LIZ, i2);
        return Unit.INSTANCE;
    }

    public static final Object call$22(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final FeedButtonFlashMob4ServerPresenter feedButtonFlashMob4ServerPresenter = (FeedButtonFlashMob4ServerPresenter) aCallableS415S0100000_28.l0;
        handlerMain.post(new Runnable() { // from class: X.0kpB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = feedButtonFlashMob4ServerPresenter.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final FeedButtonFlashMob4ServerPresenter feedButtonFlashMob4ServerPresenter2 = feedButtonFlashMob4ServerPresenter;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0kpA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str;
                            GuideBtnStruct guideBtnStruct;
                            List<BtnPropertyStruct> list;
                            BtnPropertyStruct btnPropertyStruct;
                            FeedButtonFlashMob4ServerPresenter feedButtonFlashMob4ServerPresenter3 = feedButtonFlashMob4ServerPresenter2;
                            FeedButtonFlashMobFreqManager feedButtonFlashMobFreqManager = feedButtonFlashMob4ServerPresenter3.v;
                            Aweme awemeLJJIJLIJ = feedButtonFlashMob4ServerPresenter3.LJJIJLIJ();
                            if (awemeLJJIJLIJ == null || (guideBtnStruct = awemeLJJIJLIJ.guideBtnDump) == null || (list = guideBtnStruct.buttons) == null || (btnPropertyStruct = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null || (str = btnPropertyStruct.btnText) == null) {
                                str = "";
                            }
                            feedButtonFlashMobFreqManager.LJ(feedButtonFlashMob4ServerPresenter2.LJJIZ().getAweme(), str);
                        }
                    });
                }
            }
        });
        return null;
    }

    public static final Object call$8(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        ((PreferenceTagShowPersistence) aCallableS415S0100000_28.l0).LIZIZ().LIZIZ++;
        PreferenceTagShowPersistence preferenceTagShowPersistence = (PreferenceTagShowPersistence) aCallableS415S0100000_28.l0;
        preferenceTagShowPersistence.LIZJ((ConcurrentHashMap) preferenceTagShowPersistence.LIZIZ.getValue());
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final C16DU c16du = (C16DU) aCallableS415S0100000_28.l0;
        handlerMain.post(new Runnable() { // from class: X.0kW4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = c16du.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final C16DU c16du2 = c16du;
                    handlerLIZIZ.post(new Runnable() { // from class: X.16DX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String aid;
                            Long l;
                            C16DU c16du3 = c16du2;
                            c16du3.getClass();
                            c16du3.F = SystemClock.elapsedRealtime();
                            c16du3.G = true;
                            Lazy lazy = PoiFeedHelper.LIZ;
                            if (PoiFeedHelper.LIZJ(c16du3.H.LJIIL())) {
                                String str = c16du3.h;
                                if (str == null) {
                                    str = "";
                                }
                                Aweme awemeLJJIJLIJ = c16du3.LJJIJLIJ();
                                if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                                    aid = GeckoXAdapter.INVALID_BUCKET_ID;
                                }
                                Aweme awemeLJJIJLIJ2 = c16du3.LJJIJLIJ();
                                if (awemeLJJIJLIJ2 != null) {
                                    l = awemeLJJIJLIJ2.authorUserId;
                                } else {
                                    l = null;
                                }
                                C1320800kMl.LJ(str, "life_leaderboard", aid, String.valueOf(l), "2", "", null, new ALambdaS926S0100000_42(c16du3, 227));
                                return;
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("outer_store_bar_show", c16du3.LJJJJLI(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBarPoiTradeDouPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBarPoiTradeDouPresenter", "mobShowRealImpl", "()V", "0");
                        }
                    });
                }
            }
        });
        return null;
    }

    public static final Object call$16(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        String aid;
        Long l;
        ((FeedBottomHotListBasePresenter) aCallableS415S0100000_28.l0).LJJJ();
        FeedBottomHotListBasePresenter feedBottomHotListBasePresenter = (FeedBottomHotListBasePresenter) aCallableS415S0100000_28.l0;
        feedBottomHotListBasePresenter.getClass();
        String str = feedBottomHotListBasePresenter.h;
        if (str == null) {
            str = "";
        }
        String strLJJIJLIJ = feedBottomHotListBasePresenter.LJJIJLIJ();
        Aweme aweme = feedBottomHotListBasePresenter.g;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Aweme aweme2 = feedBottomHotListBasePresenter.g;
        if (aweme2 != null) {
            l = aweme2.authorUserId;
        } else {
            l = null;
        }
        C1320800kMl.LIZJ(str, strLJJIJLIJ, aid, String.valueOf(l), null, new ALambdaS912S0100000_28(feedBottomHotListBasePresenter, 171));
        return null;
    }

    public static final Object call$17(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        List<String> urlList;
        UrlModel urlModelLIZ = ((C1384140m0v) aCallableS415S0100000_28.l0).LIZ();
        if (urlModelLIZ != null && (urlList = urlModelLIZ.getUrlList()) != null) {
            for (String str : urlList) {
                if (FrescoHelper.isDownloaded(Uri.parse(str))) {
                    break;
                }
                Fresco.getImagePipeline().prefetchToBitmapCache(ImageRequest.fromUri(Uri.parse(str)), null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        String str;
        if (Intrinsics.areEqual(((C1331290kdg) aCallableS415S0100000_28.l0).P2, "check_duet_origin_tag")) {
            str = ((C1331290kdg) aCallableS415S0100000_28.l0).V2;
        } else {
            str = ((C1331290kdg) aCallableS415S0100000_28.l0).o3;
        }
        return DetailFeedManager.LIZLLL(str, "");
    }

    public static final Object call$21(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        try {
            return SchoolApiManager.LIZ.schoolNearby(((Boolean) aCallableS415S0100000_28.l0).booleanValue()).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.api.SchoolApiManager$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static final Object call$26(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        String str = ((ComposerDownloadHelper) aCallableS415S0100000_28.l0).LJ;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uniqueKey");
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            ((ComposerDownloadHelper) aCallableS415S0100000_28.l0).LIZLLL().downloadFailed("video url not Ready");
        }
        return null;
    }

    public static final Object call$4(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        FragmentActivity activity = ((C1315620kEP) aCallableS415S0100000_28.l0).LIZ.getActivity();
        int iUV = ((C1315620kEP) aCallableS415S0100000_28.l0).LIZ.uV();
        if (iUV == 0) {
            DmtToast.makeNeutralToast(activity, R.string.__res_0x7f118b8b).show();
        } else {
            DmtToast.makeNeutralToast(activity, R.string.__res_0x7f11628b).show();
        }
        C1315250kDo.LJIIZILJ(iUV, activity);
        return null;
    }

    public static final Object call$7(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        C1322520kPX c1322520kPXLIZIZ = ((PreferenceTagShowPersistence) aCallableS415S0100000_28.l0).LIZIZ();
        c1322520kPXLIZIZ.LIZ++;
        c1322520kPXLIZIZ.LIZIZ = 0;
        PreferenceTagShowPersistence preferenceTagShowPersistence = (PreferenceTagShowPersistence) aCallableS415S0100000_28.l0;
        preferenceTagShowPersistence.LIZJ((ConcurrentHashMap) preferenceTagShowPersistence.LIZIZ.getValue());
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        String aid;
        Long l;
        ((FeedBottomVisionSearchEntrancePresenter) aCallableS415S0100000_28.l0).getClass();
        FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter = (FeedBottomVisionSearchEntrancePresenter) aCallableS415S0100000_28.l0;
        String str = "";
        if (!Intrinsics.areEqual(feedBottomVisionSearchEntrancePresenter.q, "")) {
            if (FeedBottomBarMobHelper.INSTANCE.shouldFixBottomBarMob(feedBottomVisionSearchEntrancePresenter.q)) {
                FragmentActivity fragmentActivityActivity = feedBottomVisionSearchEntrancePresenter.getQContext().activity();
                if ((fragmentActivityActivity instanceof FragmentActivity) && fragmentActivityActivity != null) {
                    ((C1700060uET) ViewModelProviders.of(fragmentActivityActivity).get(C1700060uET.class)).a.postValue(feedBottomVisionSearchEntrancePresenter.q);
                }
            }
            String str2 = feedBottomVisionSearchEntrancePresenter.h;
            if (str2 != null) {
                str = str2;
            }
            String str3 = feedBottomVisionSearchEntrancePresenter.q;
            Aweme awemeLJJIJLIJ = feedBottomVisionSearchEntrancePresenter.LJJIJLIJ();
            if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                aid = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            Aweme awemeLJJIJLIJ2 = feedBottomVisionSearchEntrancePresenter.LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                l = awemeLJJIJLIJ2.authorUserId;
            } else {
                l = null;
            }
            C1320800kMl.LIZJ(str, str3, aid, String.valueOf(l), null, new ALambdaS928S0100000_44(feedBottomVisionSearchEntrancePresenter, 126));
        }
        return null;
    }

    public static final Object call$15(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        FragmentActivity fragmentActivity;
        DetailPagePanelViewModel detailPagePanelViewModelLIZIZ;
        LiveData liveData;
        QLiveData<String> qLiveData;
        CommonYellowBarPresenter commonYellowBarPresenter = (CommonYellowBarPresenter) aCallableS415S0100000_28.l0;
        YellowBarUtil.LIZJ(true, commonYellowBarPresenter.h, commonYellowBarPresenter.j, commonYellowBarPresenter.LJJIJIL());
        String strLIZLLL = LeftBottomBarHelper.LIZLLL(((CommonYellowBarPresenter) aCallableS415S0100000_28.l0).LJJIJIIJIL());
        CommonYellowBarPresenter commonYellowBarPresenter2 = (CommonYellowBarPresenter) aCallableS415S0100000_28.l0;
        YellowBarUtil.LIZ(commonYellowBarPresenter2.i, commonYellowBarPresenter2.h, strLIZLLL);
        String nameValue = BottomBarName.TRENDING_PAGE.getNameValue();
        if (FeedBottomBarMobHelper.INSTANCE.shouldFixBottomBarMob(nameValue)) {
            C1700060uET c1700060uET = ((CommonYellowBarPresenter) aCallableS415S0100000_28.l0).l;
            if (c1700060uET != null && (qLiveData = c1700060uET.a) != null) {
                qLiveData.postValue(nameValue);
            }
            Context context = ((CommonYellowBarPresenter) aCallableS415S0100000_28.l0).getQContext().context();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (detailPagePanelViewModelLIZIZ = C1229410hzM.LIZIZ(fragmentActivity)) != null && (liveData = (LiveData) detailPagePanelViewModelLIZIZ.C.getValue()) != null) {
                liveData.postValue(nameValue);
            }
        }
        return null;
    }

    public static final Object call$5(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        int i;
        if (((C1315610kEO) aCallableS415S0100000_28.l0).LIZ == 1) {
            i = R.string.__res_0x7f116272;
        } else {
            i = R.string.__res_0x7f118b78;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String string = appContextManager.getApplicationContext().getString(i);
        if (((C1315610kEO) aCallableS415S0100000_28.l0).LIZIZ.getActivity() != null) {
            string = ((C1315610kEO) aCallableS415S0100000_28.l0).LIZIZ.getActivity().getString(i);
        }
        DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), string).show();
        FragmentActivity activity = ((C1315610kEO) aCallableS415S0100000_28.l0).LIZIZ.getActivity();
        int i2 = ((C1315610kEO) aCallableS415S0100000_28.l0).LIZ;
        C1315250kDo.LJIIL(activity);
        ((AbstractActivityC819310VyI) activity).X3(TimeLockFragmentFactory.LIZ(i2, true), false);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$10(Y.ACallableS415S0100000_28 r10) {
        /*
            java.lang.Object r3 = r10.l0
            com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter r3 = (com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter) r3
            r3.getClass()
            r1 = 0
            java.lang.Class<com.ss.android.ugc.aweme.commercialize.feed.IAdFeedSearchBarMobService> r0 = com.ss.android.ugc.aweme.commercialize.feed.IAdFeedSearchBarMobService.class
            java.lang.Object r2 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r1)
            if (r2 == 0) goto Lc5
            com.ss.android.ugc.aweme.commercialize.feed.IAdFeedSearchBarMobService r2 = (com.ss.android.ugc.aweme.commercialize.feed.IAdFeedSearchBarMobService) r2
        L12:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.LJJIJLIJ()
            r9 = 0
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L1d:
            X.19Qq r0 = r3.s
            java.lang.String r5 = ""
            if (r0 == 0) goto L29
            java.lang.String r0 = r0.getWordOfOneWord()
            if (r0 != 0) goto L2a
        L29:
            r0 = r5
        L2a:
            r2.LIZIZ(r1, r0)
            java.lang.Object r2 = r10.l0
            com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter r2 = (com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter) r2
            java.lang.String r0 = r2.B
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Laf
            com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper r1 = com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper.INSTANCE
            java.lang.String r0 = r2.B
            boolean r4 = r1.shouldFixBottomBarMob(r0)
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r2.getQContext()
            androidx.fragment.app.FragmentActivity r3 = r0.activity()
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 != 0) goto L4e
            r3 = r9
        L4e:
            java.lang.String r1 = r2.h
            java.lang.String r0 = "related_video_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb2
            if (r3 == 0) goto L6d
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r3)
            java.lang.Class<X.0uET> r0 = X.C1700060uET.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.0uET r0 = (X.C1700060uET) r0
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r1 = r0.a
            java.lang.String r0 = r2.B
            r1.postValue(r0)
        L6d:
            if (r4 == 0) goto L84
        L6f:
            com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel r0 = X.C1229410hzM.LIZIZ(r3)
            if (r0 == 0) goto L84
            kotlin.Lazy r0 = r0.C
            java.lang.Object r1 = r0.getValue()
            androidx.lifecycle.LiveData r1 = (androidx.lifecycle.LiveData) r1
            if (r1 == 0) goto L84
            java.lang.String r0 = r2.B
            r1.postValue(r0)
        L84:
            java.lang.String r0 = r2.h
            if (r0 == 0) goto L89
            r5 = r0
        L89:
            java.lang.String r6 = r2.B
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LJJIJLIJ()
            if (r0 == 0) goto L97
            java.lang.String r7 = r0.getAid()
            if (r7 != 0) goto L99
        L97:
            java.lang.String r7 = "-1"
        L99:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LJJIJLIJ()
            if (r0 == 0) goto Lb0
            java.lang.Long r0 = r0.authorUserId
        La1:
            java.lang.String r8 = java.lang.String.valueOf(r0)
            kotlin.jvm.internal.ALambdaS912S0100000_28 r10 = new kotlin.jvm.internal.ALambdaS912S0100000_28
            r0 = 129(0x81, float:1.81E-43)
            r10.<init>(r2, r0)
            X.C1320800kMl.LIZJ(r5, r6, r7, r8, r9, r10)
        Laf:
            return r9
        Lb0:
            r0 = r9
            goto La1
        Lb2:
            if (r4 == 0) goto L84
            X.0uET r0 = r2.H
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r1 = r0.a
            if (r1 == 0) goto L6f
            java.lang.String r0 = r2.B
            r1.postValue(r0)
            goto L6f
        Lc2:
            r1 = r9
            goto L1d
        Lc5:
            com.ss.android.ugc.aweme.commercialize.bottombar.AdFeedSearchBarMobServiceImpl r2 = com.ss.android.ugc.aweme.commercialize.bottombar.AdFeedSearchBarMobServiceImpl.LIZJ()
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS415S0100000_28.call$10(Y.ACallableS415S0100000_28):java.lang.Object");
    }

    public static final Object call$3(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        String aid;
        Aweme aweme;
        DisplayReminderManager displayReminderManager = AntiAddictionNoticeComponent.i;
        List chimeVideoList = (List) aCallableS415S0100000_28.l0;
        displayReminderManager.getClass();
        Intrinsics.checkNotNullParameter(chimeVideoList, "chimeVideoList");
        C1317560kHX c1317560kHX = (C1317560kHX) displayReminderManager.LJIJ.getValue();
        c1317560kHX.getClass();
        if (!chimeVideoList.isEmpty()) {
            c1317560kHX.LIZ();
            C1317540kHV c1317540kHVLIZJ = c1317560kHX.LIZ.LIZJ();
            if (c1317540kHVLIZJ != null) {
                C1317770kHs c1317770kHsLIZLLL = RemindIdentifierUtilsKt.LIZLLL(c1317540kHVLIZJ.LIZIZ(new Date()));
                C1317570kHY c1317570kHY = new C1317570kHY(c1317770kHsLIZLLL.LIZ, chimeVideoList);
                C1317600kHb c1317600kHb = c1317560kHX.LIZJ;
                c1317600kHb.getClass();
                c1317600kHb.LIZ();
                c1317600kHb.LJJIJIIJIL = c1317570kHY;
                Keva sRepo = C1317600kHb.LJJJJJ;
                Intrinsics.checkNotNullExpressionValue(sRepo, "sRepo");
                sRepo.storeString(c1317600kHb.LJJIIZ, GsonUtil.toJson(c1317570kHY));
                c1317560kHX.LJ = c1317570kHY;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("【整点报时提醒】更新视频缓存，aid=");
                ChimeVideoInfo chimeVideoInfo = (ChimeVideoInfo) CollectionsKt___CollectionsKt.firstOrNull(chimeVideoList);
                if (chimeVideoInfo != null && (aweme = chimeVideoInfo.video) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                sb.append(", 适用时间: ");
                sb.append(c1317770kHsLIZLLL.LIZ);
                C1316930kGW.LJ(StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$14(Y.ACallableS415S0100000_28 r13) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS415S0100000_28.call$14(Y.ACallableS415S0100000_28):java.lang.Object");
    }

    public static final Object call$1(ACallableS415S0100000_28 aCallableS415S0100000_28) {
        int size;
        String strLIZ;
        String strLIZ2;
        ArrayList arrayList;
        VideoControl videoControl;
        VideoControl videoControl2;
        AddictionMaskStructList addictionMaskStructListLIZIZ;
        AddictionMaskStructList addictionMaskStructListLIZIZ2;
        AddictionMaskStructList addictionMaskStructListLIZIZ3;
        AddictionMaskStructList addictionMaskStructListLIZIZ4;
        AddictionMaskStructList addictionMaskStructListLIZIZ5;
        AddictionMaskStructList addictionMaskStructListLIZIZ6;
        AddictionMaskStructList addictionMaskStructListLIZ;
        AddictionMaskStructList addictionMaskStructListLJ;
        AddictionMaskStructList addictionMaskStructListLIZLLL;
        AddictionMaskStructList addictionMaskStructListLIZJ;
        ((C1317940kI9) aCallableS415S0100000_28.l0).getClass();
        C1317600kHb.LJJJJIZL.getClass();
        C1317950kIA c1317950kIALIZJ = C1317630kHe.LIZJ();
        Lazy lazy = AddictionMaskFetchLimit.LIZIZ;
        int iLIZIZ = ((C969440bE3) lazy.getValue()).LIZIZ();
        int iLIZ = ((C969440bE3) lazy.getValue()).LIZ();
        if (c1317950kIALIZJ == null) {
            size = 0;
        } else {
            List listFlatten = CollectionsKt__IterablesKt.flatten(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new AddictionMaskStructList[]{c1317950kIALIZJ.LIZJ(), c1317950kIALIZJ.LIZLLL(), c1317950kIALIZJ.LJ(), c1317950kIALIZJ.LIZ(), c1317950kIALIZJ.LIZIZ()}));
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFlatten, 10));
            Iterator it = listFlatten.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C1318000kIF) it.next()).LIZ());
            }
            size = CollectionsKt___CollectionsKt.toSet(arrayList2).size();
        }
        if (size > ((C969440bE3) AddictionMaskFetchLimit.LIZIZ.getValue()).LIZIZ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("collectAwemeList with random seed: ");
            sb.append(jCurrentTimeMillis);
            sb.append(", max=");
            sb.append(iLIZIZ);
            sb.append(", countPerType=");
            sb.append(iLIZ);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            Random Random = RandomKt.Random(jCurrentTimeMillis);
            if (c1317950kIALIZJ != null && (addictionMaskStructListLIZJ = c1317950kIALIZJ.LIZJ()) != null) {
                addictionMaskStructListLIZIZ = C1317940kI9.LIZIZ(addictionMaskStructListLIZJ, iLIZ, Random);
            } else {
                addictionMaskStructListLIZIZ = null;
            }
            if (c1317950kIALIZJ != null && (addictionMaskStructListLIZLLL = c1317950kIALIZJ.LIZLLL()) != null) {
                addictionMaskStructListLIZIZ2 = C1317940kI9.LIZIZ(addictionMaskStructListLIZLLL, iLIZ, Random);
            } else {
                addictionMaskStructListLIZIZ2 = null;
            }
            if (c1317950kIALIZJ != null && (addictionMaskStructListLJ = c1317950kIALIZJ.LJ()) != null) {
                addictionMaskStructListLIZIZ3 = C1317940kI9.LIZIZ(addictionMaskStructListLJ, iLIZ, Random);
            } else {
                addictionMaskStructListLIZIZ3 = null;
            }
            if (c1317950kIALIZJ != null && (addictionMaskStructListLIZ = c1317950kIALIZJ.LIZ()) != null) {
                addictionMaskStructListLIZIZ4 = C1317940kI9.LIZIZ(addictionMaskStructListLIZ, iLIZ, Random);
            } else {
                addictionMaskStructListLIZIZ4 = null;
            }
            if (c1317950kIALIZJ != null && (addictionMaskStructListLIZIZ6 = c1317950kIALIZJ.LIZIZ()) != null) {
                addictionMaskStructListLIZIZ5 = C1317940kI9.LIZIZ(addictionMaskStructListLIZIZ6, iLIZ, Random);
            } else {
                addictionMaskStructListLIZIZ5 = null;
            }
            c1317950kIALIZJ = new C1317950kIA(addictionMaskStructListLIZIZ, addictionMaskStructListLIZIZ2, addictionMaskStructListLIZIZ3, addictionMaskStructListLIZIZ4, addictionMaskStructListLIZIZ5);
        }
        List[] listArr = new List[3];
        ((C1317940kI9) aCallableS415S0100000_28.l0).getClass();
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
        String[] strArr = new String[2];
        C1314450kCW c1314450kCWLIZIZ = c1317600kHb.LIZIZ();
        if (c1314450kCWLIZIZ != null) {
            strLIZ = c1314450kCWLIZIZ.LIZ();
        } else {
            strLIZ = null;
        }
        strArr[0] = strLIZ;
        C1314450kCW c1314450kCWLIZJ = c1317600kHb.LIZJ();
        if (c1314450kCWLIZJ != null) {
            strLIZ2 = c1314450kCWLIZJ.LIZ();
        } else {
            strLIZ2 = null;
        }
        strArr[1] = strLIZ2;
        listArr[0] = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) strArr);
        ((C1317940kI9) aCallableS415S0100000_28.l0).getClass();
        C1317600kHb.LJJJJIZL.getClass();
        AddictionMaskStructList addictionMaskStructListLIZ2 = C1317630kHe.LIZ();
        ArrayList arrayList3 = new ArrayList();
        Iterator<C1318000kIF> it2 = addictionMaskStructListLIZ2.iterator();
        while (it2.hasNext()) {
            String strLIZ3 = it2.next().LIZ();
            if (strLIZ3 != null) {
                arrayList3.add(strLIZ3);
            }
        }
        listArr[1] = arrayList3;
        if (c1317950kIALIZJ != null) {
            ((C1317940kI9) aCallableS415S0100000_28.l0).getClass();
            List listFlatten2 = CollectionsKt__IterablesKt.flatten(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new AddictionMaskStructList[]{c1317950kIALIZJ.LIZJ(), c1317950kIALIZJ.LIZLLL(), c1317950kIALIZJ.LIZ(), c1317950kIALIZJ.LIZIZ(), c1317950kIALIZJ.LJ()}));
            arrayList = new ArrayList();
            Iterator it3 = listFlatten2.iterator();
            while (it3.hasNext()) {
                String strLIZ4 = ((C1318000kIF) it3.next()).LIZ();
                if (strLIZ4 != null) {
                    arrayList.add(strLIZ4);
                }
            }
        } else {
            arrayList = null;
        }
        listArr[2] = arrayList;
        Set set = CollectionsKt___CollectionsKt.toSet(CollectionsKt__IterablesKt.flatten(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) listArr)));
        if (!set.isEmpty()) {
            try {
                List<Aweme> listLIZ = C0G0D.LIZ(DetailFeedServiceImpl.LIZ().queryBatchAweme(CollectionsKt___CollectionsKt.joinToString$default(set, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null), null, "anti_addiction_aweme", null).getItems());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (listLIZ != null) {
                    for (Aweme aweme : listLIZ) {
                        if (aweme != null && (videoControl2 = aweme.getVideoControl()) != null) {
                            videoControl2.showProgressBar = 0;
                        }
                        if (aweme != null && (videoControl = aweme.getVideoControl()) != null) {
                            videoControl.draftProgressBar = 0;
                        }
                        String aid = aweme.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        linkedHashMap.put(aid, aweme);
                    }
                }
                if (c1317950kIALIZJ != null) {
                    C1317910kI6.LIZ();
                    C1317910kI6.LIZIZ = new C1317980kID(c1317950kIALIZJ, linkedHashMap);
                    C1317630kHe c1317630kHe = C1317600kHb.LJJJJIZL;
                    C1317980kID c1317980kID = C1317910kI6.LIZIZ;
                    c1317630kHe.getClass();
                    Keva keva = C1317600kHb.LJJJJJ;
                    Intrinsics.checkNotNullExpressionValue(keva, "access$getSRepo$cp(...)");
                    if (c1317980kID == null) {
                        keva.erase("key_server_valid_aweme_cache");
                    } else {
                        keva.storeString("key_server_valid_aweme_cache", GsonUtil.toJson(c1317980kID));
                    }
                }
                ((C1317940kI9) aCallableS415S0100000_28.l0).LIZ.LIZIZ(linkedHashMap);
                return listLIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.uti.AwemeCachesUpdateHelper$preload$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                ((C1317940kI9) aCallableS415S0100000_28.l0).LIZIZ = null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$27(Y.ACallableS415S0100000_28 r22) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS415S0100000_28.call$27(Y.ACallableS415S0100000_28):java.lang.Object");
    }

    public ACallableS415S0100000_28(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACallableS415S0100000_28(C1338870kpu c1338870kpu, int i) {
        this.$t = i;
        if (18 - i != 0) {
            this.l0 = c1338870kpu;
        } else {
            this.l0 = c1338870kpu;
        }
    }

    public ACallableS415S0100000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
