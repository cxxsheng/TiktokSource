package X;

import X.InterfaceC1659530tB6;
import Y.ACallableS17S1100000_27;
import Y.AObjectS144S0100000_4;
import Y.AObjectS501S0100000_21;
import Y.AObjectS512S0100000_33;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchGuessSmartPrefetchHelper;
import com.ss.android.ugc.aweme.experiment.CommentPreloadOptAB;
import com.ss.android.ugc.aweme.feed.helper.CommentPreloadHelper;
import com.ss.android.ugc.aweme.feed.helper.ProfilePreloadHelper;
import com.ss.android.ugc.aweme.feed.helper.RelatedVideoSmartPreloadHelper;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchVideoPhData;
import com.ss.android.ugc.aweme.feed.model.search.SearchVideoPhWord;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideMobEvent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.fps.DropFrameForceCollectSettings;
import com.ss.android.ugc.aweme.fps.DropFrameSettings;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGsSmartPrefetch;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.smart.task.ISearchSmartTaskService;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartCallback;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartInData;
import com.ss.android.ugc.aweme.search.smart.task.SearchSmartOutData;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.ugc.aweme.SuggestOneWord;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWords;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tSG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670170tSG {
    public static boolean LJ(Aweme aweme) {
        if (CommonAdDataBaseUtils.LJJJ(aweme) && !CommonAdDataBaseUtils.LJJJI(aweme) && !CommonAdDataBaseUtils.LJLJJL(aweme)) {
            return true;
        }
        return false;
    }

    public static void LJIIIIZZ(Fragment fragment) {
        if (fragment.getActivity() != null) {
            ((C2052407uB) ViewModelProviders.of(fragment.getActivity()).get(C2052407uB.class)).a.postValue(Boolean.TRUE);
        }
    }

    public static boolean LJIIZILJ(String str) {
        if (!"prop_page".equals(str) && !"single_song".equals(str) && !"mv_page".equals(str)) {
            return false;
        }
        return true;
    }

    public static void LJIIL(VideoItemParams videoItemParams) {
        if (videoItemParams != null && CommentPreloadOptAB.LIZLLL) {
            boolean z = CommentPreloadHelper.LIZ;
            if (CommentPreloadHelper.LIZ && CommentPreloadHelper.LJIILLIIL < CommentPreloadHelper.LJIIZILJ) {
                Object obj = ((LinkedHashMap) CommentPreloadHelper.LJIIL).get(videoItemParams.getAweme().getAid());
                Boolean bool = Boolean.FALSE;
                if (Intrinsics.areEqual(obj, bool)) {
                    Arrays.fill(CommentPreloadHelper.LJIILJJIL, bool);
                    CommentPreloadHelper.LJIILLIIL++;
                    CommentPreloadHelper.LJIIJJI = 2;
                    QmiHandler.removeCallbacks2(CommentPreloadHelper.LIZLLL(), CommentPreloadHelper.LJ());
                    QmiHandler.removeCallbacks2(CommentPreloadHelper.LIZLLL(), CommentPreloadHelper.LIZJ());
                    CommentPreloadHelper.LIZLLL().post(CommentPreloadHelper.LJ());
                }
            }
        }
    }

    public static void LJIILIIL(FeedPlayProgressParam feedPlayProgressParam) {
        if (feedPlayProgressParam != null && CommentPreloadOptAB.LIZLLL) {
            boolean z = CommentPreloadHelper.LIZ;
            if (CommentPreloadHelper.LIZ && CommentPreloadHelper.LJIILL && CommentPreloadHelper.LJIILLIIL < CommentPreloadHelper.LJIIZILJ) {
                Object obj = ((LinkedHashMap) CommentPreloadHelper.LJIIL).get(feedPlayProgressParam.LIZJ());
                Boolean bool = Boolean.FALSE;
                if (Intrinsics.areEqual(obj, bool)) {
                    int iLJFF = (int) feedPlayProgressParam.LJFF();
                    int i = CommentPreloadHelper.LJIILIIL;
                    int i2 = iLJFF / i;
                    if (1 <= i2 && i2 < i) {
                        Boolean[] boolArr = CommentPreloadHelper.LJIILJJIL;
                        if (Intrinsics.areEqual(ArraysKt___ArraysKt.getOrNull(boolArr, i2), bool)) {
                            boolArr[i2] = Boolean.TRUE;
                            CommentPreloadHelper.LJIILLIIL++;
                            CommentPreloadHelper.LJIIJJI = 1;
                            QmiHandler.removeCallbacks2(CommentPreloadHelper.LIZLLL(), CommentPreloadHelper.LIZJ());
                            QmiHandler.removeCallbacks2(CommentPreloadHelper.LIZLLL(), CommentPreloadHelper.LJ());
                            CommentPreloadHelper.LIZLLL().post(CommentPreloadHelper.LJ());
                        }
                    }
                }
            }
        }
    }

    public static boolean LIZLLL(VideoItemParams videoItemParams) {
        boolean z;
        boolean z2;
        if (TextUtils.equals(videoItemParams.getEventType(), "homepage_fresh") && C1007540cDV.LIZ().LIZ) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZIZ = C1007540cDV.LIZ().LIZIZ(videoItemParams.LJJ().getEventType());
        boolean zLJIJJLI = C21621719cq.LJIJJLI(videoItemParams.LJJJIL());
        boolean z3 = videoItemParams.isPoiExclusiveViewHolder;
        if (videoItemParams.LJJ() != null && videoItemParams.LJJ().getIsInMentionFeed()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = videoItemParams.isRevoicableDislike;
        boolean zLIZIZ2 = C1007540cDV.LIZ().LIZIZ(TabLandGuideMobEvent.CleanMode.getValue());
        if (!z && !zLIZIZ && !zLJIJJLI && !z3 && !z2 && !z4 && !zLIZIZ2) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCleanModeEnable: ");
        sb.append(z);
        sb.append(", ");
        sb.append(zLIZIZ);
        sb.append(", ");
        sb.append(zLJIJJLI);
        sb.append(", ");
        sb.append(z3);
        sb.append(", ");
        sb.append(z2);
        sb.append(", ");
        sb.append(z4);
        sb.append(", ");
        sb.append(zLIZIZ2);
        CrashlyticsWrapper.log(4, "enter_clean_mode_tag", StringBuilderCache.release(sb));
        return true;
    }

    public static void LIZIZ(FeedItemFragmentVM feedItemFragmentVM, Runnable runnable) {
        feedItemFragmentVM.T1.postValue(Boolean.FALSE);
        runnable.run();
    }

    public static void LJJIFFI(final Aweme aweme, final FeedItemList feedItemList) {
        SafetyControlManager.LIZ.getClass();
        if (feedItemList != null) {
            SafetyControlManager.LJIILIIL(aweme, "offline_mode_timer", feedItemList, false, new InterfaceC20032613Jp() { // from class: com.ss.android.ugc.aweme.feed.helper.SafetyControlManager$videoPlaySafetyCheck$2
                public final /* synthetic */ InterfaceC1659530tB6 LIZ = null;
                public final /* synthetic */ String LIZIZ = "offline_mode_timer";

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
                @Override // X.InterfaceC20032613Jp
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(java.util.ArrayList<java.lang.String> r13, X.C08E3 r14) {
                    /*
                        Method dump skipped, instructions count: 251
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.helper.SafetyControlManager$videoPlaySafetyCheck$2.LIZ(java.util.ArrayList, X.08E3):void");
                }
            });
        }
    }

    public static void LJFF(final Aweme aweme, final String str) {
        if (C1670260tSP.LIZIZ.LJI(aweme, false)) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            Function0 function0 = new Function0() { // from class: X.0tSM
                public final /* synthetic */ boolean c = false;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    C1670260tSP.LIZIZ.LJFF(aweme, str, this.c);
                    return null;
                }
            };
            c978530bSi.getClass();
            C978530bSi.LIZJ(function0);
            return;
        }
        C978530bSi c978530bSi2 = C978530bSi.LIZ;
        Function0 function02 = new Function0() { // from class: X.0tSN
            public final /* synthetic */ boolean a = false;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z = this.a;
                Aweme aweme2 = aweme;
                if (z) {
                    C1670260tSP.LIZIZ.LIZLLL(aweme2);
                    return null;
                }
                return null;
            }
        };
        c978530bSi2.getClass();
        C978530bSi.LIZJ(function02);
    }

    public static void LJIIJ(Aweme aweme, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadApi ");
        sb.append(aweme.getAid());
        StringBuilderCache.release(sb);
        if (aweme.getPreload() == null) {
            return;
        }
        Task.callInBackground(new ACallableS17S1100000_27(aweme, str, 7));
    }

    public static boolean LJIJ(Fragment fragment, Aweme aweme) {
        if (fragment.getActivity() != null) {
            C20168413p1 c20168413p1 = (C20168413p1) ViewModelProviders.of(fragment.getActivity()).get(C20168413p1.class);
            if (C405210Fnw.LIZIZ(aweme)) {
                c20168413p1.Zk1(aweme, true);
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIJI(Fragment fragment, Aweme aweme) {
        String aid;
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return false;
        }
        C1670270tSQ c1670270tSQ = (C1670270tSQ) ViewModelProviders.of(activity).get(C1670270tSQ.class);
        String str = "";
        if (aweme == null) {
            c1670270tSQ.getClass();
        } else if (C1670270tSQ.bl1(aweme, c1670270tSQ.f)) {
            Map<String, Boolean> map = c1670270tSQ.b;
            String aid2 = aweme.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            if (Intrinsics.areEqual(((LinkedHashMap) map).get(aid2), Boolean.FALSE) && PoiServiceImpl.LLJJJJLIIL().LLILLL(aweme)) {
                c1670270tSQ.dl1(aweme, null, Boolean.TRUE);
                if (aweme == null) {
                    return false;
                }
                Map<String, C1654470t2w> map2 = c1670270tSQ.d;
                String aid3 = aweme.getAid();
                if (aid3 != null) {
                    str = aid3;
                }
                C1654470t2w c1654470t2w = (C1654470t2w) ((LinkedHashMap) map2).get(str);
                if (c1654470t2w == null) {
                    return false;
                }
                return c1654470t2w.LIZ;
            }
        }
        c1670270tSQ.getClass();
        if (C1670270tSQ.cl1(aweme) || C1670270tSQ.bl1(aweme, c1670270tSQ.f)) {
            Map<String, Boolean> map3 = c1670270tSQ.b;
            if (aweme != null && (aid = aweme.getAid()) != null) {
                str = aid;
            }
            if (Intrinsics.areEqual(((LinkedHashMap) map3).get(str), Boolean.FALSE)) {
                c1670270tSQ.al1(aweme, true);
                return true;
            }
        }
        return false;
    }

    public static void LJIIJJI(final Aweme aweme, FeedParam feedParam) {
        JSONObject jSONObject;
        int iIntValue;
        boolean z;
        if (aweme.getVideo() != null && feedParam != null) {
            if (C1975507hm.LIZ()) {
                String eventType = feedParam.getEventType();
                ProfilePreloadHelper profilePreloadHelper = ProfilePreloadHelper.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAwemeRender(): eventType:");
                sb.append(eventType);
                sb.append(" aid=");
                sb.append(aweme.getAid());
                StringBuilderCache.release(sb);
                if (Intrinsics.areEqual("homepage_hot", eventType)) {
                    ProfilePreloadHelper.LJIIIZ = eventType;
                    if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                        ProfilePreloadHelper.LJIIIIZZ.post(new Runnable() { // from class: X.0tSK
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ProfilePreloadHelper.LIZ(aweme);
                            }
                        });
                    } else {
                        ProfilePreloadHelper.LIZ(aweme);
                    }
                }
            }
            if (CommentPreloadOptAB.LIZLLL) {
                final String eventType2 = feedParam.getEventType();
                final int videoType = feedParam.getVideoType();
                boolean z2 = CommentPreloadHelper.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onAwemeRender(): aid=");
                sb2.append(aweme.getAid());
                sb2.append(", eventType=");
                sb2.append(eventType2);
                sb2.append(", videoType=");
                sb2.append(videoType);
                StringBuilderCache.release(sb2);
                if (eventType2 != null && CommentPreloadHelper.LJI(eventType2)) {
                    CommentService.LIZ.getClass();
                    if (!CommentServiceImpl.LLLL().getExperimentService().LIZ() && !CommentServiceImpl.LLLL().LJJJI(AppMonitor.INSTANCE.getCurrentActivity(), aweme, eventType2)) {
                        Integer num = aweme.duration;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (iIntValue > C1070590drC.LIZ) {
                            z = true;
                        } else {
                            z = false;
                        }
                        CommentPreloadHelper.LJIILL = z;
                        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                            CommentPreloadHelper.LIZLLL().post(new Runnable() { // from class: X.0drF
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    CommentPreloadHelper.LIZ(eventType2, aweme, videoType);
                                }
                            });
                        } else {
                            CommentPreloadHelper.LIZ(eventType2, aweme, videoType);
                        }
                    }
                }
            }
            if (C1975307hk.LIZ()) {
                AObjectS144S0100000_4 aObjectS144S0100000_4 = RelatedVideoSmartPreloadHelper.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onAwemeRender(): aid=");
                sb3.append(aweme.getAid());
                StringBuilderCache.release(sb3);
                RelatedVideoSmartPreloadHelper.LJI = feedParam;
                if (ArraysKt___ArraysKt.contains(C1975307hk.LIZ.LIZJ(), feedParam.getEventType())) {
                    if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                        RelatedVideoSmartPreloadHelper.LJFF.post(new Runnable() { // from class: X.0tSL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                RelatedVideoSmartPreloadHelper.LIZ(aweme);
                            }
                        });
                    } else {
                        RelatedVideoSmartPreloadHelper.LIZ(aweme);
                    }
                }
            }
            if (((Number) SearchGsSmartPrefetch.LIZ.getValue()).intValue() == 1 && C1IUN.LIZJ.LLLLLZIL() != null && Intrinsics.areEqual("homepage_hot", feedParam.getEventType())) {
                int i = SearchGuessSmartPrefetchHelper.LIZJ + 1;
                SearchGuessSmartPrefetchHelper.LIZJ = i;
                if (i > 3 && feedParam.getEventType() != null) {
                    final String enterFrom = feedParam.getEnterFrom();
                    if (enterFrom == null) {
                        enterFrom = feedParam.getEventType();
                    }
                    Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", enterFrom), TuplesKt.to("event_type", feedParam.getEventType()));
                    Intrinsics.checkNotNull(enterFrom);
                    final String eventType3 = feedParam.getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType3, "getEventType(...)");
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    if (mapMapOf != null) {
                        jSONObject = FormatExtensionKtKt.toJSONObject(mapMapOf);
                    } else {
                        jSONObject = null;
                    }
                    System.currentTimeMillis();
                    ((ISearchSmartTaskService) SearchGuessSmartPrefetchHelper.LIZLLL.getValue()).runTask(new SearchSmartInData("guess_search", "gs_smart_prefetch", "pull_search_predict", jSONObject, 0.0f, false, null, null, null, 464, null), new SearchSmartCallback() { // from class: X.0gwO
                        @Override // com.ss.android.ugc.aweme.search.smart.task.SearchSmartCallback
                        public final void onResult(SearchSmartOutData searchSmartOutData) throws JSONException {
                            String str;
                            String authorUid;
                            String word;
                            String aid;
                            List<SuggestWord> list;
                            String wordId;
                            String imprId;
                            SearchVideoPhData searchVideoPhData;
                            Intrinsics.checkNotNullParameter(searchSmartOutData, "searchSmartOutData");
                            JSONObject resultData = searchSmartOutData.getResultData();
                            if (searchSmartOutData.getSuccess() && resultData != null) {
                                Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(resultData.get("predict").toString());
                                if (doubleOrNull != null) {
                                    Aweme aweme2 = aweme;
                                    String str2 = enterFrom;
                                    String str3 = eventType3;
                                    if (doubleOrNull.doubleValue() > 0.5d) {
                                        SearchGuessSmartPrefetchHelper searchGuessSmartPrefetchHelper = SearchGuessSmartPrefetchHelper.LIZ;
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                                        if (aweme2 == null) {
                                            str = "";
                                            authorUid = "";
                                            word = "";
                                        } else {
                                            if (Intrinsics.areEqual(str3, "homepage_square")) {
                                                aid = "";
                                                authorUid = "";
                                            } else {
                                                aid = aweme2.getAid();
                                                if (aid == null) {
                                                    aid = "";
                                                }
                                                authorUid = aweme2.getAuthorUid();
                                                if (authorUid == null) {
                                                    authorUid = "";
                                                }
                                            }
                                            SuggestWords suggestWords = aweme2.getSuggestWords();
                                            if (suggestWords != null) {
                                                list = suggestWords.suggestWords;
                                            } else {
                                                list = null;
                                            }
                                            if (CollectionUtils.isEmpty(list) || list == null) {
                                                word = "";
                                                wordId = "";
                                                imprId = "";
                                            } else {
                                                word = "";
                                                wordId = "";
                                                imprId = "";
                                                for (SuggestWord suggestWord : list) {
                                                    if (Intrinsics.areEqual("detail_inbox_rex", suggestWord.scene)) {
                                                        String str4 = suggestWord.hintText;
                                                        List<SuggestOneWord> list2 = suggestWord.words;
                                                        if (!CollectionUtils.isEmpty(list2) && list2 != null) {
                                                            for (SuggestOneWord suggestOneWord : list2) {
                                                                if (!TextUtils.isEmpty(suggestOneWord.word)) {
                                                                    word = str4 + suggestOneWord.word;
                                                                    wordId = suggestOneWord.wordId;
                                                                    imprId = aweme2.getRequestId();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (TextUtils.isEmpty(word) && (searchVideoPhData = aweme2.getSearchVideoPhData()) != null && !CollectionUtils.isEmpty(searchVideoPhData.getWords())) {
                                                List<SearchVideoPhWord> words = searchVideoPhData.getWords();
                                                Intrinsics.checkNotNull(words);
                                                if (!StringUtils.isEmpty(words.get(0).getWord())) {
                                                    List<SearchVideoPhWord> words2 = searchVideoPhData.getWords();
                                                    Intrinsics.checkNotNull(words2);
                                                    word = words2.get(0).getWord();
                                                    List<SearchVideoPhWord> words3 = searchVideoPhData.getWords();
                                                    Intrinsics.checkNotNull(words3);
                                                    wordId = words3.get(0).getWordId();
                                                    imprId = searchVideoPhData.getImprId();
                                                }
                                            }
                                            try {
                                                JSONObject jSONObject2 = new JSONObject();
                                                jSONObject2.put("word", word);
                                                jSONObject2.put("word_id", wordId);
                                                jSONObject2.put("word_log_id", imprId);
                                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                                            } catch (JSONException e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.pre.pre3.sea212", "gpre3seaenpar", "org/json/JSONException", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            }
                                            str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = aid;
                                        }
                                        C1179030gg6 c1179030gg6NewBuilder = SearchEnterParam.Companion.newBuilder();
                                        c1179030gg6NewBuilder.LJZL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                        c1179030gg6NewBuilder.LIZIZ = str2;
                                        c1179030gg6NewBuilder.LJ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                        c1179030gg6NewBuilder.LJIIJ = authorUid;
                                        c1179030gg6NewBuilder.LJJI = word;
                                        c1179030gg6NewBuilder.LJJIFFI = str;
                                        SearchEnterParam enterParam = c1179030gg6NewBuilder.LJ();
                                        NextLiveData<C1167880gO7> nextLiveData = SearchAdvanceNetRequestPresenter.LIZ;
                                        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                                        String aid2 = null;
                                        SearchAdvanceNetRequestPresenter.LIZ.postValue(null);
                                        if (SearchAdvanceNetRequestPresenter.LJ(enterParam, null, true, "feed_smart")) {
                                            SearchGuessSmartPrefetchHelper searchGuessSmartPrefetchHelper2 = SearchGuessSmartPrefetchHelper.LIZ;
                                            if (aweme2 != null) {
                                                aid2 = aweme2.getAid();
                                            }
                                            SearchGuessSmartPrefetchHelper.LIZIZ = aid2;
                                        }
                                    }
                                }
                                SearchGuessSmartPrefetchHelper searchGuessSmartPrefetchHelper3 = SearchGuessSmartPrefetchHelper.LIZ;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("searchSmartOutData.success ");
                                sb4.append(searchSmartOutData);
                                sb4.append(" && result ");
                                sb4.append(resultData);
                                StringBuilderCache.release(sb4);
                                return;
                            }
                            SearchGuessSmartPrefetchHelper searchGuessSmartPrefetchHelper4 = SearchGuessSmartPrefetchHelper.LIZ;
                        }
                    });
                }
            }
        }
    }

    public static void LJIL(Aweme aweme, String str) {
        int i;
        int i2;
        int i3;
        Integer numValueOf;
        int i4 = C20058113Tk.LIZLLL;
        if (aweme != null) {
            if (!C1289590jYQ.LJ && !TextUtils.equals(aweme.getAid(), C1289590jYQ.LJIIIIZZ)) {
                C1289590jYQ.LJIIIIZZ = aweme.getAid();
                C1289590jYQ.LJFF = true;
                C20302414Pj.LIZ("video_play");
                ThreadUtils.LIZJ(C1289590jYQ.LIZLLL(), C1289590jYQ.LJII);
                if (C667602cJ.LIZ() && C1289130jXg.LIZ().LIZIZ() && C1289130jXg.LIZ().LIZ() <= i4) {
                    C2377771Hvo.LIZ("video_play", C1289130jXg.LIZ().LJ(), 1, C1289130jXg.LIZ().LJI(), C1289130jXg.LIZ().LJII(), C1289130jXg.LIZ().LJIIIIZZ(), C1289130jXg.LIZ().LJIIIZ(), C1289130jXg.LIZ().LIZJ(), C1289130jXg.LIZ().LIZLLL(), C1289130jXg.LIZ().LJFF());
                }
                if (C1289590jYQ.LIZIZ == -1) {
                    C962130b2G c962130b2GLJ = C1289520jYJ.LIZ.LIZ().LJ();
                    if (c962130b2GLJ != null) {
                        numValueOf = Integer.valueOf(c962130b2GLJ.LJ());
                    } else {
                        numValueOf = null;
                    }
                    C1289590jYQ.LIZIZ = C0G0D.LJI(numValueOf);
                }
                if (C1289590jYQ.LIZLLL == -1) {
                    C1289590jYQ.LIZLLL = Random.Default.nextInt(1, 10);
                }
                if (DropFrameForceCollectSettings.LIZ("video_play") || (i4 >= (i2 = C1289590jYQ.LIZLLL) && (i3 = C1289590jYQ.LIZIZ) > 0 && (i4 - i2) % i3 == 0)) {
                    Lazy lazy = DropFrameSettings.LIZ;
                    C1289590jYQ.LIZJ = i4;
                    C1289590jYQ.LJ = true;
                    FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.LIZ("video_play");
                    String strLJIIJJI = SessionManager.LJJIIZ.LJIIJJI(C1289590jYQ.LJIIIIZZ);
                    fpsMonitorLIZ.putExtra("launch_vv", Integer.valueOf(i4));
                    fpsMonitorLIZ.putExtra("current_video", C1289590jYQ.LJFF(aweme));
                    fpsMonitorLIZ.putExtra("video_scene", str);
                    fpsMonitorLIZ.LIZ(strLJIIJJI, "play_sess");
                    C1289510jYI.LIZLLL(aweme, "video_play");
                    String strLJ = C1289590jYQ.LJ(aweme);
                    if (!TextUtils.isEmpty(strLJ)) {
                        fpsMonitorLIZ.putExtra("current_sub_type", strLJ);
                    }
                    if (C21629519e6.LJJLI(aweme)) {
                        fpsMonitorLIZ.LIZ("story", "business_scene");
                    }
                    if (C21629519e6.LJJJLZIJ(aweme)) {
                        i = 1;
                        fpsMonitorLIZ.LIZ(1, "is_story");
                    } else {
                        i = 1;
                    }
                    if (C21629519e6.LJJL(aweme)) {
                        fpsMonitorLIZ.LIZ(Integer.valueOf(i), "is_24_story");
                    }
                    fpsMonitorLIZ.LJI(C1289590jYQ.LJIILIIL.LJ());
                    fpsMonitorLIZ.start();
                    ThreadUtils.LIZJ(C1289590jYQ.LIZLLL(), C1289590jYQ.LJI);
                    return;
                }
                Lazy lazy2 = DropFrameSettings.LIZ;
                return;
            }
            return;
        }
        int i5 = C1289590jYQ.LIZIZ;
    }

    public static boolean LIZJ(Activity activity, String str, boolean z) {
        if (!z && activity != null && C1665200tKF.LIZIZ(activity) && TextUtils.equals(str, C0Y1L.LIZIZ().LIZIZ)) {
            return true;
        }
        return false;
    }

    public static void LJIIIZ(C1318760kJT c1318760kJT, FeedItemFragmentVM feedItemFragmentVM, int i) {
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Integer.valueOf(i), "pausePlayAnimation");
            C978530bSi c978530bSi = C978530bSi.LIZ;
            AObjectS512S0100000_33 aObjectS512S0100000_33 = new AObjectS512S0100000_33(feedItemFragmentVM, 11);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aObjectS512S0100000_33);
        }
    }

    public static void LJIILJJIL(Fragment fragment, Aweme aweme, Boolean bool) {
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        ((C1670270tSQ) ViewModelProviders.of(activity).get(C1670270tSQ.class)).al1(aweme, bool.booleanValue());
    }

    public static void LJII(int i, Fragment fragment, String str) {
        if (fragment.getActivity() != null) {
            ((C2052307uA) ViewModelProviders.of(fragment.getActivity()).get(C2052307uA.class)).a.postValue(Boolean.TRUE);
        }
        if (fragment.getActivity() != null && i == 0 && TextUtils.equals(str, "homepage_follow")) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            AObjectS501S0100000_21 aObjectS501S0100000_21 = new AObjectS501S0100000_21(fragment, 3);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aObjectS501S0100000_21);
        }
    }

    public static void LJIJJ(FeedItemFragmentVM feedItemFragmentVM, VideoItemParams videoItemParams, int i) {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "douplus_pull_new_toast_introduce_icon_flip", 31744, false);
        C1318760kJT c1318760kJT = videoItemParams.mDataCenter;
        if (c1318760kJT != null && booleanValue) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        feedItemFragmentVM.f10063O.postValue(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                feedItemFragmentVM.N.postValue(Boolean.TRUE);
                return;
            }
            Boolean bool = Boolean.TRUE;
            c1318760kJT.bl1(bool, "video_show_dou_plus_guid_animation_for_new_user");
            feedItemFragmentVM.L.postValue(bool);
            feedItemFragmentVM.M.postValue(Boolean.valueOf(videoItemParams.isDouPlusForFollow));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0227  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJ(final com.ss.android.ugc.aweme.feed.model.VideoItemParams r27, android.content.Context r28, com.ss.android.ugc.aweme.feed.widget.CoverImageView r29) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1670170tSG.LJJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, android.content.Context, com.ss.android.ugc.aweme.feed.widget.CoverImageView):void");
    }

    public static void LJI(int i, boolean z, boolean z2, FeedItemFragmentVM feedItemFragmentVM) {
        if (i == 1 && !z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPlayAnimation->VideoViewHolder#isCleanMode open = ");
            sb.append(z2);
            CrashlyticsWrapper.log(3, "enter_clean_mode_tag", StringBuilderCache.release(sb));
            feedItemFragmentVM.L1.setValue(Boolean.TRUE);
        }
    }

    public static void LJIILLIIL(final boolean z, View view, Context context, final FeedItemFragmentVM feedItemFragmentVM) {
        int i;
        float f;
        if (z) {
            i = -UIUtils.getScreenWidth(context);
            f = 0.0f;
        } else {
            i = 0;
            f = 1.0f;
        }
        view.animate().alpha(f).translationX(i).setDuration(300L).setListener(new Animator.AnimatorListener() { // from class: X.0lHC
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                feedItemFragmentVM.G2.setValue(Boolean.valueOf(z));
            }
        }).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r5, androidx.fragment.app.Fragment r6, boolean r7, android.app.Activity r8, java.lang.String r9) {
        /*
            r3 = 0
            if (r6 == 0) goto Lea
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            if (r0 == 0) goto Lea
            com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService r1 = com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService.INSTANCE
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r2 = r1.getPinchViewModel(r0, r9)
            com.ss.android.ugc.aweme.familiar.feed.api.IPIPService r1 = r1.getPIPService()
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            boolean r0 = r1.isInPIPMode(r0)
            r1 = 1
            if (r0 != 0) goto L34
            com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl.LIZIZ()
            boolean r0 = r0.LJIIL()
            if (r0 != 0) goto L34
            if (r2 == 0) goto L35
            boolean r0 = r2.HU0()
            if (r0 == 0) goto L35
        L34:
            return r1
        L35:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            boolean r0 = r0.isAppBackground()
            if (r0 == 0) goto L54
            boolean r0 = com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig.LIZIZ()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService r0 = com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl.LJFF()
            boolean r0 = r0.LIZJ()
            if (r0 != 0) goto L53
            boolean r0 = X.C1671290tU4.LJIIJJI()
            if (r0 == 0) goto L54
        L53:
            return r1
        L54:
            if (r2 == 0) goto L5d
            boolean r0 = r2.Zj()
            if (r0 == 0) goto L5d
            return r1
        L5d:
            X.0Up6 r2 = X.C788130Up6.LIZ
            java.lang.Class<X.0i3f> r1 = X.InterfaceC1232080i3f.class
            java.lang.Class<X.0i3f> r0 = X.InterfaceC1232080i3f.class
            java.lang.String r0 = r0.getSimpleName()
            r2.getClass()
            com.ss.android.ugc.aweme.ability.interf.IAbility r4 = X.C788130Up6.LJI(r1, r0)
            X.0i3f r4 = (X.InterfaceC1232080i3f) r4
            if (r4 == 0) goto L9d
            if (r7 != 0) goto L9b
            X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.comment.services.CommentService r0 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
            boolean r0 = r0.LLILII()
            if (r0 != 0) goto L9b
            com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService r0 = com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService.landscapeService()
            boolean r0 = r0.LJIILJJIL()
            if (r0 != 0) goto L9b
            X.1IUN r0 = X.C1IUN.LIZJ
            boolean r0 = r0.LLLFF()
            if (r0 != 0) goto L9b
            r7 = 0
        L96:
            boolean r0 = r4.qT0(r5, r6, r7, r8, r9)
            return r0
        L9b:
            r7 = 1
            goto L96
        L9d:
            boolean r0 = r6.getUserVisibleHint()
            if (r0 == 0) goto Le9
            if (r7 != 0) goto Lc6
            X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.comment.services.CommentService r0 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
            boolean r0 = r0.LLILII()
            if (r0 != 0) goto Lc6
            com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeService r0 = com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService.landscapeService()
            boolean r0 = r0.LJIILJJIL()
            if (r0 != 0) goto Lc6
            X.1IUN r0 = X.C1IUN.LIZJ
            boolean r0 = r0.LLLFF()
            if (r0 == 0) goto Le9
        Lc6:
            com.ss.android.ugc.aweme.freeflowcard.strategy.IFreeFlowStrategy r1 = com.ss.android.ugc.aweme.freeflowcard.strategy.FreeFlowStrategy.LIZJ()
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJ(r5)
            r1.LIZIZ(r9, r0)
            if (r8 == 0) goto Le8
            androidx.fragment.app.FragmentActivity r8 = (androidx.fragment.app.FragmentActivity) r8
            X.0M0g r0 = X.AbstractC21647719h2.w
            r0.getClass()
            X.19h2 r1 = X.C565630M0g.LIZ(r8)
            java.lang.String r0 = "page_feed"
            boolean r0 = r1.isCurrentPager(r0)
            r0 = r0 ^ 1
            if (r0 != 0) goto Le9
        Le8:
            r3 = 1
        Le9:
            return r3
        Lea:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1670170tSG.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, androidx.fragment.app.Fragment, boolean, android.app.Activity, java.lang.String):boolean");
    }

    public static void LJIILL(final boolean z, View view, Context context, Fragment fragment, VideoItemParams videoItemParams, final FeedItemFragmentVM feedItemFragmentVM) {
        float f;
        int i;
        if (z) {
            i = -UIUtils.getScreenWidth(context);
            f = 0.0f;
        } else {
            ((C1670270tSQ) ViewModelProviders.of(fragment.getActivity()).get(C1670270tSQ.class)).al1(videoItemParams.getAweme(), false);
            ((C20168413p1) ViewModelProviders.of(fragment.getActivity()).get(C20168413p1.class)).Zk1(videoItemParams.getAweme(), false);
            f = 1.0f;
            i = 0;
        }
        view.animate().alpha(f).translationX(i).setDuration(300L).setListener(new Animator.AnimatorListener() { // from class: X.0Vst
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (z) {
                    feedItemFragmentVM.y2.setValue(Boolean.TRUE);
                }
            }
        }).start();
    }

    public static void LJIJJLI(int i, VideoItemParams videoItemParams, ViewGroup viewGroup, FeedItemFragmentVM feedItemFragmentVM, View view, Context context) {
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null) {
            return;
        }
        if (AwemeRawAdExtensions.LIZIZ(aweme) != null && AwemeRawAdExtensions.LIZIZ(aweme).isAdPoiControl()) {
            return;
        }
        try {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(new ChangeBounds());
            TransitionManager.beginDelayedTransition(viewGroup, transitionSet);
            videoItemParams.mDataCenter.bl1(Integer.valueOf(i), "show_poi_info");
            if (LJIJI(videoItemParams.fragment, aweme)) {
                LJIILL(true, view, context, videoItemParams.fragment, videoItemParams, feedItemFragmentVM);
            }
            feedItemFragmentVM.n.setValue(Integer.valueOf(i));
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.uti.vid9", "spoii", "java/lang/NullPointerException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair(BgAudioManagerClient.API_CALLBACK_ERRMSG, e.getMessage());
            C1271630j5S.monitorCommonLog("log_transition_empty", null, eventJsonBuilderNewBuilder.build());
        }
    }

    public static void LJJI(final String str, final int i, final long j, final FeedItemFragmentVM feedItemFragmentVM, final Context context, final View view, final VideoItemParams videoItemParams, final boolean z, final int i2, final int i3) {
        final Aweme aweme = videoItemParams.getAweme();
        videoItemParams.mDataCenter.bl1(null, "show_dou_pop");
        feedItemFragmentVM.K.postValue(Boolean.TRUE);
        Worker.postMain(new Runnable() { // from class: X.07mh
            @Override // java.lang.Runnable
            public final void run() {
                final String str2;
                final String str3;
                final FeedItemFragmentVM feedItemFragmentVM2 = feedItemFragmentVM;
                final VideoItemParams videoItemParams2 = videoItemParams;
                final int i4 = i3;
                final Aweme aweme2 = aweme;
                final int i5 = i2;
                final long j2 = j;
                final int i6 = i;
                View view2 = view;
                final Context context2 = context;
                final String str4 = str;
                final boolean z2 = z;
                feedItemFragmentVM2.T1.setValue(Boolean.TRUE);
                final boolean zLJJJJZ = videoItemParams2.LJJJJZ();
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 5) {
                                str2 = "";
                            } else {
                                str2 = "message";
                            }
                        } else {
                            str2 = "homepage_follow";
                        }
                    } else {
                        str2 = "homepage_familiar";
                    }
                } else if (zLJJJJZ) {
                    str2 = "personal_homepage";
                } else {
                    str2 = "others_homepage";
                }
                final String aid = aweme2.getAid();
                final String authorUid = aweme2.getAuthorUid();
                if (i5 != 2) {
                    if (i5 != 3) {
                        str3 = "show_dou_bubble";
                    } else {
                        str3 = "show_local_bubble";
                    }
                } else {
                    str3 = "show_qianchuan_bubble";
                }
                final String str5 = str2;
                Task.call(new Callable() { // from class: X.07mj
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String str6;
                        String str7 = str3;
                        String str8 = aid;
                        String str9 = str5;
                        String str10 = authorUid;
                        boolean z3 = zLJJJJZ;
                        long j3 = j2;
                        int i7 = i6;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("group_id", str8);
                        eventMapBuilderNewBuilder.appendParam("enter_from", str9);
                        eventMapBuilderNewBuilder.appendParam("author_id", str10);
                        if (z3) {
                            str6 = ProfileManager.VERSION;
                        } else {
                            str6 = "0";
                        }
                        eventMapBuilderNewBuilder.appendParam("is_self", str6);
                        eventMapBuilderNewBuilder.appendParam("content_id", j3);
                        eventMapBuilderNewBuilder.appendParam("toast_type", i7);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(str7, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.util.VideoHolderHelper", "com.ss.android.ugc.aweme.util.VideoHolderHelper", "lambda$tryShowDouPopWindow$2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJI)Ljava/lang/Object;", ProfileManager.VERSION);
                        return null;
                    }
                }, MobClickHelper.getExecutorService());
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.share_container);
                Runnable runnable = new Runnable() { // from class: X.0tND
                    @Override // java.lang.Runnable
                    public final void run() {
                        final String str6;
                        int i7;
                        final View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        final FeedItemFragmentVM feedItemFragmentVM3 = feedItemFragmentVM2;
                        Context context3 = context2;
                        String str7 = str4;
                        int i8 = i5;
                        final boolean z3 = z2;
                        final Aweme aweme3 = aweme2;
                        final String str8 = str2;
                        final VideoItemParams videoItemParams3 = videoItemParams2;
                        final long j3 = j2;
                        final int i9 = i6;
                        final int i10 = i4;
                        if (view3 != null) {
                            C618970O9k c618970O9k = null;
                            feedItemFragmentVM3.V1.setValue(null);
                            C10XR value = feedItemFragmentVM3.b2.getValue();
                            if (value == null) {
                                DmtTextView dmtTextView = new DmtTextView(context3);
                                dmtTextView.setTextColor(-1);
                                dmtTextView.setText(str7);
                                dmtTextView.setTextSize(13.0f);
                                if (i8 != 2) {
                                    if (i8 != 3) {
                                        str6 = "click_dou_bubble";
                                    } else {
                                        str6 = "click_local_bubble";
                                    }
                                } else {
                                    str6 = "click_qianchuan_bubble";
                                }
                                C1668590tPi c1668590tPi = new C1668590tPi((Activity) context3);
                                c1668590tPi.LJIIIIZZ = false;
                                c1668590tPi.LJIIIZ = dmtTextView;
                                if (str7.length() >= 18) {
                                    i7 = 6000;
                                } else {
                                    i7 = 5000;
                                }
                                c1668590tPi.LJII = i7;
                                c1668590tPi.LJIJI = false;
                                c1668590tPi.LJ = false;
                                c1668590tPi.LJI = (int) UIUtils.dip2Px(context3, 2.0f);
                                c618970O9k = null;
                                c1668590tPi.LJIILJJIL = new InterfaceC1649706Rg() { // from class: X.07mk
                                    @Override // X.InterfaceC1649706Rg
                                    public final void clickBubble() {
                                        String str9;
                                        boolean z4 = z3;
                                        Aweme aweme4 = aweme3;
                                        FeedItemFragmentVM feedItemFragmentVM4 = feedItemFragmentVM3;
                                        String str10 = str6;
                                        String str11 = str8;
                                        VideoItemParams videoItemParams4 = videoItemParams3;
                                        long j4 = j3;
                                        int i11 = i9;
                                        if (z4) {
                                            aweme4.setIsFromDouPlusBubbleGuide(true);
                                        }
                                        feedItemFragmentVM4.g2.setValue(37);
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParam("group_id", aweme4.getAid());
                                        eventMapBuilderNewBuilder.appendParam("enter_from", str11);
                                        eventMapBuilderNewBuilder.appendParam("author_id", aweme4.getAuthorUid());
                                        if (videoItemParams4.LJJJJZ()) {
                                            str9 = ProfileManager.VERSION;
                                        } else {
                                            str9 = "0";
                                        }
                                        eventMapBuilderNewBuilder.appendParam("is_self", str9);
                                        eventMapBuilderNewBuilder.appendParam("content_id", j4);
                                        eventMapBuilderNewBuilder.appendParam("toast_type", i11);
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3(str10, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.util.VideoHolderHelper", "com.ss.android.ugc.aweme.util.VideoHolderHelper", "lambda$tryShowDouPopWindow$3", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/quick/viewmodel/FeedItemFragmentVM;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;JI)V", ProfileManager.VERSION);
                                    }
                                };
                                c1668590tPi.LJIILL = new InterfaceC1365760lXH() { // from class: X.0tNH
                                    @Override // X.InterfaceC1365760lXH
                                    public final void bubbleDismiss() {
                                        boolean z4 = z3;
                                        Aweme aweme4 = aweme3;
                                        if (z4) {
                                            aweme4.setIsFromDouPlusBubbleGuide(false);
                                        }
                                    }
                                };
                                value = new C10XR(c1668590tPi);
                                value.LJJIIJZLJL = new InterfaceC1669760tRb() { // from class: X.0tNF
                                    @Override // X.InterfaceC1669760tRb
                                    public final Object get() {
                                        View view4 = view3;
                                        int i11 = i10;
                                        int[] iArr = new int[2];
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view4, iArr);
                                        int measuredHeight = view4.getMeasuredHeight() / 3;
                                        if (i11 == 2) {
                                            return new Point(iArr[0], iArr[1] + measuredHeight);
                                        }
                                        return new Point(iArr[0], iArr[1]);
                                    }
                                };
                                feedItemFragmentVM3.b2.setValue(value);
                            }
                            C618970O9k c618970O9k2 = value.LJIJI;
                            if (c618970O9k2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                                c618970O9k2 = c618970O9k;
                            }
                            c618970O9k2.setMAdjustHeight(-25);
                            value.LJIILIIL(view3, 3, true);
                        }
                    }
                };
                feedItemFragmentVM2.V1.postValue(runnable);
                Worker.postMain(runnable);
            }
        });
    }
}
