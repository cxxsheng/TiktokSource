package X;

import android.os.SystemClock;
import android.util.Log;
import com.bytedance.locallife.pdp.net.dynamic.DynamicRequest;
import com.bytedance.locallife.pdp.net.dynamic.DynamicRequestApi;
import com.bytedance.locallife.pdp.net.dynamic.Status;
import com.lynx.tasm.base.TraceEvent;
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

/* renamed from: X.16OG, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16OG implements C16PC {
    public final C16OE[] LIZ;
    public final CompositeDisposable LIZIZ;
    public Map<String, String> LIZJ;
    public final C1915930zqe<C963540b4X> LIZLLL;

    @Override // X.C16PC
    public final C1915930zqe<C963540b4X> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.C16PC
    public final void cancel() {
        this.LIZIZ.clear();
    }

    public C16OG(C16OE[] protocol) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.LIZ = protocol;
        this.LIZIZ = new CompositeDisposable();
        this.LIZLLL = new C1915930zqe<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0024 -> B:12:0x002f). Please report as a decompilation issue!!! */
    @Override // X.C16PC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.String r9) {
        /*
            r8 = this;
            r5 = 0
            if (r9 == 0) goto L2f
            boolean r0 = kotlin.text.StringsKt.isBlank(r9)     // Catch: java.lang.Throwable -> L23
            if (r0 != 0) goto L2f
            java.util.HashMap<java.lang.String, java.lang.String> r1 = X.AnonymousClass0220.LIZ     // Catch: java.lang.Throwable -> L23
            boolean r0 = r1.containsKey(r9)     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L18
            java.lang.Object r0 = r1.get(r9)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L23
            goto L30
        L18:
            android.net.Uri r1 = android.net.Uri.parse(r9)     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = "channel"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L23
            goto L30
        L23:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.pd.ut.goo33"
            java.lang.String r0 = "gcha2fsc"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L2f:
            r0 = r5
        L30:
            java.lang.String r7 = X.AnonymousClass0220.LIZ(r9)
            X.16OE[] r6 = r8.LIZ
            int r4 = r6.length
            r3 = 0
        L38:
            if (r3 >= r4) goto L55
            r2 = r6[r3]
            if (r2 == 0) goto L61
            java.lang.String r1 = r2.LIZJ()
        L42:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r1 == 0) goto L5e
            if (r2 == 0) goto L5c
            java.lang.String r1 = r2.LIZIZ()
        L4e:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r1 == 0) goto L5e
            r5 = r2
        L55:
            java.util.Map<java.lang.String, java.lang.String> r0 = r8.LIZJ
            boolean r0 = X.C16OD.LIZ(r5, r0)
            return r0
        L5c:
            r1 = r5
            goto L4e
        L5e:
            int r3 = r3 + 1
            goto L38
        L61:
            r1 = r5
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16OG.LIZ(java.lang.String):boolean");
    }

    @Override // X.C16PC
    public final void LIZJ(final InterfaceC1916910zsE goodsDetailBizContext, String uuid, String sessionId, HashMap<String, String> map, Function0<? extends Map<String, String>> gdRequestParams) throws Throwable {
        String strLJIIJ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(goodsDetailBizContext, "goodsDetailBizContext");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(gdRequestParams, "gdRequestParams");
        this.LIZJ = goodsDetailBizContext.getInfo().g1;
        for (final C16OE c16oe : this.LIZ) {
            if (C16OD.LIZ(c16oe, this.LIZJ) && c16oe != null && (strLJIIJ = c16oe.LJIIJ()) != null && !StringsKt__StringsKt.isBlank(strLJIIJ) && (strLIZIZ = c16oe.LIZIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
                final Map<String, String> params = C1511780pKn.LIZ(c16oe, sessionId, map, gdRequestParams);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                SingleObserver<? super Object> singleObserver = new SingleObserver<Object>() { // from class: X.16OH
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
                        Map<String, C16OJ> map2;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        HashMap map3 = new HashMap();
                        C16OG c16og = this;
                        C16OE c16oe2 = c16oe;
                        C963540b4X value = c16og.LIZLLL.getValue();
                        if (value != null && (map2 = value.LIZ) != null) {
                            map3.putAll(map2);
                        }
                        String strLIZIZ2 = c16oe2.LIZIZ();
                        Intrinsics.checkNotNull(strLIZIZ2);
                        map3.put(strLIZIZ2, new C16OJ(Status.SUCCESS, t2));
                        TraceEvent.instant("GoodsDetail", "preRequestInDetailEnd");
                        if (objectRef.element != null && C1511780pKn.LIZ != null) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            Long l = objectRef.element;
                            Intrinsics.checkNotNull(l);
                            long jLongValue = jElapsedRealtime - l.longValue();
                            Long l2 = C1511780pKn.LIZ;
                            C1909230zfq c1909230zfq = new C1909230zfq();
                            c1909230zfq.LIZJ(l2, "server_task_duration");
                            c1909230zfq.LIZIZ(jLongValue, "total_request_duration");
                            Map<String, String> map4 = c1909230zfq.LIZ;
                            Intrinsics.checkNotNullExpressionValue(map4, "newBuilder()\n           …               .builder()");
                            C1015280cPz.LIZJ("goodsdetail_onestep_request_cost", map4);
                        }
                        this.LIZLLL.postValue(new C963540b4X(map3));
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Map<String, C16OJ> map2;
                        Intrinsics.checkNotNullParameter(e, "e");
                        HashMap map3 = new HashMap();
                        C16OG c16og = this;
                        C16OE c16oe2 = c16oe;
                        C963540b4X value = c16og.LIZLLL.getValue();
                        if (value != null && (map2 = value.LIZ) != null) {
                            map3.putAll(map2);
                        }
                        String strLIZIZ2 = c16oe2.LIZIZ();
                        Intrinsics.checkNotNull(strLIZIZ2);
                        map3.put(strLIZIZ2, new C16OJ(Status.FAILURE, null));
                        this.LIZLLL.postValue(new C963540b4X(map3));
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
                    Single<Object> singleObserveOn = C1908310zeM.LIZ(false).getDynamicApiData(url, params).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                    Intrinsics.checkNotNullExpressionValue(singleObserveOn, "DynamicRequestApi\n      …dSchedulers.mainThread())");
                    singleObserveOn.subscribe(singleObserver);
                }
            }
        }
    }
}
