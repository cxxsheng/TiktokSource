package X;

import Y.AConsumerS117S0100000_30;
import Y.AConsumerS281S0200000_30;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.FetchTimingSession;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.annie.service.latch.ILatchService;
import com.bytedance.android.annie.service.prefetch.AnniePrefetchProcessor;
import com.bytedance.android.annie.service.prefetch.PrefetchNetworkExecutorImpl;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.IPrefetchMethodStub;
import com.bytedance.ies.tools.prefetch.IPrefetchResultListener;
import com.bytedance.ies.tools.prefetch.ies.IESPrefetchProcessor;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.auth.SecurityContextUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nCP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429700nCP extends BaseStatefulMethod<JSONObject, JSONObject> {
    public final AnniePrefetchProcessor a;
    public JSONObject b;
    public View c;
    public final CompositeDisposable d;
    public InterfaceC1429730nCS e;
    public IPrefetchMethodStub f;
    public FetchTimingSession g;
    public String h;
    public final C1429710nCQ i;

    public final void LJIIIZ() {
        String url;
        CallContext callContext = getCallContext();
        if (callContext != null && (url = callContext.getUrl()) != null) {
            ((ILatchService) Annie.LJIIIZ(ILatchService.class, "host")).LLD(url);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        FetchTimingSession fetchTimingSession = this.g;
        if (fetchTimingSession != null) {
            fetchTimingSession.clear();
        }
        IPrefetchMethodStub iPrefetchMethodStub = this.f;
        if (iPrefetchMethodStub != null) {
            iPrefetchMethodStub.onTerminate();
        }
        this.d.clear();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0nCQ] */
    public C1429700nCP(AnniePrefetchProcessor processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.a = processor;
        this.d = new CompositeDisposable();
        this.i = new IPrefetchResultListener.Stub() { // from class: X.0nCQ
            @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener.Stub, com.bytedance.ies.tools.prefetch.IPrefetchResultListener
            public final void onFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.LIZ.LJIIIZ();
                this.LIZ.finishWithFailure(throwable);
            }

            @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener.Stub
            public final void LIZ(INetworkExecutor.HttpResponse response) {
                InterfaceC1429730nCS interfaceC1429730nCS;
                Object objLJ;
                InterfaceC1429730nCS interfaceC1429730nCS2;
                InterfaceC1429730nCS interfaceC1429730nCS3;
                Object objLJ2;
                InterfaceC1429730nCS interfaceC1429730nCS4;
                Intrinsics.checkNotNullParameter(response, "response");
                FetchTimingSession fetchTimingSession = this.LIZ.g;
                if (fetchTimingSession != null) {
                    fetchTimingSession.recordNetEndTiming();
                }
                if (response instanceof C713002jd) {
                    final JSONObject jSONObject = (JSONObject) ((PrefetchNetworkExecutorImpl.MultiFormatResponse) response).LIZIZ.getValue();
                    JSONObject jSONObject2 = this.LIZ.b;
                    if (jSONObject2 != null) {
                        final JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("_filter_keys");
                        final String strOptString = jSONObject2.optString("process_name", null);
                        if (jSONObjectOptJSONObject == null) {
                            C1429700nCP c1429700nCP = this.LIZ;
                            View view = c1429700nCP.c;
                            if (strOptString != null && view != null && (interfaceC1429730nCS3 = c1429700nCP.e) != null && (objLJ2 = interfaceC1429730nCS3.LJ(strOptString, UtilsKt.toImmutableDelegatedMap(jSONObject))) != null && (interfaceC1429730nCS4 = c1429700nCP.e) != null) {
                                interfaceC1429730nCS4.LJIIIIZZ(view, objLJ2, false);
                            }
                            this.LIZ.LJIIIIZZ(jSONObject);
                            return;
                        }
                        final C1429700nCP c1429700nCP2 = this.LIZ;
                        CompositeDisposable compositeDisposable = c1429700nCP2.d;
                        Observable observableObserveOn = Observable.fromCallable(new Callable() { // from class: X.0nCR
                            @Override // java.util.concurrent.Callable
                            public final Object call() throws JSONException {
                                Object objLJ3;
                                InterfaceC1429730nCS interfaceC1429730nCS5;
                                JSONObject jSONObject3 = jSONObject;
                                JSONObject jSONObject4 = jSONObjectOptJSONObject;
                                Lazy lazy = UtilsKt.LIZ;
                                Intrinsics.checkNotNullParameter(jSONObject3, "<this>");
                                if (jSONObject4 != null) {
                                    JSONObject jSONObject5 = new JSONObject();
                                    UtilsKt.LIZIZ(jSONObject3, jSONObject5, jSONObject4);
                                    jSONObject3 = jSONObject5;
                                }
                                String str = strOptString;
                                if (str != null && !StringsKt__StringsKt.isBlank(str) && (interfaceC1429730nCS5 = c1429700nCP2.e) != null) {
                                    objLJ3 = interfaceC1429730nCS5.LJ(strOptString, UtilsKt.toImmutableDelegatedMap(jSONObject3));
                                } else {
                                    objLJ3 = null;
                                }
                                return new Pair(jSONObject3, objLJ3);
                            }
                        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                        C1429700nCP c1429700nCP3 = this.LIZ;
                        compositeDisposable.add(observableObserveOn.subscribe(new AConsumerS117S0100000_30(c1429700nCP3, 13), new AConsumerS117S0100000_30(c1429700nCP3, 14)));
                        return;
                    }
                    "params shouldn't be null".toString();
                    throw new IllegalStateException("params shouldn't be null");
                }
                PrefetchNetworkExecutorImpl.MultiFormatResponse multiFormatResponse = (PrefetchNetworkExecutorImpl.MultiFormatResponse) response;
                JSONObject jSONObject3 = this.LIZ.b;
                if (jSONObject3 != null) {
                    String strOptString2 = jSONObject3.optString("process_name", null);
                    C1429700nCP c1429700nCP4 = this.LIZ;
                    View view2 = c1429700nCP4.c;
                    if (strOptString2 != null && view2 != null && (interfaceC1429730nCS = c1429700nCP4.e) != null && (objLJ = interfaceC1429730nCS.LJ(strOptString2, UtilsKt.toImmutableDelegatedMap((JSONObject) multiFormatResponse.LIZIZ.getValue()))) != null && (interfaceC1429730nCS2 = c1429700nCP4.e) != null) {
                        interfaceC1429730nCS2.LJIIIIZZ(view2, objLJ, false);
                    }
                    this.LIZ.LJIIIIZZ((JSONObject) multiFormatResponse.LIZIZ.getValue());
                    return;
                }
                "params shouldn't be null".toString();
                throw new IllegalStateException("params shouldn't be null");
            }
        };
    }

    public final void LJIIIIZZ(JSONObject response) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(response, "response");
        Boolean boolLIZ = AnnieConfigSettingKeys.LIVE_PREFETCH_SUPPORT_ASYNC_CALLBACK.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "LIVE_PREFETCH_SUPPORT_ASYNC_CALLBACK.value");
        if (boolLIZ.booleanValue() && (jSONObject = this.b) != null && jSONObject.optInt("async_callback", 0) == 1) {
            this.d.add(Observable.just(response).subscribeOn(Schedulers.io()).subscribe(new AConsumerS281S0200000_30(this, response, 0), new AConsumerS117S0100000_30(this, 12)));
            return;
        }
        LJIIIZ();
        FetchTimingSession fetchTimingSession = this.g;
        if (fetchTimingSession != null) {
            fetchTimingSession.recordJsbEndTiming(response);
        }
        C615460NyH.LIZIZ(this.b, response);
        finishWithResult(response);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) throws JSONException {
        IESPrefetchProcessor iESPrefetchProcessorLIZLLL;
        IPrefetchMethodStub iPrefetchMethodStubCreateMethodStub;
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = params;
        if (this.h == null) {
            this.h = context.getBizKey();
        }
        if (this.e == null) {
            this.e = (InterfaceC1429730nCS) Annie.LJIIIZ(InterfaceC1429730nCS.class, "host");
        }
        FetchTimingSession.Companion.getClass();
        this.g = C1429500nC5.LIZ(params.optBoolean("enable_timing", false));
        this.c = context.getHybridView();
        View hybridView = context.getHybridView();
        Object obj = null;
        if (hybridView instanceof WebView) {
            iESPrefetchProcessorLIZLLL = this.a.LIZLLL(((WebView) hybridView).getUrl());
        } else {
            String strLJJJJZI = ((ILatchService) Annie.LJIIIZ(ILatchService.class, "host")).LJJJJZI(hybridView);
            if (strLJJJJZI != null) {
                iESPrefetchProcessorLIZLLL = this.a.LIZLLL(strLJJJJZI);
            } else if (((InterfaceC1429160nBX) Annie.LJIIIZ(InterfaceC1429160nBX.class, "host")).LJI(hybridView)) {
                iESPrefetchProcessorLIZLLL = this.a.LIZLLL(((InterfaceC1429160nBX) Annie.LJIIIZ(InterfaceC1429160nBX.class, "host")).LJJIIJ(hybridView));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown hybrid view class: ");
                if (hybridView != null) {
                    obj = hybridView.getClass();
                }
                sb.append(obj);
                sb.append(". Failed to obtain url.");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
        }
        if (iESPrefetchProcessorLIZLLL != null && (iPrefetchMethodStubCreateMethodStub = iESPrefetchProcessorLIZLLL.createMethodStub(this.i)) != null) {
            this.f = iPrefetchMethodStubCreateMethodStub;
            FetchTimingSession fetchTimingSession = this.g;
            if (fetchTimingSession != null) {
                fetchTimingSession.recordNetStartTiming();
            }
            List<String> list = SecurityContextUtils.LIZ;
            String strLIZIZ = SecurityContextUtils.LIZIZ(context);
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("headers");
            if (jSONObjectOptJSONObject == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("x-security-argus", strLIZIZ);
                params.put("headers", jSONObject2);
            } else {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "headers.keys()");
                Iterator it = SequencesKt__SequencesKt.asSequence(itKeys).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (StringsKt__StringsJVMKt.equals((String) next, "x-security-argus", true)) {
                        obj = next;
                        break;
                    }
                }
                String str = (String) obj;
                if (str != null) {
                    jSONObjectOptJSONObject.remove(str);
                }
                jSONObjectOptJSONObject.put("x-security-argus", strLIZIZ);
            }
            params.put("headers", jSONObjectOptJSONObject);
            IPrefetchMethodStub iPrefetchMethodStub = this.f;
            if (iPrefetchMethodStub != null) {
                if (params.optInt("force_fetch", 0) != 1 && AnnieConfigSettingKeys.HYBRID_PREFETCH_ENABLED.LIZ().booleanValue()) {
                    iPrefetchMethodStub.invoke(params);
                    return;
                } else {
                    iPrefetchMethodStub.invokeForceFallback(params);
                    return;
                }
            }
            return;
        }
        "Failed to create method stub.".toString();
        throw new IllegalStateException("Failed to create method stub.");
    }
}
