package Y;

import X.AbstractC1184630gp8;
import X.C1165870gKs;
import X.C1165890gKu;
import X.C1165900gKv;
import X.C1166410gLk;
import X.C1166910gMY;
import X.C1166920gMZ;
import X.C1167040gMl;
import X.C1167060gMn;
import X.C1167080gMp;
import X.C1167100gMr;
import X.C1168140gOX;
import X.C1170830gSs;
import X.C1172020gUn;
import X.C1200500hEj;
import X.C1205530hMq;
import X.C1205550hMs;
import X.C1205590hMw;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.helper.SugDataRepository;
import com.ss.android.ugc.aweme.discover.model.SearchSugResponse;
import com.ss.android.ugc.aweme.discover.model.request.SearchSugRequest;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.ai.data.AiPerformanceMobTrigger;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ACallableS59S0300000_26 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS59S0300000_26 aCallableS59S0300000_26) {
        return ((AbstractC1184630gp8) aCallableS59S0300000_26.l0).J0(RequestType.LOAD_MORE, (Map) aCallableS59S0300000_26.l1, (C1172020gUn) aCallableS59S0300000_26.l2, null);
    }

    public static final Object call$3(ACallableS59S0300000_26 aCallableS59S0300000_26) {
        ((SearchResultActivity) aCallableS59S0300000_26.l0).t4((SearchResultParam) aCallableS59S0300000_26.l1, (Aweme) aCallableS59S0300000_26.l2, "order_center");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS59S0300000_26 aCallableS59S0300000_26) throws Exception {
        boolean zLJIIJJI;
        SearchEnterParam searchEnterParam = ((C1167040gMl) aCallableS59S0300000_26.l2).a.c;
        if (!C1167080gMp.LJ) {
            zLJIIJJI = false;
        } else {
            if (Intrinsics.areEqual(C1167080gMp.LIZ.LIZLLL(), "all")) {
                zLJIIJJI = true;
            } else {
                zLJIIJJI = C1168140gOX.LJIIJJI(searchEnterParam);
                if (zLJIIJJI) {
                }
            }
            C1170830gSs.LIZJ(C1167080gMp.LIZ.LIZJ());
        }
        try {
            SearchSugRequest searchSugRequest = (SearchSugRequest) ((Object[]) aCallableS59S0300000_26.l0)[0];
            searchSugRequest.generalSearchRequestParamsJson = ((C1167040gMl) aCallableS59S0300000_26.l2).a.e;
            String str = searchSugRequest.keyword;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            if (!((C1166410gLk) aCallableS59S0300000_26.l1).LIZJ) {
                C1167060gMn c1167060gMnLIZ = C1166910gMY.LIZ(str);
                c1167060gMnLIZ.getClass();
                C1167060gMn c1167060gMn = C1166920gMZ.LIZ;
                if (!Intrinsics.areEqual(c1167060gMnLIZ, c1167060gMn)) {
                    c1167060gMnLIZ.LIZJ = System.currentTimeMillis();
                }
                C1167100gMr c1167100gMrLIZ = C1165900gKv.LIZ(str);
                c1167100gMrLIZ.getClass();
                if (!Intrinsics.areEqual(c1167100gMrLIZ, C1165890gKu.LIZ) && c1167100gMrLIZ.LIZJ == 0) {
                    c1167100gMrLIZ.LIZJ = System.currentTimeMillis();
                }
                Lazy lazy = SugDataRepository.LIZ;
                C1165870gKs c1165870gKs = ((C1167040gMl) aCallableS59S0300000_26.l2).a;
                SearchSugResponse searchSugResponse = SugDataRepository.LIZ(searchSugRequest, c1165870gKs.c, (C1166410gLk) aCallableS59S0300000_26.l1, c1165870gKs.g.hashCode()).LIZ;
                C1166410gLk c1166410gLk = (C1166410gLk) aCallableS59S0300000_26.l1;
                if (!c1166410gLk.LIZJ) {
                    searchSugResponse.a = str;
                    searchSugResponse.c = searchSugRequest.source;
                    searchSugResponse.b = c1166410gLk;
                    ((C1167040gMl) aCallableS59S0300000_26.l2).a.LJJJJL(searchSugResponse, str);
                    if (!Intrinsics.areEqual(c1167060gMnLIZ, c1167060gMn)) {
                        c1167060gMnLIZ.LIZLLL = System.currentTimeMillis();
                    }
                    if (!Intrinsics.areEqual(c1167060gMnLIZ, c1167060gMn)) {
                        c1167060gMnLIZ.LJ = searchSugResponse;
                    }
                    c1167060gMnLIZ.LJI = searchSugResponse.serverTimeCost;
                    if (zLJIIJJI) {
                        String str2 = C1170830gSs.LIZ;
                        C1170830gSs.LJFF(Process.myTid());
                    }
                    return searchSugResponse;
                }
                throw new CancellationException();
            }
            throw new CancellationException();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.pre.SearchSugPresenter$1$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            if (zLJIIJJI) {
                String str3 = C1170830gSs.LIZ;
                C1170830gSs.LJFF(Process.myTid());
            }
            throw e;
        }
    }

    public static final Object call$0(ACallableS59S0300000_26 aCallableS59S0300000_26) {
        try {
            Collection<AiCardRenderInfo> collectionValues = ((C1205590hMw) aCallableS59S0300000_26.l0).LIZJ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            AiPerformanceMobTrigger aiPerformanceMobTrigger = (AiPerformanceMobTrigger) aCallableS59S0300000_26.l2;
            C1205590hMw c1205590hMw = (C1205590hMw) aCallableS59S0300000_26.l0;
            for (AiCardRenderInfo aiCardRenderInfo : collectionValues) {
                if (aiPerformanceMobTrigger != null && !C1205550hMs.LIZJ(aiCardRenderInfo.getTs_card_render_done())) {
                    aiCardRenderInfo.setTs_card_render_done(aiCardRenderInfo.getTsCardRenderDoneLocal());
                }
                if (!aiCardRenderInfo.getHasReported() && (aiCardRenderInfo.getTs_card_render_done() != null || aiCardRenderInfo.getCard_render_status() == 2 || aiCardRenderInfo.getCard_render_status() == 5)) {
                    Intrinsics.checkNotNull(aiCardRenderInfo);
                    C1205550hMs.LJFF(c1205590hMw, aiCardRenderInfo);
                }
            }
            C1205590hMw c1205590hMw2 = (C1205590hMw) aCallableS59S0300000_26.l0;
            AiStatusRecordInfo aiStatusRecordInfo = c1205590hMw2.LIZ;
            ConcurrentHashMap<String, AiCardRenderInfo> concurrentHashMap = c1205590hMw2.LIZJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, AiCardRenderInfo> entry : concurrentHashMap.entrySet()) {
                if (entry.getValue().getNeedMerge()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            C1205550hMs.LIZLLL(aiStatusRecordInfo, linkedHashMap);
            C1205590hMw c1205590hMw3 = (C1205590hMw) aCallableS59S0300000_26.l0;
            AiStatusRecordInfo aiStatusRecordInfo2 = c1205590hMw3.LIZ;
            aiStatusRecordInfo2.setEnter_from(c1205590hMw3.LIZLLL);
            aiStatusRecordInfo2.setEnter_from_second(c1205590hMw3.LJ);
            aiStatusRecordInfo2.setPage_name(c1205590hMw3.LJIIIZ);
            String search_id = c1205590hMw3.LJI;
            if (search_id == null) {
                search_id = c1205590hMw3.LIZ.getSearch_id();
            }
            aiStatusRecordInfo2.setRequest_id(search_id);
            aiStatusRecordInfo2.setSearch_source(c1205590hMw3.LJFF);
            aiStatusRecordInfo2.setNetwork_status(Integer.valueOf(TTNetInit.getEffectiveConnectionType()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ai_chat_monitor", C1205530hMq.LIZ(((C1205590hMw) aCallableS59S0300000_26.l0).LIZ, (AiCardClientDataHolder) aCallableS59S0300000_26.l1), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiChatMonitorDataKt", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiChatMonitorDataKt$realSend$1", "call", "()V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.dat.mon.AiChatMonitorDataKt$realSend$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            SearchTool.LIZLLL(e);
            C1200500hEj.LIZ("AiChatMonitorData sendMob error " + e);
        }
        ((C1205590hMw) aCallableS59S0300000_26.l0).LJIIJJI = true;
        ConcurrentHashSet<AiCardRenderInfo> concurrentHashSet = ((C1205590hMw) aCallableS59S0300000_26.l0).LJIIL;
        ArrayList arrayList = new ArrayList();
        Iterator<AiCardRenderInfo> it = concurrentHashSet.iterator();
        while (it.hasNext()) {
            AiCardRenderInfo next = it.next();
            if (!next.getHasReported()) {
                arrayList.add(next);
            }
        }
        C1205590hMw c1205590hMw4 = (C1205590hMw) aCallableS59S0300000_26.l0;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AiCardRenderInfo aiCardRenderInfo2 = (AiCardRenderInfo) it2.next();
            Intrinsics.checkNotNull(aiCardRenderInfo2);
            C1205550hMs.LJFF(c1205590hMw4, aiCardRenderInfo2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$4(Y.ACallableS59S0300000_26 r30) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS59S0300000_26.call$4(Y.ACallableS59S0300000_26):java.lang.Object");
    }

    public ACallableS59S0300000_26(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l0 = obj2;
        this.l1 = obj3;
    }
}
