package Y;

import X.AbstractC1023460cdB;
import X.C0Y4L;
import X.C0Y5L;
import X.C0YB8;
import X.C0YB9;
import X.C0YBA;
import X.C0YBG;
import X.C0YBH;
import X.C0YG3;
import X.C0YNF;
import X.C0Z4R;
import X.C0Z4T;
import X.C0ZDW;
import X.C0ZER;
import X.C0ZJR;
import X.C1184950gpe;
import X.C1184960gpf;
import X.C1185030gpm;
import X.C1215800hdP;
import X.C1B0H;
import X.C2249061Cth;
import X.C562600LvD;
import X.C861680XkR;
import X.C865660Xqr;
import X.C875950YHu;
import X.C876050YIe;
import X.C877210YMq;
import X.C893910YvK;
import X.C895480Yxr;
import X.InterfaceC1992507kW;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.commercialize.delegate.SearchAdBulletDelegate;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.SearchPreloadAndroidViewConfigList;
import com.ss.android.ugc.aweme.discover.lynx.PreloadViewPool;
import com.ss.android.ugc.aweme.discover.lynx.SearchLynxAndroidViewPreload;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.HashTagMobEventPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.SearchWordMobEventPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.scene.ParagraphTextScene;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mob.SearchMaskVmParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.cachalot.CachalotDowngradeImpl;
import com.ss.android.ugc.aweme.search.cachalot.CachalotEventServiceImpl;
import com.ss.android.ugc.aweme.search.cachalot.SearchLocalTestCrashExperiment;
import com.ss.android.ugc.aweme.search.components.tool.ChannelLogDataWrapper;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchLivePlayMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMaskedMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import com.ss.ugc.aweme.DcmInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ACallableS116S0200000_21 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static final Object call$12(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        ((C895480Yxr) aCallableS116S0200000_21.l0).I0((List) aCallableS116S0200000_21.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        PreloadViewPool<View> preloadViewPool = SearchLynxAndroidViewPreload.LIZ;
        SearchLynxAndroidViewPreload.LIZ((Context) aCallableS116S0200000_21.l0, (SearchPreloadAndroidViewConfigList) aCallableS116S0200000_21.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        FollowStatisticsServiceImpl.LJJI().LJIJJ((Aweme) aCallableS116S0200000_21.l0, ((SearchCardParams) aCallableS116S0200000_21.l1).getEventType());
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        int size;
        C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(((C0ZJR) aCallableS116S0200000_21.l0).b);
        List list = (List) aCallableS116S0200000_21.l1;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        c1184960gpfLIZIZ.LIZJ(size);
        c1184960gpfLIZIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        SearchAdBulletDelegate searchAdBulletDelegate = (SearchAdBulletDelegate) aCallableS116S0200000_21.l0;
        searchAdBulletDelegate.LJFF = searchAdBulletDelegate.LIZLLL();
        SearchAdBulletDelegate searchAdBulletDelegate2 = (SearchAdBulletDelegate) aCallableS116S0200000_21.l0;
        searchAdBulletDelegate2.LJI((View) aCallableS116S0200000_21.l1, searchAdBulletDelegate2.LJFF);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        List<TextExtraStruct> list = ((C865660Xqr) aCallableS116S0200000_21.l0).e;
        if (list != null) {
            SearchWordMobEventPresenter searchWordMobEventPresenter = (SearchWordMobEventPresenter) aCallableS116S0200000_21.l1;
            if (!list.isEmpty()) {
                try {
                    searchWordMobEventPresenter.getClass();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.com7.paragraph.pre.SearchWordMobEventPresenter$mobSearchWordShowEvent$1$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        List<TextExtraStruct> list = (List) aCallableS116S0200000_21.l0;
        HashTagMobEventPresenter hashTagMobEventPresenter = (HashTagMobEventPresenter) aCallableS116S0200000_21.l1;
        for (TextExtraStruct textExtraStruct : list) {
            if (StringExtKt.isNotNullOrEmpty(textExtraStruct.getHashTagName())) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_title_show", hashTagMobEventPresenter.V(textExtraStruct), "com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.HashTagMobEventPresenter", "com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter.HashTagMobEventPresenter$getMobCallable$1", "call", "()V", "0");
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        AbstractC1023460cdB abstractC1023460cdB;
        Activity activity;
        Activity activity2;
        Context context = ((C1215800hdP) aCallableS116S0200000_21.l0).getContext();
        if ((context instanceof Activity) && (activity2 = (Activity) context) != null) {
            abstractC1023460cdB = (AbstractC1023460cdB) activity2.findViewById(R.id.content).getTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345);
        } else {
            abstractC1023460cdB = null;
        }
        C562600LvD.LIZ = abstractC1023460cdB;
        Context context2 = ((C1215800hdP) aCallableS116S0200000_21.l0).getContext();
        if (!(context2 instanceof Activity) || (activity = (Activity) context2) == null) {
            return null;
        }
        C1B0H c1b0h = (C1B0H) aCallableS116S0200000_21.l1;
        C2249061Cth.LIZLLL();
        return Boolean.valueOf(C2249061Cth.LJFF.LJI(activity, c1b0h.LIZJ()));
    }

    public static final Object call$10(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        String aid;
        List<TextExtraStruct> list = (List) aCallableS116S0200000_21.l0;
        SearchMixVideoViewHolder searchMixVideoViewHolder = (SearchMixVideoViewHolder) aCallableS116S0200000_21.l1;
        for (TextExtraStruct textExtraStruct : list) {
            String hashTagName = textExtraStruct.getHashTagName();
            if (hashTagName != null && hashTagName.length() != 0) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", searchMixVideoViewHolder.p1);
                eventMapBuilderNewBuilder.appendParam("hashtag", textExtraStruct.getHashTagName());
                eventMapBuilderNewBuilder.appendParam("tag_id", textExtraStruct.getCid());
                Aweme aweme = searchMixVideoViewHolder.b;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_title_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder", "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder$mocChallengeTitleShowEvent$1", "call", "()V", "0");
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        int iIntValue;
        int iIntValue2;
        CachalotDowngradeImpl cachalotDowngradeImpl = (CachalotDowngradeImpl) aCallableS116S0200000_21.l0;
        Integer num = ((C0ZER) aCallableS116S0200000_21.l1).LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        C0ZER c0zer = (C0ZER) aCallableS116S0200000_21.l1;
        String str = c0zer.LIZIZ;
        if (str == null) {
            str = ((CachalotDowngradeImpl) aCallableS116S0200000_21.l0).LIZ;
        }
        String str2 = c0zer.LIZJ;
        if (str2 == null) {
            str2 = ((CachalotDowngradeImpl) aCallableS116S0200000_21.l0).LIZ;
        }
        String str3 = c0zer.LIZLLL;
        if (str3 == null) {
            str3 = ((CachalotDowngradeImpl) aCallableS116S0200000_21.l0).LIZ;
        }
        String str4 = c0zer.LJ;
        if (str4 == null) {
            str4 = ((CachalotDowngradeImpl) aCallableS116S0200000_21.l0).LIZ;
        }
        String str5 = c0zer.LJFF;
        if (str5 == null) {
            str5 = ((CachalotDowngradeImpl) aCallableS116S0200000_21.l0).LIZ;
        }
        Integer num2 = c0zer.LJI;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = ((CachalotDowngradeImpl) aCallableS116S0200000_21.l0).LIZIZ;
        }
        String str6 = ((CachalotDowngradeImpl) aCallableS116S0200000_21.l0).LIZ;
        cachalotDowngradeImpl.getClass();
        CachalotDowngradeImpl.LJ(0, 0, 0, iIntValue, iIntValue2, str, str2, str3, str4, str5, str6);
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS116S0200000_21 aCallableS116S0200000_21) throws JSONException {
        C875950YHu c875950YHu = (C875950YHu) aCallableS116S0200000_21.l0;
        JSONObject jSONObject = (JSONObject) aCallableS116S0200000_21.l1;
        jSONObject.put("bundle", c875950YHu.LIZJ);
        jSONObject.put("media_type", c875950YHu.LIZIZ);
        jSONObject.put("play_algo", c875950YHu.LJIIIZ);
        jSONObject.put("player_type", c875950YHu.LIZLLL);
        jSONObject.put("is_flow_hit", c875950YHu.LJ);
        jSONObject.put("component_type", c875950YHu.LJFF);
        jSONObject.put("card_type", c875950YHu.LJI);
        jSONObject.put(Scene.SCENE_SERVICE, c875950YHu.LJII);
        jSONObject.put("rank", c875950YHu.LIZ);
        int i = c875950YHu.LJIIIIZZ;
        if (i > -1) {
            jSONObject.put("index", i);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_opt_event", jSONObject, "com.ss.android.ugc.aweme.search.components.monitor.LynxMediaPerformanceEvent", "com.ss.android.ugc.aweme.search.components.monitor.LynxMediaPerformanceEvent$sendSearchOptEventLog$1", "call", "()Ljava/lang/Integer;", "0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        return 0;
    }

    public static final Object call$17(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ;
        SearchLivePlayMobEvent searchLivePlayMobEvent = new SearchLivePlayMobEvent(((C0YB9) aCallableS116S0200000_21.l0).a.f, (ItemMobParam) aCallableS116S0200000_21.l1);
        searchLivePlayMobEvent.LJJIJIIJI("general_search");
        searchLivePlayMobEvent.LJJJLZIJ(((ItemMobParam) aCallableS116S0200000_21.l1).LJIIIIZZ);
        searchLivePlayMobEvent.LJJLL(((ItemMobParam) aCallableS116S0200000_21.l1).LJIIL);
        searchLivePlayMobEvent.LJJZ(((ItemMobParam) aCallableS116S0200000_21.l1).LJFF);
        searchLivePlayMobEvent.LJLIIIL(((ItemMobParam) aCallableS116S0200000_21.l1).LIZLLL);
        searchLivePlayMobEvent.LJJLIIIJL(((ItemMobParam) aCallableS116S0200000_21.l1).LJIILLIIL);
        searchLivePlayMobEvent.LJJLIIIJ(((ItemMobParam) aCallableS116S0200000_21.l1).LJIILJJIL);
        searchLivePlayMobEvent.LJJJJIZL(((C0YB9) aCallableS116S0200000_21.l0).LIZLLL());
        searchLivePlayMobEvent.LJJLIIIJJIZ(((C0YB9) aCallableS116S0200000_21.l0).LJIIIIZZ());
        Aweme aweme = ((C0YB9) aCallableS116S0200000_21.l0).a.f;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        searchLivePlayMobEvent.LJLI(creativeIdStr);
        searchLivePlayMobEvent.LJJLIIJ(Integer.valueOf(((ItemMobParam) aCallableS116S0200000_21.l1).LJIIZILJ));
        searchLivePlayMobEvent.appendExtraParams(((ItemMobParam) aCallableS116S0200000_21.l1).LJJJIL);
        SearchLivePlayMobEvent searchLivePlayMobEvent2 = searchLivePlayMobEvent;
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(((C0YB9) aCallableS116S0200000_21.l0).a.f);
        Intrinsics.checkNotNull(searchLivePlayMobEvent2);
        C876050YIe.LIZIZ(awemeRawAdLIZIZ2, searchLivePlayMobEvent2, "");
        ChannelLogDataWrapper channelLogDataWrapper = ((C0YB9) aCallableS116S0200000_21.l0).a.f2550m;
        if (channelLogDataWrapper != null) {
            searchLivePlayMobEvent2.LJJJJ(channelLogDataWrapper);
        }
        searchLivePlayMobEvent2.post();
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        String creativeIdStr;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        SearchLivePlayMobEvent searchLivePlayMobEvent = new SearchLivePlayMobEvent(((C0YB8) aCallableS116S0200000_21.l0).b.f, (ItemMobParam) aCallableS116S0200000_21.l1);
        searchLivePlayMobEvent.LJJIJIIJI(C0YNF.LIZLLL(((C0YB8) aCallableS116S0200000_21.l0).a));
        searchLivePlayMobEvent.LJJJLZIJ(((ItemMobParam) aCallableS116S0200000_21.l1).LJIIIIZZ);
        searchLivePlayMobEvent.LJJLL(((ItemMobParam) aCallableS116S0200000_21.l1).LJIIL);
        searchLivePlayMobEvent.LJJZ(((ItemMobParam) aCallableS116S0200000_21.l1).LJFF);
        searchLivePlayMobEvent.LJLIIIL(((ItemMobParam) aCallableS116S0200000_21.l1).LIZLLL);
        searchLivePlayMobEvent.LJJLIIIJL(((ItemMobParam) aCallableS116S0200000_21.l1).LJIILLIIL);
        searchLivePlayMobEvent.LJJLIIIJ(((ItemMobParam) aCallableS116S0200000_21.l1).LJIILJJIL);
        searchLivePlayMobEvent.LJJJJIZL(((C0YB8) aCallableS116S0200000_21.l0).LIZLLL());
        searchLivePlayMobEvent.LJJLIIIJJIZ(((C0YB8) aCallableS116S0200000_21.l0).LJII());
        Aweme aweme = ((C0YB8) aCallableS116S0200000_21.l0).b.f;
        String creativeIdStr2 = null;
        if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            creativeIdStr = awemeRawAdLIZIZ3.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        searchLivePlayMobEvent.LJLI(creativeIdStr);
        searchLivePlayMobEvent.LJJLIIJ(Integer.valueOf(((ItemMobParam) aCallableS116S0200000_21.l1).LJIIZILJ));
        searchLivePlayMobEvent.appendExtraParams(((ItemMobParam) aCallableS116S0200000_21.l1).LJJJIL);
        SearchLivePlayMobEvent searchLivePlayMobEvent2 = searchLivePlayMobEvent;
        Aweme aweme2 = ((C0YB8) aCallableS116S0200000_21.l0).b.f;
        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            logExtra = awemeRawAdLIZIZ2.getLogExtra();
        } else {
            logExtra = null;
        }
        searchLivePlayMobEvent2.LJJI("log_extra", logExtra);
        Aweme aweme3 = ((C0YB8) aCallableS116S0200000_21.l0).b.f;
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
            creativeIdStr2 = awemeRawAdLIZIZ.getCreativeIdStr();
        }
        searchLivePlayMobEvent2.LJJI("value", creativeIdStr2);
        ChannelLogDataWrapper channelLogDataWrapper = ((C0YB8) aCallableS116S0200000_21.l0).b.f2550m;
        if (channelLogDataWrapper != null) {
            searchLivePlayMobEvent2.LJJJJ(channelLogDataWrapper);
        }
        searchLivePlayMobEvent2.post();
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        DcmInfo dcmInfo;
        Map<String, Object> mapLIZ;
        String string;
        Map<String, ? extends Object> map;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        SearchLivePlayMobEvent searchLivePlayMobEvent = new SearchLivePlayMobEvent(((C0YBA) aCallableS116S0200000_21.l0).a.f, (ItemMobParam) aCallableS116S0200000_21.l1);
        searchLivePlayMobEvent.appendExtraParams(((ItemMobParam) aCallableS116S0200000_21.l1).LJJIIJZLJL);
        SearchLivePlayMobEvent searchLivePlayMobEvent2 = searchLivePlayMobEvent;
        Aweme aweme = ((C0YBA) aCallableS116S0200000_21.l0).a.f;
        if (aweme != null) {
            dcmInfo = aweme.getDcmInfo();
        } else {
            dcmInfo = null;
        }
        searchLivePlayMobEvent2.LJJIJ(dcmInfo, false);
        searchLivePlayMobEvent2.LJJLIIJ(Integer.valueOf(((ItemMobParam) aCallableS116S0200000_21.l1).LJIIZILJ));
        C0YBA c0yba = (C0YBA) aCallableS116S0200000_21.l0;
        ItemMobParam itemMobParamLJIIIZ = c0yba.LJIIIZ();
        if (itemMobParamLJIIIZ != null && (map = itemMobParamLJIIIZ.LJJLJ) != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                searchLivePlayMobEvent2.LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        C0Y4L c0y4l = c0yba.a.s;
        if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
            for (Map.Entry<String, Object> entry2 : mapLIZ.entrySet()) {
                String key = entry2.getKey();
                Object value = entry2.getValue();
                if (value != null) {
                    string = value.toString();
                } else {
                    string = null;
                }
                searchLivePlayMobEvent2.LIZLLL(key, string);
            }
        }
        searchLivePlayMobEvent2.post();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0083 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$11(Y.ACallableS116S0200000_21 r22) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS116S0200000_21.call$11(Y.ACallableS116S0200000_21):java.lang.Object");
    }

    public static final Object call$14(ACallableS116S0200000_21 aCallableS116S0200000_21) throws JSONException {
        final JSONObject jSONObject;
        JSONObject jSONObject2;
        final Throwable th;
        C0Z4R c0z4r = ((CachalotEvent) aCallableS116S0200000_21.l0).LIZIZ;
        c0z4r.getClass();
        final JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(RenderPipelineManager.INSTANCE.getGson(), c0z4r);
        Iterator<String> itKeys = c0z4r.LJIIJ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObjectAnyToJSONObject.put(next, c0z4r.LJIIJ.opt(next));
        }
        Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "also(...)");
        C0Z4T c0z4t = ((CachalotEvent) aCallableS116S0200000_21.l0).LIZJ;
        Throwable th2 = null;
        if (c0z4t != null) {
            jSONObject = new JSONObject();
            Set<Map.Entry<String, Long>> setEntrySet = c0z4t.LIZ.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                jSONObject.put(str, ((Number) value).longValue());
            }
        } else {
            jSONObject = null;
        }
        C893910YvK c893910YvK = ((CachalotEvent) aCallableS116S0200000_21.l0).LIZLLL;
        if (c893910YvK != null) {
            jSONObject2 = new JSONObject();
            for (Map.Entry entry2 : ((HashMap) c893910YvK.LIZIZ).entrySet()) {
                jSONObject2.put((String) entry2.getKey(), entry2.getValue());
            }
        } else {
            jSONObject2 = null;
        }
        Lazy lazy = SearchTools.LIZ;
        if (SearchTools.LJIJ()) {
            if (((CachalotEvent) aCallableS116S0200000_21.l0).LIZIZ.LJII() == 1) {
                C0Y5L.LIZ(((CachalotEventServiceImpl) aCallableS116S0200000_21.l1).LIZ, ((CachalotEvent) aCallableS116S0200000_21.l0).LIZ, jSONObjectAnyToJSONObject, jSONObject, jSONObject2);
            } else if (((Boolean) SearchLocalTestCrashExperiment.LIZ.getValue()).booleanValue()) {
                Handler handlerLJIIJJI = SearchTools.LJIIJJI();
                CachalotEvent cachalotEvent = (CachalotEvent) aCallableS116S0200000_21.l0;
                C893910YvK c893910YvK2 = cachalotEvent.LIZLLL;
                if (c893910YvK2 != null) {
                    th = c893910YvK2.LIZ;
                } else {
                    th = null;
                }
                final String str2 = cachalotEvent.LIZ;
                handlerLJIIJJI.post(new Runnable(th, str2, jSONObjectAnyToJSONObject, jSONObject) { // from class: X.0Z4S
                    public CallbackRunnable _d_p;
                    public final Throwable a;
                    public final String b;
                    public final JSONObject c;
                    public final JSONObject d;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Throwable th3 = this.a;
                        Object[] objArr = {this.b, this.c, this.d};
                        Lazy lazy2 = SearchTools.LIZ;
                        if (SearchTools.LJIJ()) {
                            if (th3 != null) {
                                throw new RuntimeException(C0Y5L.LIZIZ(objArr), th3);
                            }
                            throw new RuntimeException(C0Y5L.LIZIZ(objArr));
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(str2, "name");
                        Intrinsics.checkNotNullParameter(jSONObjectAnyToJSONObject, "category");
                        this.a = th;
                        this.b = str2;
                        this.c = jSONObjectAnyToJSONObject;
                        this.d = jSONObject;
                    }
                });
            }
        }
        if (((CachalotEvent) aCallableS116S0200000_21.l0).LIZIZ.LJII() == 2 && ((CachalotEvent) aCallableS116S0200000_21.l0).LIZIZ.LIZJ() >= 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("business:");
            sb.append(((CachalotEvent) aCallableS116S0200000_21.l0).LIZIZ.LIZ());
            sb.append(", cardType:");
            sb.append(((CachalotEvent) aCallableS116S0200000_21.l0).LIZIZ.LIZIZ());
            sb.append(", scene:");
            sb.append(((CachalotEvent) aCallableS116S0200000_21.l0).LIZIZ.LJI());
            sb.append(", renderType:");
            sb.append(((CachalotEvent) aCallableS116S0200000_21.l0).LIZIZ.LJFF());
            sb.append(", position:");
            sb.append(((CachalotEvent) aCallableS116S0200000_21.l0).LIZIZ.LJ());
            sb.append(", errorDesc:");
            sb.append(((CachalotEvent) aCallableS116S0200000_21.l0).LIZIZ.LIZLLL());
            sb.append(", metric:");
            sb.append(((CachalotEvent) aCallableS116S0200000_21.l0).LIZJ);
            sb.append(", extra:");
            sb.append(((CachalotEvent) aCallableS116S0200000_21.l0).LIZLLL);
            String strRelease = StringBuilderCache.release(sb);
            C893910YvK c893910YvK3 = ((CachalotEvent) aCallableS116S0200000_21.l0).LIZLLL;
            if (c893910YvK3 != null) {
                th2 = c893910YvK3.LIZ;
            }
            SearchTools.LJJIFFI(((CachalotEventServiceImpl) aCallableS116S0200000_21.l1).LIZIZ, new Throwable(strRelease, th2));
        }
        C1185030gpm.LIZJ(((CachalotEvent) aCallableS116S0200000_21.l0).LIZ, jSONObjectAnyToJSONObject, jSONObject, jSONObject2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$7(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        String usageScene;
        Map<String, String> map;
        TrendingWordsMobEvent trendingWordsShowMobEvent;
        String str;
        Map<String, String> map2;
        Set<Map.Entry<String, String>> setEntrySet;
        ParagraphTextScene paragraphTextScene;
        Map<String, String> map3;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(183));
        List list = (List) aCallableS116S0200000_21.l0;
        SearchWordMobEventPresenter searchWordMobEventPresenter = (SearchWordMobEventPresenter) aCallableS116S0200000_21.l1;
        Iterator it = list.iterator();
        while (true) {
            usageScene = null;
            if (!it.hasNext()) {
                break;
            }
            TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
            if (textExtraStruct.getType() == 5) {
                if (textExtraStruct.isHideSearchWords()) {
                    if (SearchMaskMobConfig.LIZ()) {
                        String searchText = textExtraStruct.getSearchText();
                        if (searchText != null) {
                            ((Set) lazy.getValue()).add(searchText);
                        }
                        trendingWordsShowMobEvent = new TrendingWordsShowMaskedMobEvent();
                        trendingWordsShowMobEvent.LJJI("mask_type", "new");
                    }
                } else {
                    trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                }
                C865660Xqr c865660Xqr = (C865660Xqr) searchWordMobEventPresenter.b;
                if (c865660Xqr != null && (map3 = c865660Xqr.p) != null) {
                    str = map3.get("group_id");
                } else {
                    str = null;
                }
                trendingWordsShowMobEvent.LJJIIJ("a1128.b9768.c58056.d31471");
                trendingWordsShowMobEvent.LJJIJIIJIL(str);
                trendingWordsShowMobEvent.LLIIIZ(textExtraStruct.getSearchText());
                trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(textExtraStruct.getSearchRank()));
                trendingWordsShowMobEvent.LLIIL("comment_named_entity_outer");
                C865660Xqr c865660Xqr2 = (C865660Xqr) searchWordMobEventPresenter.b;
                if (c865660Xqr2 != null && (paragraphTextScene = c865660Xqr2.o) != null) {
                    usageScene = paragraphTextScene.getUsageScene();
                }
                trendingWordsShowMobEvent.LJ("position_type", usageScene, InterfaceC1992507kW.LIZ);
                C865660Xqr c865660Xqr3 = (C865660Xqr) searchWordMobEventPresenter.b;
                if (c865660Xqr3 != null && (map2 = c865660Xqr3.p) != null && (setEntrySet = map2.entrySet()) != null) {
                    Iterator<T> it2 = setEntrySet.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        trendingWordsShowMobEvent.LIZLLL((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                trendingWordsShowMobEvent.post();
            }
        }
        if (SearchMaskMobConfig.LIZ() && SearchMaskMobConfig.LIZJ() && (!((Set) lazy.getValue()).isEmpty())) {
            C0ZDW c0zdw = (C0ZDW) ViewModelProviders.of(((SearchWordMobEventPresenter) aCallableS116S0200000_21.l1).getQContext().activity()).get(C0ZDW.class);
            C865660Xqr c865660Xqr4 = (C865660Xqr) ((SearchWordMobEventPresenter) aCallableS116S0200000_21.l1).b;
            if (c865660Xqr4 != null && (map = c865660Xqr4.p) != null) {
                usageScene = map.get("search_id");
            }
            SearchMaskVmParams searchMaskVmParams = c0zdw.h;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("key_comment_entity_outer", lazy.getValue());
            searchMaskVmParams.LIZ(usageScene, linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS116S0200000_21 aCallableS116S0200000_21) {
        String groupId;
        C0YBH c0ybhLIZJ;
        C0YG3 c0yg3LLLLLZL;
        SearchLivePlayMobEvent searchLivePlayMobEvent = new SearchLivePlayMobEvent(((C0YBG) aCallableS116S0200000_21.l0).a.f, (ItemMobParam) aCallableS116S0200000_21.l1);
        searchLivePlayMobEvent.LJJIJIIJI(((ItemMobParam) aCallableS116S0200000_21.l1).LJII);
        searchLivePlayMobEvent.LJJJLZIJ(((ItemMobParam) aCallableS116S0200000_21.l1).LJIIIIZZ);
        searchLivePlayMobEvent.LJJLL(((ItemMobParam) aCallableS116S0200000_21.l1).LJIIL);
        searchLivePlayMobEvent.LJJZ(((ItemMobParam) aCallableS116S0200000_21.l1).LJFF);
        searchLivePlayMobEvent.LJLIIIL(((ItemMobParam) aCallableS116S0200000_21.l1).LIZLLL);
        searchLivePlayMobEvent.LJJLIIIJL(((ItemMobParam) aCallableS116S0200000_21.l1).LJIILLIIL);
        searchLivePlayMobEvent.LJJLIIIJ(((ItemMobParam) aCallableS116S0200000_21.l1).LJIILJJIL);
        searchLivePlayMobEvent.LJJJJIZL(((C0YBG) aCallableS116S0200000_21.l0).LIZLLL());
        searchLivePlayMobEvent.LJJLIIIJJIZ(((C0YBG) aCallableS116S0200000_21.l0).LJII());
        searchLivePlayMobEvent.LJLI(((ItemMobParam) aCallableS116S0200000_21.l1).LJIL.invoke(((C0YBG) aCallableS116S0200000_21.l0).a.f));
        searchLivePlayMobEvent.LJJLIIJ(Integer.valueOf(((ItemMobParam) aCallableS116S0200000_21.l1).LJIIZILJ));
        searchLivePlayMobEvent.appendExtraParams(((ItemMobParam) aCallableS116S0200000_21.l1).LJJJIL);
        SearchLivePlayMobEvent searchLivePlayMobEvent2 = searchLivePlayMobEvent;
        searchLivePlayMobEvent2.LJJIIZI(((ItemMobParam) aCallableS116S0200000_21.l1).LJJJLL);
        searchLivePlayMobEvent2.LJJI("is_aladdin", ((ItemMobParam) aCallableS116S0200000_21.l1).LJJLI);
        Intrinsics.checkNotNull(searchLivePlayMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
        searchLivePlayMobEvent2.LJJI("token_type", ((ItemMobParam) aCallableS116S0200000_21.l1).LJJIIZI);
        Intrinsics.checkNotNull(searchLivePlayMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
        searchLivePlayMobEvent2.LJJI("result_source", ((ItemMobParam) aCallableS116S0200000_21.l1).LJJLIIIIJ);
        Intrinsics.checkNotNull(searchLivePlayMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
        C0YBG c0ybg = (C0YBG) aCallableS116S0200000_21.l0;
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
            c0yg3LLLLLZL.appendAdParam(searchLivePlayMobEvent2, c0ybg.a.f);
        }
        ChannelLogDataWrapper channelLogDataWrapper = ((C0YBG) aCallableS116S0200000_21.l0).a.f2550m;
        if (channelLogDataWrapper != null) {
            searchLivePlayMobEvent2.LJJJJ(channelLogDataWrapper);
        }
        searchLivePlayMobEvent2.LJ("list_item_id", ((ItemMobParam) aCallableS116S0200000_21.l1).LJJIFFI.invoke(((C0YBG) aCallableS116S0200000_21.l0).a.f), InterfaceC1992507kW.LIZ);
        searchLivePlayMobEvent2.appendExtraParams(((ItemMobParam) aCallableS116S0200000_21.l1).LJJIIJZLJL);
        Aweme aweme = ((C0YBG) aCallableS116S0200000_21.l0).a.f;
        if (aweme != null && aweme.isAd() && C861680XkR.LIZ()) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (c0ybhLIZJ = iSearchBusinessServiceLIZIZ.LIZJ()) != null) {
                c0ybhLIZJ.LIZ(AwemeRawAdExtensions.LIZIZ(((C0YBG) aCallableS116S0200000_21.l0).a.f), searchLivePlayMobEvent2);
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(((C0YBG) aCallableS116S0200000_21.l0).a.f);
            if ((awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isSearchFirstLocalLiveAd()) || Intrinsics.areEqual(((ItemMobParam) aCallableS116S0200000_21.l1).LJII, "search_order_center_tab_shop") || Intrinsics.areEqual(((ItemMobParam) aCallableS116S0200000_21.l1).LJII, "ecom_search_except_search_order_center_shop")) {
                Aweme aweme2 = ((C0YBG) aCallableS116S0200000_21.l0).a.f;
                if (aweme2 != null) {
                    groupId = aweme2.getGroupId();
                } else {
                    groupId = null;
                }
                searchLivePlayMobEvent2.LIZLLL("list_item_id", groupId);
            }
        }
        searchLivePlayMobEvent2.LJLILLLLZI(((ItemMobParam) aCallableS116S0200000_21.l1).LJJLIIIJL);
        searchLivePlayMobEvent2.LJLIIL(((ItemMobParam) aCallableS116S0200000_21.l1).LJJLIIIJJIZ);
        searchLivePlayMobEvent2.post();
        return Unit.INSTANCE;
    }

    public ACallableS116S0200000_21(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
