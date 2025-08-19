package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimizeII;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentLoadDataAvailableExperiment;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0tk6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1681230tk6 extends QViewModel {
    public final MutableSharedFlow<C1693640u47> a = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public final NextLiveData<C1693640u47> b = new NextLiveData<>();
    public final NextLiveData<C1694240u55> c = new NextLiveData<>();
    public final NextLiveData<C1693640u47> d = new NextLiveData<>();
    public final NextLiveData<C1693640u47> e = new NextLiveData<>();
    public final NextLiveData<C1693980u4f> f = new NextLiveData<>();
    public final MutableLiveData<C1681050tjo> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final MutableLiveData<Boolean> i = new MutableLiveData<>(Boolean.TRUE);
    public final MutableLiveData<C1355740lH7> j = new MutableLiveData<>(new C1355740lH7("no", true, false));
    public final String k;
    public boolean l;

    public boolean Zk1(Aweme aweme) {
        return false;
    }

    public C1681230tk6() {
        new MutableLiveData(new C2079107yU());
        this.k = "AbsChargeRefreshVM";
    }

    public static boolean al1(C1693640u47 c1693640u47, FeedParam feedParam) {
        String eventType;
        C1692850u2q c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ();
        if (c1692850u2qLIZ != null && c1692850u2qLIZ.LIZJ() && c1693640u47 != null && !Intrinsics.areEqual(c1693640u47.LJI, Boolean.TRUE) && c1693640u47 != null && c1693640u47.LIZJ == VideoType.SERIES.getType()) {
            if (feedParam != null) {
                eventType = feedParam.getEventType();
            } else {
                eventType = null;
            }
            if (Intrinsics.areEqual(eventType, "playlet") && (c1693640u47.LIZLLL == OrderType.MULTIPLE_CONTENT.getType() || c1693640u47.LIZLLL == OrderType.ALL_CONTENT.getType())) {
                return false;
            }
        }
        return true;
    }

    public Object cl1(Aweme aweme, String str, Continuation continuation) {
        String playSlideMethod;
        String playletFromGroupId;
        Aweme awemeQueryAweme = DetailFeedServiceImpl.LIZ().queryAweme(str, "", 0, GeckoXAdapter.INVALID_BUCKET_ID);
        String longVideoFromGroupId = null;
        if (awemeQueryAweme != null) {
            if (aweme != null) {
                playSlideMethod = aweme.getPlaySlideMethod();
            } else {
                playSlideMethod = null;
            }
            awemeQueryAweme.setPlaySlideMethod(playSlideMethod);
            if (aweme != null) {
                playletFromGroupId = aweme.getPlayletFromGroupId();
            } else {
                playletFromGroupId = null;
            }
            awemeQueryAweme.setPlayletFromGroupId(playletFromGroupId);
            if (aweme != null) {
                longVideoFromGroupId = aweme.getLongVideoFromGroupId();
            }
            awemeQueryAweme.setLongVideoFromGroupId(longVideoFromGroupId);
        }
        AwemeService.LJIJI().LLIIIZ(awemeQueryAweme);
        return awemeQueryAweme;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1681050tjo Yk1(boolean r9, com.ss.android.ugc.aweme.feed.model.Aweme r10, java.lang.Exception r11, com.ss.android.ugc.aweme.feed.param.FeedParam r12) {
        /*
            if (r9 == 0) goto L6f
            r3 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r3]
            java.lang.String r0 = "enter_from"
            java.lang.String r1 = "refresh_by_paid"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r8 = 0
            r2[r8] = r0
            java.lang.String r0 = "check_reason"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r7 = 1
            r2[r7] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)
            X.0u7J r2 = X.C1695620u7J.LIZIZ
            r2.LJIJI(r10, r0)
            X.0u4p r6 = X.C1694080u4p.LIZIZ
            r5 = 0
            if (r10 == 0) goto L7b
            java.lang.String r4 = r10.getSeriesId()
            long r0 = r10.getSeriesCurrentEpisode()
        L2f:
            boolean r0 = r6.LJIIIIZZ(r4, r0)
            if (r0 != 0) goto L41
            if (r10 == 0) goto L3b
            java.lang.String r5 = r10.getSeriesId()
        L3b:
            boolean r0 = r6.LIZJ(r5)
            if (r0 == 0) goto L6f
        L41:
            boolean r0 = r2.LJIIJJI(r10, r12)
            if (r0 == 0) goto L6f
            r0 = 3
            kotlin.Pair[] r4 = new kotlin.Pair[r0]
            java.lang.String r1 = "scene"
            java.lang.String r0 = "load_new_data"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r4[r8] = r0
            java.lang.String r1 = "error_name"
            java.lang.String r0 = "request_aweme_ak_error"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r4[r7] = r0
            java.lang.String r1 = "error_code"
            java.lang.String r0 = "303"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r4[r3] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r4)
            r2.LJIIL(r10, r12, r0)
        L6f:
            X.0tjo r0 = new X.0tjo
            r0.<init>()
            r0.LIZIZ = r10
            r0.LIZ = r9
            r0.LIZLLL = r11
            return r0
        L7b:
            r4 = r5
            r0 = 0
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1681230tk6.Yk1(boolean, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Exception, com.ss.android.ugc.aweme.feed.param.FeedParam):X.0tjo");
    }

    public final int bl1(String str, Aweme aweme, Aweme aweme2, Map<String, String> map, FeedParam feedParam, C1693640u47 c1693640u47, boolean z) {
        String str2;
        String str3 = ProfileManager.VERSION;
        String str4 = "";
        if (aweme2 != null) {
            Pair[] pairArr = new Pair[3];
            String requestId = aweme2.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            pairArr[0] = TuplesKt.to("request_id", requestId);
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            pairArr[1] = TuplesKt.to("target_aid", str2);
            if (!z) {
                str3 = "0";
            }
            pairArr[2] = TuplesKt.to("request_simple_data", str3);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (((Boolean) FeedPaymentLoadDataAvailableExperiment.LIZ.getValue()).booleanValue()) {
                if (map != null) {
                    mapMutableMapOf.putAll(map);
                }
                if (Zk1(aweme2)) {
                    C1695620u7J.LIZIZ.LJIIJ(aweme2, mapMutableMapOf);
                    return 0;
                }
                ALog.e(this.k, "queryAweme is not available for replacement conditions");
                if (al1(c1693640u47, feedParam)) {
                    mapMutableMapOf.put("error_msg", "request_aweme_pay_status_error");
                    if (str != null) {
                        str4 = str;
                    }
                    mapMutableMapOf.put("target_aid", str4);
                    C1695620u7J.LIZIZ.LJIIIIZZ(aweme2, mapMutableMapOf);
                }
                return 1;
            }
            C1695620u7J.LIZIZ.LJIIJ(aweme2, mapMutableMapOf);
            return 0;
        }
        ALog.e(this.k, "queryAweme is null");
        if (al1(c1693640u47, feedParam)) {
            Pair[] pairArr2 = new Pair[3];
            pairArr2[0] = TuplesKt.to("error_msg", "aweme_is_null");
            if (str != null) {
                str4 = str;
            }
            pairArr2[1] = TuplesKt.to("target_aid", str4);
            if (!z) {
                str3 = "0";
            }
            pairArr2[2] = TuplesKt.to("request_simple_data", str3);
            Map<String, String> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
            if (map != null) {
                mapMutableMapOf2.putAll(map);
            }
            C1695620u7J.LIZIZ.LJIIIIZZ(aweme, mapMutableMapOf2);
            return 2;
        }
        return 2;
    }
}
