package Y;

import X.C0Z0A;
import X.C0Z0T;
import X.C0ZJR;
import X.C1176270gbe;
import X.C1181120gjT;
import X.C365501Ni;
import X.C895310Yxa;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ACallableS24S1200000_21 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS24S1200000_21 aCallableS24S1200000_21) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lottieFailException", String.valueOf((Exception) aCallableS24S1200000_21.l1));
            jSONObject.put("lottieFailMsg", aCallableS24S1200000_21.s0);
            TerminalMonitor.monitorStatusRate("search_commodity_free_order_lottie", 0, EventJsonBuilder.fromJSONObject(jSONObject).build());
            ((C0Z0T) aCallableS24S1200000_21.l2).getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lottieFailMsg ");
            sb.append(aCallableS24S1200000_21.s0);
            sb.append(" lottieFailException ");
            sb.append((Exception) aCallableS24S1200000_21.l1);
            C1181120gjT.LIZJ("SearchCommodityFreeOrder_Lottie", StringBuilderCache.release(sb), null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.SearchCommodityFreeOrder$monitorLottieFail$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ((C0Z0T) aCallableS24S1200000_21.l2).getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("monitorLottieFail ");
            sb2.append(e);
            C1181120gjT.LIZJ("SearchCommodityFreeOrder_Lottie", StringBuilderCache.release(sb2), null);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS24S1200000_21 aCallableS24S1200000_21) throws Throwable {
        String strLJJJJZ;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        String strLJIL = null;
        if (ecommerceServiceLIZIZ != null) {
            strLJJJJZ = ecommerceServiceLIZIZ.LJJJJZ(((SearchGridCommodityFragment) aCallableS24S1200000_21.l1).getContext());
        } else {
            strLJJJJZ = null;
        }
        String str = C1176270gbe.LJIILL;
        C0ZJR c0zjrFX = ((SearchGridCommodityFragment) aCallableS24S1200000_21.l1).fX();
        if (c0zjrFX != null) {
            strLJIL = c0zjrFX.LJIL();
        }
        C0Z0A.LJFF(strLJJJJZ, str, strLJIL, aCallableS24S1200000_21.s0);
        String str2 = SearchApi.LIZ;
        Map<String, String> map = (Map) aCallableS24S1200000_21.l2;
        Intrinsics.checkNotNullParameter(map, "map");
        try {
            Single.fromObservable(SearchApi.LIZ().searchFeelGoodEntranceReport(map)).subscribeOn(Schedulers.io()).subscribe(new SingleObserver<C365501Ni>() { // from class: X.0Yyi
                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C365501Ni reportResponse) {
                    Intrinsics.checkNotNullParameter(reportResponse, "reportResponse");
                }
            });
            return Unit.INSTANCE;
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.SearchApi", "searchFeelGoodEntranceReportObservable", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS24S1200000_21(Object obj, SearchGridCommodityFragment searchGridCommodityFragment, String str, Map<String, String> map) {
        this.$t = map;
        this.l1 = obj;
        this.s0 = searchGridCommodityFragment;
        this.l2 = str;
    }
}
