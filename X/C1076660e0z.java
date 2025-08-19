package X;

import android.os.Bundle;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.api.PromitionShareApi;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0e0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076660e0z {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, int i2, String marketingChannel, String itemId, String originUserId, final Bundle logParams, String schema, final Function2 callBack, JSONObject jSONObject, String str) {
        Observable<C20665915n4> observableError;
        Observable<C20665915n4> observableFetchShareBackFlowInfo;
        Observable<C20665915n4> observableSubscribeOn;
        String str2 = str;
        Intrinsics.checkNotNullParameter(marketingChannel, "marketingChannel");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(originUserId, "originUserId");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0O4A c0o4a = new C0O4A() { // from class: X.0e10
            @Override // X.C0O4A
            public final void LJ() {
            }
        };
        c0o4a.LIZ(C20658715lu.LIZ(logParams));
        c0o4a.LJI();
        if (str2 == null) {
            str2 = "";
        }
        PromitionShareApi promitionShareApi = (PromitionShareApi) ECNetworkService.INSTANCE.create("https://ec.snssdk.com", PromitionShareApi.class);
        if (promitionShareApi == null || (observableFetchShareBackFlowInfo = promitionShareApi.fetchShareBackFlowInfo(i, i2, itemId, marketingChannel, originUserId, schema, jSONObject, str2)) == null || (observableSubscribeOn = observableFetchShareBackFlowInfo.subscribeOn(Schedulers.io())) == null || (observableError = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) == null) {
            observableError = Observable.error(new Exception("PromotionShareApi.INSTANCE is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        observableError.subscribe(new Observer<C20665915n4>() { // from class: X.0coV
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                C1027720ck3 c1027720ck3 = new C1027720ck3();
                c1027720ck3.LJ = jCurrentTimeMillis2;
                c1027720ck3.LJI();
                Bundle bundle = logParams;
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                C1030490coW c1030490coW = new C1030490coW();
                c1030490coW.LJ = "net_error";
                c1030490coW.LIZ(C20658715lu.LIZ(bundle));
                c1030490coW.LJI();
                callBack.invoke(Boolean.FALSE, null);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C20665915n4 c20665915n4) {
                C20665915n4 t2 = c20665915n4;
                Intrinsics.checkNotNullParameter(t2, "t");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                C1027720ck3 c1027720ck3 = new C1027720ck3();
                c1027720ck3.LJ = jCurrentTimeMillis2;
                c1027720ck3.LJI();
                Integer numLIZJ = t2.LIZJ();
                if (numLIZJ != null && numLIZJ.intValue() == 0) {
                    callBack.invoke(Boolean.TRUE, t2);
                } else {
                    callBack.invoke(Boolean.FALSE, t2);
                }
            }
        });
    }
}
