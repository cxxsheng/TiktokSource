package X;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.trade.goods.net.dynamic.DynamicRequest;
import com.ss.android.ugc.aweme.trade.goods.net.dynamic.DynamicRequestApi;
import com.ss.android.ugc.aweme.trade.goods.net.dynamic.Status;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.16OF, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16OF implements InterfaceC20813116Pu {
    public final C16OE[] LIZ;
    public final CompositeDisposable LIZIZ;
    public Map<String, String> LIZJ;
    public final C1915920zqd<C963550b4Y> LIZLLL;

    @Override // X.InterfaceC20813116Pu
    public final C1915920zqd<C963550b4Y> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC20813116Pu
    public final void cancel() {
        this.LIZIZ.clear();
    }

    public C16OF(C16OE[] protocol) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.LIZ = protocol;
        this.LIZIZ = new CompositeDisposable();
        this.LIZLLL = new C1915920zqd<>();
    }

    @Override // X.InterfaceC20813116Pu
    public final boolean LIZ(String str) {
        String queryParameter;
        String strLIZJ;
        String strLIZIZ;
        C16OE c16oe = null;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            HashMap<String, String> map = AnonymousClass0221.LIZ;
            if (map.containsKey(str)) {
                queryParameter = map.get(str);
            } else {
                queryParameter = Uri.parse(str).getQueryParameter("channel");
            }
        } else {
            queryParameter = null;
        }
        String strLIZ = AnonymousClass0221.LIZ(str);
        C16OE[] c16oeArr = this.LIZ;
        int length = c16oeArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            C16OE c16oe2 = c16oeArr[i];
            if (c16oe2 != null) {
                strLIZJ = c16oe2.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (Intrinsics.areEqual(strLIZJ, queryParameter)) {
                if (c16oe2 != null) {
                    strLIZIZ = c16oe2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (Intrinsics.areEqual(strLIZIZ, strLIZ)) {
                    c16oe = c16oe2;
                    break;
                }
            }
            i++;
        }
        return C16OC.LIZ(c16oe, this.LIZJ);
    }

    @Override // X.InterfaceC20813116Pu
    public final void LIZJ(final InterfaceC1918100zu9 goodsDetailBizContext, String uuid, String sessionId, HashMap<String, String> map, Function0<? extends Map<String, String>> gdRequestParams) throws Throwable {
        String strLJIIJ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(goodsDetailBizContext, "goodsDetailBizContext");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(gdRequestParams, "gdRequestParams");
        this.LIZJ = goodsDetailBizContext.getInfo().b1;
        for (final C16OE c16oe : this.LIZ) {
            if (C16OC.LIZ(c16oe, this.LIZJ) && c16oe != null && (strLJIIJ = c16oe.LJIIJ()) != null && !StringsKt__StringsKt.isBlank(strLJIIJ) && (strLIZIZ = c16oe.LIZIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
                final Map<String, String> params = C1511770pKm.LIZ(c16oe, sessionId, map, gdRequestParams);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C1511770pKm.LIZ = null;
                SingleObserver<? super Object> singleObserver = new SingleObserver<Object>() { // from class: X.16OI
                    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Long] */
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        TraceEvent.instant("GoodsDetail", "preRequestInDetailStart");
                        objectRef.element = Long.valueOf(SystemClock.elapsedRealtime());
                        this.LIZIZ.add(d);
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(Object t2) {
                        Map<String, C16OK> map2;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        HashMap map3 = new HashMap();
                        C16OF c16of = this;
                        C16OE c16oe2 = c16oe;
                        C963550b4Y value = c16of.LIZLLL.getValue();
                        if (value != null && (map2 = value.LIZ) != null) {
                            map3.putAll(map2);
                        }
                        String strLIZIZ2 = c16oe2.LIZIZ();
                        Intrinsics.checkNotNull(strLIZIZ2);
                        map3.put(strLIZIZ2, new C16OK(Status.SUCCESS, t2));
                        TraceEvent.instant("GoodsDetail", "preRequestInDetailEnd");
                        if (objectRef.element != null && C1511770pKm.LIZ != null) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            Long l = objectRef.element;
                            Intrinsics.checkNotNull(l);
                            long jLongValue = jElapsedRealtime - l.longValue();
                            Long l2 = C1511770pKm.LIZ;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("server_task_duration", l2);
                            eventMapBuilderNewBuilder.appendParam("total_request_duration", jLongValue);
                            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                            C1002310c54.LIZJ("goodsdetail_onestep_request_cost", mapBuilder);
                        }
                        this.LIZLLL.postValue(new C963550b4Y(map3));
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Map<String, C16OK> map2;
                        Intrinsics.checkNotNullParameter(e, "e");
                        HashMap map3 = new HashMap();
                        C16OF c16of = this;
                        C16OE c16oe2 = c16oe;
                        C963550b4Y value = c16of.LIZLLL.getValue();
                        if (value != null && (map2 = value.LIZ) != null) {
                            map3.putAll(map2);
                        }
                        String strLIZIZ2 = c16oe2.LIZIZ();
                        Intrinsics.checkNotNull(strLIZIZ2);
                        map3.put(strLIZIZ2, new C16OK(Status.FAILURE, null));
                        this.LIZLLL.postValue(new C963550b4Y(map3));
                        goodsDetailBizContext.g1().LLLZZIL().LJFF("request_common_error", Log.getStackTraceString(e), MapsKt__MapsKt.mapOf(TuplesKt.to("api_path", c16oe.LJIIJ()), TuplesKt.to("request_params", params.toString()), TuplesKt.to("response_body", C02A9.LIZJ(e))));
                    }
                };
                DynamicRequest dynamicRequest = new DynamicRequest(false);
                if (Intrinsics.areEqual(c16oe.LJIIIIZZ(), "POST")) {
                    String strLJIIJ2 = c16oe.LJIIJ();
                    Intrinsics.checkNotNull(strLJIIJ2);
                    dynamicRequest.LIZ(strLJIIJ2, params).subscribe(singleObserver);
                } else {
                    String url = c16oe.LJIIJ();
                    Intrinsics.checkNotNull(url);
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(params, "params");
                    DynamicRequestApi.LIZ.getClass();
                    Single<Object> singleObserveOn = C1908590zeo.LIZ(false).getDynamicApiData(url, params).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                    Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
                    singleObserveOn.subscribe(singleObserver);
                }
            }
        }
    }
}
