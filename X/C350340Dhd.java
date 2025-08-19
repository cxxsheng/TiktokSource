package X;

import Y.AConsumerS95S0100000_7;
import com.bytedance.android.ec.core.monitor.attribution.ActionTrackerPlugin;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.Completable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Dhd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350340Dhd {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final long j, final SsResponse retrofitResponse, final String apiPath) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        Intrinsics.checkNotNullParameter(retrofitResponse, "retrofitResponse");
        Disposable disposableSubscribe = Completable.fromAction(new Action() { // from class: X.0D8w
            @Override // io.reactivex.functions.Action
            public final void run() {
                C0E5M c0e5m = C0E5M.LIZ;
                InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(c0e5m.create("ecom_network_perf_monitor"));
                Map mapLIZ = C357990Dty.LIZ(C357980Dtx.LIZJ(retrofitResponse, j));
                if (mapLIZ != null) {
                    for (Map.Entry entry : ((LinkedHashMap) mapLIZ).entrySet()) {
                        if (interfaceC338530D8u != null) {
                            interfaceC338530D8u.LIZIZ(entry.getValue(), (String) entry.getKey());
                        }
                    }
                }
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.LIZIZ(apiPath, "api_path");
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.LIZJ(jCurrentTimeMillis, "initial");
                    interfaceC338530D8u.LIZJ(jCurrentTimeMillis, "request_start");
                    interfaceC338530D8u.LIZJ(jCurrentTimeMillis, "request_end");
                    interfaceC338530D8u.LIZJ(jCurrentTimeMillis, "render_start");
                    interfaceC338530D8u.LIZJ(jCurrentTimeMillis, "render_end");
                }
                JSONObject btmChain = ActionTrackerPlugin.Companion.getINSTANCE().getBtmChain();
                if (btmChain != null) {
                    Iterator<String> itKeys = btmChain.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (interfaceC338530D8u != null) {
                            Intrinsics.checkNotNull(next);
                            Object objOpt = btmChain.opt(next);
                            Intrinsics.checkNotNullExpressionValue(objOpt, "opt(...)");
                            interfaceC338530D8u.LIZIZ(objOpt, next);
                        }
                    }
                }
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.report();
                }
            }
        }).subscribeOn(Schedulers.io()).subscribe(new Action() { // from class: X.0Dhi
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(155), 54));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZIZ(disposableSubscribe);
    }
}
