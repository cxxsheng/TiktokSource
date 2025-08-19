package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardResult;
import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardResultKt;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameServiceDefaultImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.MglFeedCardStore;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* renamed from: X.1CZt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236781CZt extends C2236541CYv {
    public static final C2236781CZt a = new C2236781CZt();
    public static Map<String, String> b;

    @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onFeedLoadMore(List<? extends Aweme> list) {
        StringsKt.clear(MglFeedCardStore.LJII);
        MglFeedCardStore.LIZ("call onFeedLoadMore");
        LIZIZ(list);
    }

    @Override // X.C2236541CYv, com.ss.android.ugc.aweme.minigame_api.merge.feed.IMglFeedCardLifecycle
    public final void onFeedRefreshed(List<? extends Aweme> list) {
        StringsKt.clear(MglFeedCardStore.LJII);
        MglFeedCardStore.LIZ("call onFeedRefreshed");
        LIZIZ(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0265  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.util.List r18) {
        /*
            Method dump skipped, instructions count: 1254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2236781CZt.LIZIZ(java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    public static void LIZ(int i, final int i2) {
        HashMap map;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request mgl feed card  index: ");
        sb.append(i);
        sb.append(" configCount: ");
        sb.append(i2);
        ALog.i("MglFeedCardFrequencyHandler", StringBuilderCache.release(sb));
        InterfaceC1659530tB6 interfaceC1659530tB6 = MglFeedCardStore.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("configInsertIndex: ");
        sb2.append(i);
        sb2.append(" configFeedCount: ");
        sb2.append(i2);
        MglFeedCardStore.LIZ(StringBuilderCache.release(sb2));
        MglFeedCardStore.LIZ("start call fetchAndInsertCard");
        AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
        InterfaceC1659530tB6 interfaceC1659530tB6LIZIZ = MglFeedCardStore.LIZIZ();
        Intrinsics.checkNotNull(interfaceC1659530tB6LIZIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("today_showed_cards", C1805100wxt.LIZIZ());
        if (b != null && (!((HashMap) r0).isEmpty())) {
            ?? r4 = b;
            Intrinsics.checkNotNull(r4);
            map = r4;
        } else {
            HashMap map2 = new HashMap();
            INetWorkDepend netWorkDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getNetWorkDepend();
            if (netWorkDepend != null) {
                netWorkDepend.putCommonParams(map2, true);
            }
            map2.put(Scene.SCENE_SERVICE, MicroConstants.Scene.FEED_CARD);
            map2.put("location", "feed_card");
            map2.put("launch_from", "homepage_hot");
            String jsSdkVersion = MiniGameServiceDefaultImpl.LJFF().getJsSdkVersion(HostAppInfoUtil.getHostApplication());
            if (jsSdkVersion != null) {
                map2.put("jssdk", jsSdkVersion);
            }
            NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
            if (cityBeanLIZ != null) {
                String code = cityBeanLIZ.getCode();
                String str = "";
                if (code == null) {
                    code = "";
                }
                map2.put("city_code", code);
                String str2 = cityBeanLIZ.countryCode;
                if (str2 != null) {
                    str = str2;
                }
                map2.put("country_code", str);
            }
            b = map2;
            Intrinsics.checkNotNull(map2);
            map = map2;
        }
        linkedHashMap.put("visible_param", map);
        alienCardTemplateManager.LJ("minigame", i, i, interfaceC1659530tB6LIZIZ, linkedHashMap, new InterfaceC1676680tcl() { // from class: X.1CZx
            @Override // X.InterfaceC1676680tcl
            public final void LJIIIIZZ(C1030540cob result) {
                Intrinsics.checkNotNullParameter(result, "result");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("request feed card error: code: ");
                sb3.append(result.LIZ);
                sb3.append(" message: ");
                sb3.append(result.LIZIZ);
                ALog.i("MglFeedCardFrequencyHandler", StringBuilderCache.release(sb3));
                InterfaceC1659530tB6 interfaceC1659530tB62 = MglFeedCardStore.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("request feed card error: code: ");
                sb4.append(result.LIZ);
                sb4.append(" message: ");
                sb4.append(result.LIZIZ);
                MglFeedCardStore.LIZ(StringBuilderCache.release(sb4));
                if (MglFeedCardStore.LIZLLL == 0) {
                    MglFeedCardStore.LIZLLL = i2;
                }
                MglFeedCardStore.LIZLLL++;
                MglFeedCardResult mglFeedCardResult = new MglFeedCardResult(0, 0, "", null, null, 0, 0);
                mglFeedCardResult.setCode(1);
                mglFeedCardResult.setErrNo(result.LIZ);
                mglFeedCardResult.setErrMsg(result.LIZIZ);
                mglFeedCardResult.setFeedCount(MglFeedCardStore.LJFF);
                mglFeedCardResult.setShowNum(MglFeedCardStore.LJ);
                C2236531CYu.a.onFeedDynamicRequestResult(mglFeedCardResult);
            }

            @Override // X.InterfaceC1676680tcl
            public final void LIZ(C1030540cob result) {
                LogPbBean logPb;
                List<Aweme> awemeList;
                String aid;
                Aweme aweme;
                Aweme aweme2;
                FeedEventCardInfo feedEventCardInfo;
                FeedCardTemplateInfo feedCardTemplateInfo;
                String str3;
                Intrinsics.checkNotNullParameter(result, "result");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("request feed card success; code: ");
                sb3.append(result.LIZ);
                sb3.append(" message: ");
                sb3.append(result.LIZIZ);
                ALog.i("MglFeedCardFrequencyHandler", StringBuilderCache.release(sb3));
                InterfaceC1659530tB6 interfaceC1659530tB62 = MglFeedCardStore.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("request feed card success; code: ");
                sb4.append(result.LIZ);
                sb4.append(" message: ");
                sb4.append(result.LIZIZ);
                MglFeedCardStore.LIZ(StringBuilderCache.release(sb4));
                if (MglFeedCardStore.LIZLLL == 0) {
                    MglFeedCardStore.LIZLLL = i2;
                }
                MglFeedCardStore.LIZLLL += i2;
                JSONObject jSONObject = null;
                Aweme aweme3 = null;
                MglFeedCardResult mglFeedCardResult = new MglFeedCardResult(0, 0, "", null, null, 0, 0);
                if (result.LIZ == 1) {
                    mglFeedCardResult.setCode(0);
                } else {
                    mglFeedCardResult.setCode(1);
                }
                AlienCardFetchResponse alienCardFetchResponse = result.LIZJ;
                String imprId = null;
                if (alienCardFetchResponse != null) {
                    List<Aweme> awemeList2 = alienCardFetchResponse.getAwemeList();
                    if (awemeList2 != null && (aweme2 = awemeList2.get(0)) != null && (feedEventCardInfo = aweme2.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str3 = feedCardTemplateInfo.serverData) != null) {
                        jSONObject = new JSONObject(str3);
                    }
                    mglFeedCardResult.setOriginData(jSONObject);
                    ConcurrentHashMap<String, Pair<Integer, Integer>> concurrentHashMap = MglFeedCardStore.LJI;
                    List<Aweme> awemeList3 = alienCardFetchResponse.getAwemeList();
                    if (awemeList3 == null || (aweme = awemeList3.get(0)) == null || (aid = aweme.getAid()) == null) {
                        aid = "";
                    }
                    concurrentHashMap.put(aid, new Pair<>(Integer.valueOf(MglFeedCardStore.LIZJ), Integer.valueOf(MglFeedCardStore.LJ)));
                }
                if (mglFeedCardResult.getOriginData() != null) {
                    AlienCardFetchResponse alienCardFetchResponse2 = result.LIZJ;
                    if (alienCardFetchResponse2 != null && (awemeList = alienCardFetchResponse2.getAwemeList()) != null) {
                        aweme3 = awemeList.get(0);
                    }
                    AlienCardFetchResponse alienCardFetchResponse3 = result.LIZJ;
                    if (alienCardFetchResponse3 != null && (logPb = alienCardFetchResponse3.getLogPb()) != null) {
                        imprId = logPb.getImprId();
                    }
                    MglFeedCardResultKt.buildFeedInfo(mglFeedCardResult, aweme3, imprId);
                }
                mglFeedCardResult.setErrNo(result.LIZ);
                mglFeedCardResult.setErrMsg("success");
                mglFeedCardResult.setFeedCount(MglFeedCardStore.LJFF);
                mglFeedCardResult.setShowNum(MglFeedCardStore.LJ);
                C2236531CYu.a.onFeedDynamicRequestResult(mglFeedCardResult);
            }
        }, null);
    }
}
