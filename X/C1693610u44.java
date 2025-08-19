package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.entertainment.api.IEntertainmentPerformanceApi;
import com.ss.android.ugc.aweme.entertainment.basement.apm.ApmOpState;
import com.ss.android.ugc.aweme.entertainment.basement.apm.EntertainmentPerformanceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.experiment.PaymentPagePullUpRepeatedlySetting;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieXCardMonitor;
import com.ss.android.ugc.aweme.payment.util.PaymentTeaPerformance;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0u44, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693610u44 implements JsEventSubscriber {
    public Aweme a;
    public FeedParam b;
    public Object c;

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Map<String, Object> map;
        String string;
        String string2;
        String simpleName;
        FeedParam feedParam;
        FeedParam feedParam2;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveJsEvent param=");
        XReadableMap params = jsEvent.getParams();
        String str = null;
        if (params != null) {
            map = params.toMap();
        } else {
            map = null;
        }
        sb.append(map);
        ALog.i("PaymentTeaPerformance", StringBuilderCache.release(sb));
        XReadableMap params2 = jsEvent.getParams();
        if (params2 == null || (string = params2.getString("client_session_id")) == null) {
            string = "";
        }
        XReadableMap params3 = jsEvent.getParams();
        if (params3 == null || (string2 = params3.getString("page_name")) == null) {
            string2 = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onReceiveJsEvent page_name = ");
        sb2.append(string2);
        ALog.i("PaymentTeaPerformance", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onReceiveJsEvent previous_client_sessionId = ");
        sb3.append(C1692890u2u.LJIILJJIL);
        sb3.append(", client_session_id = ");
        sb3.append(string);
        ALog.i("PaymentTeaPerformance", StringBuilderCache.release(sb3));
        if (string.length() != 0) {
            str = (String) ((LinkedHashMap) AutoOpenAnnieXCardMonitor.LIZ).get(string);
        }
        AutoOpenAnnieXCardMonitor.LIZIZ(str, AutoOpenAnnieCardStep.RECEIVE_ENT_BILL_RECALL);
        if (PaymentPagePullUpRepeatedlySetting.LIZ() && !StringsKt__StringsKt.contains((CharSequence) string, (CharSequence) "preload", true)) {
            if (!Intrinsics.areEqual(string, "null") && !Intrinsics.areEqual(string, "")) {
                Object obj = this.c;
                if (obj == null) {
                    simpleName = "";
                } else {
                    simpleName = obj.getClass().getSimpleName();
                }
                if (Intrinsics.areEqual(string2, "ent_bill") && !Intrinsics.areEqual(simpleName, "ADChargeFeedComponent") && !Intrinsics.areEqual(simpleName, "") && !Intrinsics.areEqual(string, C1692890u2u.LJIILJJIL)) {
                    FeedParam feedParam3 = this.b;
                    Intrinsics.checkNotNull(feedParam3);
                    if (Intrinsics.areEqual(feedParam3.getEventType(), C1692890u2u.LJIILL)) {
                        Aweme aweme = this.a;
                        if (aweme != null && (feedParam2 = this.b) != null) {
                            PaymentTeaPerformance.LIZ(aweme, feedParam2, "open");
                        }
                        int i = C1692890u2u.LJIIL;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("PayPageOpeningCounter[before] is : ");
                        sb4.append(i);
                        ALog.i("PaymentTeaPerformance", StringBuilderCache.release(sb4));
                        if (i > 0) {
                            Aweme aweme2 = this.a;
                            if (aweme2 != null && (feedParam = this.b) != null) {
                                PaymentTeaPerformance.LIZ(aweme2, feedParam, "open_multiple_times");
                            }
                            ALog.i("PaymentTeaPerformance", "open_multiple_times");
                        }
                        C1692890u2u.LJIIL++;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("PayPageOpeningCounter[after] is : ");
                        sb5.append(C1692890u2u.LJIIL);
                        ALog.i("PaymentTeaPerformance", StringBuilderCache.release(sb5));
                        C1692890u2u.LJIILJJIL = string;
                    }
                }
            } else {
                C1692890u2u.LJIILIIL++;
                C1692890u2u.LJIILJJIL = string;
                Lazy lazy = PaymentTeaPerformance.LIZ;
                PaymentTeaPerformance.LJFF(string);
                Observable.just(new Object()).observeOn(Schedulers.io()).subscribe((Consumer) new Consumer() { // from class: X.0u5R
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj2) {
                        IEntertainmentPerformanceApi iEntertainmentPerformanceApiLJFF = EntertainmentPerformanceImpl.LJFF();
                        Map<String, String> mapLIZLLL = iEntertainmentPerformanceApiLJFF.LIZLLL();
                        ApmOpState apmOpState = ApmOpState.OPEN_LYNX_VIEW;
                        iEntertainmentPerformanceApiLJFF.LIZ(apmOpState);
                        iEntertainmentPerformanceApiLJFF.LIZJ(apmOpState, mapLIZLLL);
                    }
                });
                return;
            }
        }
        Lazy lazy2 = PaymentTeaPerformance.LIZ;
        PaymentTeaPerformance.LJFF(string);
        Observable.just(new Object()).observeOn(Schedulers.io()).subscribe((Consumer) new Consumer() { // from class: X.0u5R
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                IEntertainmentPerformanceApi iEntertainmentPerformanceApiLJFF = EntertainmentPerformanceImpl.LJFF();
                Map<String, String> mapLIZLLL = iEntertainmentPerformanceApiLJFF.LIZLLL();
                ApmOpState apmOpState = ApmOpState.OPEN_LYNX_VIEW;
                iEntertainmentPerformanceApiLJFF.LIZ(apmOpState);
                iEntertainmentPerformanceApiLJFF.LIZJ(apmOpState, mapLIZLLL);
            }
        });
    }
}
