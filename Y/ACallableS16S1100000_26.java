package Y;

import X.C1169560gQp;
import X.C1169580gQr;
import X.C1226430huY;
import X.C1231630i2w;
import X.C2218291BlA;
import X.C858760Xfj;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.caption.LinkMatch;
import com.ss.android.ugc.aweme.search.caption.MatchInfo;
import com.ss.android.ugc.aweme.search.mob.CaptionShowMobEvent;
import com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ACallableS16S1100000_26 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS16S1100000_26 aCallableS16S1100000_26) {
        ((C858760Xfj) aCallableS16S1100000_26.l1).LJJIJIL(aCallableS16S1100000_26.s0);
        return null;
    }

    public static final Object call$2(ACallableS16S1100000_26 aCallableS16S1100000_26) {
        ((C1226430huY) aCallableS16S1100000_26.l1).LJJIIJ(aCallableS16S1100000_26.s0);
        return null;
    }

    public static final Object call$5(ACallableS16S1100000_26 aCallableS16S1100000_26) {
        ((C858760Xfj) aCallableS16S1100000_26.l1).LJJIJIL(aCallableS16S1100000_26.s0);
        return null;
    }

    public static final Object call$1(ACallableS16S1100000_26 aCallableS16S1100000_26) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(((DMTJsBridge) aCallableS16S1100000_26.l1).getWebView().getContext(), aCallableS16S1100000_26.s0, 1));
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS16S1100000_26 aCallableS16S1100000_26) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        ISchemaData iSchemaData = (ISchemaData) aCallableS16S1100000_26.l1;
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        c2218291BlA.getClass();
        C2218291BlA.LIZLLL(iSchemaData, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_from", "web_reader");
        eventMapBuilderNewBuilder.appendParam("module_name", aCallableS16S1100000_26.s0);
        eventMapBuilderNewBuilder.appendParam("page_name", "web_reader");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("web_novel_module_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobWebNovelModuleShow$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS16S1100000_26 aCallableS16S1100000_26) {
        LinkMatch linkMatch;
        List<MatchInfo> matchInfoList;
        String aid;
        Aweme aweme = (Aweme) aCallableS16S1100000_26.l1;
        if (aweme != null && !aweme.isAd() && (linkMatch = ((Aweme) aCallableS16S1100000_26.l1).getLinkMatch()) != null && (matchInfoList = linkMatch.getMatchInfoList()) != null) {
            String str = aCallableS16S1100000_26.s0;
            Aweme aweme2 = (Aweme) aCallableS16S1100000_26.l1;
            for (MatchInfo matchInfo : matchInfoList) {
                String str2 = matchInfo.query;
                if (str2 != null && str2.length() != 0) {
                    CaptionShowMobEvent captionShowMobEvent = new CaptionShowMobEvent();
                    captionShowMobEvent.LJJI("caption_type", "caption");
                    captionShowMobEvent.LJJI("video_source", "movie");
                    Intrinsics.checkNotNull(captionShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
                    captionShowMobEvent.LJJIJIIJI(str);
                    captionShowMobEvent.LJJZ(matchInfo.query);
                    String authorUid = null;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    captionShowMobEvent.LJJIJIL(aid);
                    if (aweme2 != null) {
                        authorUid = aweme2.getAuthorUid();
                    }
                    captionShowMobEvent.LJJIFFI(authorUid);
                    captionShowMobEvent.post();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS16S1100000_26 aCallableS16S1100000_26) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", aCallableS16S1100000_26.s0));
        for (Map.Entry entry : ((Map) aCallableS16S1100000_26.l1).entrySet()) {
            C1169580gQr c1169580gQr = (C1169580gQr) entry.getKey();
            C1169560gQp c1169560gQp = (C1169560gQp) entry.getValue();
            String str = c1169580gQr.LIZJ;
            if (str != null) {
                mapMutableMapOf.put("log_id", c1169560gQp.LIZJ);
                SearchApi.RealApi realApiLIZ = SearchApi.LIZ();
                SearchIntermediatePrefetcher searchIntermediatePrefetcher = SearchIntermediatePrefetcher.LIZIZ;
                realApiLIZ.postAsTask(str, SearchIntermediatePrefetcher.LIZIZ(c1169580gQr.LIZLLL, mapMutableMapOf));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS16S1100000_26 aCallableS16S1100000_26) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_tab_change", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", ((C1231630i2w) aCallableS16S1100000_26.l1).LIZJ), TuplesKt.to("click_method", aCallableS16S1100000_26.s0), TuplesKt.to("enter_method", ((C1231630i2w) aCallableS16S1100000_26.l1).LIZ), TuplesKt.to("interest_label", ((C1231630i2w) aCallableS16S1100000_26.l1).LIZLLL), TuplesKt.to("process_id", ((C1231630i2w) aCallableS16S1100000_26.l1).LJI.getProcessId())), "com.ss.android.ugc.aweme.interest.mob.InterestMobHelper", "com.ss.android.ugc.aweme.interest.mob.InterestMobHelper$mobFeedClientTabChange$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS16S1100000_26(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
