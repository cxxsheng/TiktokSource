package X;

import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DVY, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DVY {
    public static IOrderSchema LIZ;
    public static IBuyNowQuery LIZIZ;
    public static String LIZJ;

    @JvmStatic
    public static final void LIZ(IOrderSchema iOrderSchema, BuyNowViewModel buyNowViewModel) {
        String queryParam;
        if (iOrderSchema != null) {
            LIZ = iOrderSchema;
        }
        if (buyNowViewModel != null) {
            C352460Dl3 c352460Dl3 = buyNowViewModel.a;
            LIZIZ = c352460Dl3.LIZ;
            LIZJ = c352460Dl3.LIZJ;
        }
        if (BuyNowPerformanceOpt.LJ()) {
            IOrderSchema iOrderSchema2 = LIZ;
            String queryParam2 = null;
            if (iOrderSchema2 != null) {
                queryParam = iOrderSchema2.getQueryParam("schema_diff_id");
            } else {
                queryParam = null;
            }
            IBuyNowQuery iBuyNowQuery = LIZIZ;
            if (iBuyNowQuery != null) {
                queryParam2 = iBuyNowQuery.getQueryParam("schema_diff_id");
            }
            if (queryParam != null && queryParam2 != null && Intrinsics.areEqual(queryParam, queryParam2)) {
                Completable.fromAction(new Action() { // from class: X.0DVX
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        Map mutableMap;
                        Map<String, String> allQueryParams;
                        String megaObjectJsonString;
                        IBuyNowQuery iBuyNowQuery2 = C0DVY.LIZIZ;
                        Map<String, String> allQueryParams2 = null;
                        if (iBuyNowQuery2 != null && (allQueryParams = iBuyNowQuery2.getAllQueryParams()) != null && (mutableMap = MapsKt__MapsKt.toMutableMap(allQueryParams)) != null) {
                            IBuyNowQuery iBuyNowQuery3 = C0DVY.LIZIZ;
                            if (iBuyNowQuery3 != null) {
                                megaObjectJsonString = iBuyNowQuery3.getMegaObjectJsonString();
                            } else {
                                megaObjectJsonString = null;
                            }
                            mutableMap.put("mega_object", megaObjectJsonString);
                        } else {
                            mutableMap = null;
                        }
                        IOrderSchema iOrderSchema3 = C0DVY.LIZ;
                        if (iOrderSchema3 != null) {
                            allQueryParams2 = iOrderSchema3.getAllQueryParams();
                        }
                        new EventActionImpl().LIZJ("schema_report", MapsKt__MapsKt.mapOf(TuplesKt.to("business", "buynow"), TuplesKt.to("location", "buy"), TuplesKt.to("in_schema", mutableMap), TuplesKt.to("out_schema", allQueryParams2), TuplesKt.to("log_id", C0DVY.LIZJ)));
                    }
                }).subscribeOn(AndroidSchedulers.mainThread()).subscribe();
                return;
            }
            return;
        }
        Completable.fromAction(new Action() { // from class: X.0DVW
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.functions.Action
            public final void run() {
                Map<String, String> allQueryParams;
                Map mutableMap;
                EventActionImpl eventActionImpl = new EventActionImpl();
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("business", "buynow");
                pairArr[1] = TuplesKt.to("location", "buy");
                IBuyNowQuery iBuyNowQuery2 = C0DVY.LIZIZ;
                String megaObjectJsonString = null;
                if (iBuyNowQuery2 != null && (allQueryParams = iBuyNowQuery2.getAllQueryParams()) != null && (mutableMap = MapsKt__MapsKt.toMutableMap(allQueryParams)) != 0) {
                    IBuyNowQuery iBuyNowQuery3 = C0DVY.LIZIZ;
                    if (iBuyNowQuery3 != null) {
                        megaObjectJsonString = iBuyNowQuery3.getMegaObjectJsonString();
                    }
                    mutableMap.put("mega_object", megaObjectJsonString);
                    megaObjectJsonString = mutableMap;
                }
                pairArr[2] = TuplesKt.to("in_schema", megaObjectJsonString);
                pairArr[3] = TuplesKt.to("log_id", C0DVY.LIZJ);
                eventActionImpl.LIZJ("schema_report", MapsKt__MapsKt.mapOf(pairArr));
            }
        }).subscribeOn(Schedulers.computation()).subscribe();
    }
}
