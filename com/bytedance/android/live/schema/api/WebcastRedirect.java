package com.bytedance.android.live.schema.api;

import X.C07Y1;
import X.C1483450ob6;
import X.C1919380zwD;
import X.C1F58;
import X.C1F5D;
import X.C1F5J;
import X.C279740Ar3;
import X.C937270aOA;
import X.InterfaceC1302630jtS;
import X.InterfaceC19788512Ns;
import Y.AConsumerS137S0100000_50;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.schema.api.WebcastRedirect.WebcastRedirectProcessorImpl;
import com.bytedance.android.live.schema.api.utils.OptimizeMainThreadScheduler;
import com.bytedance.android.live.schema.poll.RedirectPollHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS124S0400000_50;
import kotlin.jvm.internal.ALambdaS29S0300100_50;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class WebcastRedirect {
    public final List<C1F58> LIZ;
    public final C1F5D LIZIZ;
    public final Map<String, String> LIZJ;

    public final class WebcastRedirectProcessorImpl implements InterfaceC1302630jtS {
        public final int LIZ;
        public final WebcastRedirectReportInfo LIZIZ;
        public volatile Disposable LIZJ;
        public final int LIZLLL;

        public WebcastRedirectProcessorImpl(int i) {
            this.LIZ = i;
            WebcastRedirectReportInfo webcastRedirectReportInfo = new WebcastRedirectReportInfo();
            webcastRedirectReportInfo.LIZIZ().putAll(WebcastRedirect.this.LIZJ);
            this.LIZIZ = webcastRedirectReportInfo;
            this.LIZLLL = 3;
        }

        @Override // X.InterfaceC1302630jtS
        public final void LIZ(final C1F5J info, final InterfaceC19788512Ns interfaceC19788512Ns) {
            Intrinsics.checkNotNullParameter(info, "info");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start redirect: ");
            sb.append(info);
            sb.append(", loop ");
            sb.append(this.LIZ);
            C937270aOA.LIZLLL("processor", StringBuilderCache.release(sb));
            this.LIZIZ.LIZIZ().put("loop_index", String.valueOf(this.LIZ));
            final long jUptimeMillis = SystemClock.uptimeMillis();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            RedirectPollHelper.LIZJ();
            List<C1F58> list = WebcastRedirect.this.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (final C1F58 c1f58 : list) {
                arrayList.add(Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.live.schema.api.WebcastRedirect$WebcastRedirectProcessorImpl$redirect$1$1
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(final ObservableEmitter<C1919380zwD> emitter) {
                        T t2;
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        try {
                            final long jUptimeMillis2 = SystemClock.uptimeMillis();
                            C1F58 c1f582 = c1f58;
                            C1F5J c1f5j = info;
                            WebcastRedirectReportInfo webcastRedirectReportInfo = this.LIZIZ;
                            ALambdaS29S0300100_50 aLambdaS29S0300100_50 = new ALambdaS29S0300100_50(jUptimeMillis2, (long) c1f582, (C1F58) c1f5j, (C1F5J) emitter, (ObservableEmitter<C1919380zwD>) 0);
                            final C1F58 c1f583 = c1f58;
                            final C1F5J c1f5j2 = info;
                            final Ref.ObjectRef<Exception> objectRef2 = objectRef;
                            c1f582.LIZIZ(webcastRedirectReportInfo, c1f5j, new Function3<Integer, String, Boolean, Unit>() { // from class: com.bytedance.android.live.schema.api.WebcastRedirect$WebcastRedirectProcessorImpl$redirect$1$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Boolean bool) {
                                    T t3;
                                    int iIntValue = num.intValue();
                                    String msg = str;
                                    boolean zBooleanValue = bool.booleanValue();
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    long jUptimeMillis3 = SystemClock.uptimeMillis() - jUptimeMillis2;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(c1f583.getClass().getSimpleName());
                                    sb2.append(" miss ");
                                    sb2.append(c1f5j2);
                                    sb2.append(", reason: [");
                                    sb2.append(msg);
                                    sb2.append("], elapse ");
                                    sb2.append(jUptimeMillis3);
                                    sb2.append(" ms");
                                    C937270aOA.LIZ("processor", StringBuilderCache.release(sb2));
                                    if (zBooleanValue) {
                                        emitter.onError(new WebcastRedirectException(iIntValue, msg, objectRef2.element));
                                    } else {
                                        Ref.ObjectRef<Exception> objectRef3 = objectRef2;
                                        Exception exc = objectRef3.element;
                                        if (exc != null) {
                                            t3 = (T) new WebcastRedirectException(iIntValue, msg, exc);
                                        } else {
                                            t3 = (T) new WebcastRedirectException(iIntValue, msg, null);
                                        }
                                        objectRef3.element = t3;
                                    }
                                    emitter.onComplete();
                                    return Unit.INSTANCE;
                                }
                            }, aLambdaS29S0300100_50);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.sc.api.WebcastRedirect$WebcastRedirectProcessorImpl$redirect$1$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                            Ref.ObjectRef<Exception> objectRef3 = objectRef;
                            Exception exc = objectRef3.element;
                            String str = "";
                            if (exc != null) {
                                String message = th.getMessage();
                                if (message != null) {
                                    str = message;
                                }
                                t2 = (T) new WebcastRedirectException(1003, str, exc);
                            } else {
                                String message2 = th.getMessage();
                                if (message2 != null) {
                                    str = message2;
                                }
                                t2 = (T) new WebcastRedirectException(1003, str, null);
                            }
                            objectRef3.element = t2;
                            emitter.onComplete();
                        }
                    }
                }));
            }
            Single singleObserveOn = Observable.concat(arrayList).firstOrError().doOnSubscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS926S0100000_42(this, 3), 5)).observeOn((Scheduler) OptimizeMainThreadScheduler.LIZ.getValue());
            final WebcastRedirect webcastRedirect = WebcastRedirect.this;
            this.LIZJ = singleObserveOn.subscribe(new AConsumerS137S0100000_50((Function1) new Function1<C1919380zwD, Unit>() { // from class: com.bytedance.android.live.schema.api.WebcastRedirect$WebcastRedirectProcessorImpl$redirect$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C1919380zwD c1919380zwD) throws JSONException {
                    C07Y1 c07y1LIZLLL;
                    C07Y1 c07y1;
                    String string;
                    Set<String> queryParameterNames;
                    int i;
                    Set<String> queryParameterNames2;
                    C1919380zwD c1919380zwD2 = c1919380zwD;
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    WebcastRedirect webcastRedirect2 = webcastRedirect;
                    C1F5J c1f5j = info;
                    String str = c1919380zwD2.LIZ;
                    webcastRedirect2.getClass();
                    Uri uri = Uri.parse(c1f5j.LIZ);
                    Uri uri2 = Uri.parse(str);
                    if (TextUtils.equals(uri2.getHost(), "webcast_redirect")) {
                        Uri.Builder builderClearQuery = uri2.buildUpon().clearQuery();
                        Set<String> queryParameterNames3 = uri2.getQueryParameterNames();
                        if (queryParameterNames3 != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : queryParameterNames3) {
                                Intrinsics.checkNotNull(obj);
                                if (C279740Ar3.LIZ(obj, "entry", "default_schema")) {
                                    arrayList2.add(obj);
                                }
                            }
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                String str2 = (String) it.next();
                                builderClearQuery.appendQueryParameter(str2, uri2.getQueryParameter(str2));
                            }
                        }
                        if (uri != null && (queryParameterNames2 = uri.getQueryParameterNames()) != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : queryParameterNames2) {
                                Intrinsics.checkNotNull(obj2);
                                if (!C279740Ar3.LIZ(obj2, "entry", "default_schema", "url")) {
                                    arrayList3.add(obj2);
                                }
                            }
                            Iterator it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                                String str3 = (String) it2.next();
                                builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
                            }
                        }
                        string = builderClearQuery.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    } else {
                        C07Y1 c07y12 = new C07Y1(str);
                        C07Y1 c07y1LIZLLL2 = null;
                        if (c07y12.LIZ("url") != null) {
                            c07y1LIZLLL = c07y12.LIZLLL("url");
                        } else {
                            c07y1LIZLLL = null;
                        }
                        if (c07y12.LIZ("fallback_url") != null) {
                            C07Y1 c07y1LIZLLL3 = c07y12.LIZLLL("fallback_url");
                            if (c07y1LIZLLL3 != null && c07y1LIZLLL3.LIZ("url") != null) {
                                c07y1LIZLLL2 = c07y1LIZLLL3.LIZLLL("url");
                            }
                            c07y1 = c07y1LIZLLL2;
                            c07y1LIZLLL2 = c07y1LIZLLL3;
                        } else {
                            c07y1 = null;
                        }
                        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj3 : queryParameterNames) {
                                Intrinsics.checkNotNull(obj3);
                                if (!C279740Ar3.LIZ(obj3, "entry", "default_schema", "scheme_query", "url_query", "url", "fallback_url")) {
                                    arrayList4.add(obj3);
                                }
                            }
                            Iterator it3 = arrayList4.iterator();
                            while (it3.hasNext()) {
                                String str4 = (String) it3.next();
                                Intrinsics.checkNotNull(str4);
                                c07y12.LIZIZ(str4, uri.getQueryParameter(str4));
                                if (c07y1LIZLLL2 != null) {
                                    c07y1LIZLLL2.LIZIZ(str4, uri.getQueryParameter(str4));
                                }
                            }
                        }
                        String str5 = c1f5j.LIZJ;
                        if (str5 != null) {
                            for (String str6 : (String[]) StringsKt__StringsKt.split$default((CharSequence) str5, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0])) {
                                String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) str6, new String[]{"="}, false, 0, 6, (Object) null).toArray(new String[0]);
                                if (strArr.length == 2) {
                                    String str7 = strArr[0];
                                    String strDecode = strArr[1];
                                    if (c1f5j.LJFF) {
                                        strDecode = Uri.decode(strDecode);
                                        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                                    }
                                    c07y12.LIZIZ(str7, strDecode);
                                    if (c07y1LIZLLL2 != null) {
                                        c07y1LIZLLL2.LIZIZ(str7, strDecode);
                                    }
                                }
                            }
                        }
                        String str8 = c1f5j.LIZLLL;
                        if (str8 != null) {
                            for (String str9 : (String[]) StringsKt__StringsKt.split$default((CharSequence) str8, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0])) {
                                String[] strArr2 = (String[]) StringsKt__StringsKt.split$default((CharSequence) str9, new String[]{"="}, false, 0, 6, (Object) null).toArray(new String[0]);
                                if (strArr2.length == 2) {
                                    String str10 = strArr2[0];
                                    String strDecode2 = strArr2[1];
                                    if (c1f5j.LJFF) {
                                        strDecode2 = Uri.decode(strDecode2);
                                        Intrinsics.checkNotNullExpressionValue(strDecode2, "decode(...)");
                                    }
                                    if (c07y1LIZLLL != null) {
                                        c07y1LIZLLL.LIZIZ(str10, strDecode2);
                                    }
                                    if (c07y1 != null) {
                                        c07y1.LIZIZ(str10, strDecode2);
                                    }
                                }
                            }
                        }
                        string = c07y12.toString();
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("redirect SUCCESS: schema {");
                    sb2.append(info.LIZ);
                    sb2.append("} to {");
                    sb2.append(string);
                    sb2.append('}');
                    C937270aOA.LIZLLL("processor", StringBuilderCache.release(sb2));
                    WebcastRedirect webcastRedirect3 = webcastRedirect;
                    C1F5J c1f5j2 = info;
                    webcastRedirect3.getClass();
                    if (!c1f5j2.equals(C1483450ob6.LIZ)) {
                        WebcastRedirect webcastRedirect4 = webcastRedirect;
                        C1F5J c1f5j3 = info;
                        Intrinsics.checkNotNull(c1919380zwD2);
                        WebcastRedirectReportInfo webcastRedirectReportInfo = this.LIZIZ;
                        long j = jUptimeMillis2 - jUptimeMillis;
                        webcastRedirect4.getClass();
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry<String, String> entry : webcastRedirectReportInfo.LIZIZ().entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                        int i2 = 0;
                        jSONObject.put("status_code", 0);
                        if (c1f5j3.LIZIZ.length() == 0) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        jSONObject.put("entry_value", i ^ 1);
                        String str11 = c1f5j3.LJ;
                        if (str11 == null || str11.length() == 0) {
                            i2 = 1;
                        }
                        jSONObject.put("default_schema_value", i2 ^ 1);
                        jSONObject.put("entry_key", c1f5j3.LIZIZ);
                        jSONObject.put("poll_config", RedirectPollHelper.LIZ());
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry entry2 : ((Map) webcastRedirectReportInfo.LIZJ.getValue()).entrySet()) {
                            jSONObject2.put((String) entry2.getKey(), ((Number) entry2.getValue()).longValue());
                        }
                        jSONObject2.put("duration", j);
                        JSONObject jSONObject3 = new JSONObject();
                        for (Map.Entry<String, String> entry3 : webcastRedirectReportInfo.LIZJ().entrySet()) {
                            jSONObject3.put(entry3.getKey(), entry3.getValue());
                        }
                        jSONObject3.put("origin_schema", c1f5j3.LIZ);
                        jSONObject3.put("setting_value", c1919380zwD2.LIZ);
                        jSONObject3.put("final_schema", string);
                        jSONObject3.put("entry_key", c1f5j3.LIZIZ);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("virtual_aid", "88888");
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("event", "ttlive_url_redirect_status");
                        jSONObject5.put("category", jSONObject);
                        jSONObject5.put("metric", jSONObject2);
                        jSONObject5.put(MiPushMessage.KEY_EXTRA, jSONObject3);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        C937270aOA.LIZ("processor", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        webcastRedirect4.LIZIZ.LIZ("ttlive_url_redirect_status", jSONObject, jSONObject2, jSONObject3, jSONObject4);
                    }
                    C1F5J c1f5jLIZIZ = C1483450ob6.LIZIZ(string);
                    if (c1f5jLIZIZ != null) {
                        webcastRedirect.new WebcastRedirectProcessorImpl(this.LIZ + 1).LIZ(c1f5jLIZIZ, interfaceC19788512Ns);
                    } else {
                        InterfaceC19788512Ns interfaceC19788512Ns2 = interfaceC19788512Ns;
                        if (interfaceC19788512Ns2 != null) {
                            interfaceC19788512Ns2.onSuccess(string);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 5), new AConsumerS137S0100000_50((Function1) new ALambdaS124S0400000_50(WebcastRedirect.this, interfaceC19788512Ns, info, this, 2), 5));
        }
    }

    public final void LIZ(C1F5J c1f5j, WebcastRedirectReportInfo webcastRedirectReportInfo) throws JSONException {
        int i;
        int i2;
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : webcastRedirectReportInfo.LIZIZ().entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        jSONObject.put("status_code", 1);
        if (c1f5j.LIZIZ.length() == 0) {
            i = 1;
        } else {
            i = 0;
        }
        jSONObject.put("entry_value", i ^ 1);
        String str = c1f5j.LJ;
        if (str != null && str.length() != 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        jSONObject.put("default_schema_value", i2 ^ 1);
        jSONObject.put("entry_key", c1f5j.LIZIZ);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry2 : ((Map) webcastRedirectReportInfo.LIZJ.getValue()).entrySet()) {
            jSONObject2.put((String) entry2.getKey(), ((Number) entry2.getValue()).longValue());
        }
        jSONObject2.put("duration", 0);
        JSONObject jSONObject3 = new JSONObject();
        for (Map.Entry<String, String> entry3 : webcastRedirectReportInfo.LIZJ().entrySet()) {
            jSONObject3.put(entry3.getKey(), entry3.getValue());
        }
        jSONObject3.put("origin_schema", c1f5j.LIZ);
        jSONObject3.put("setting_value", "");
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("virtual_aid", "88888");
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("event", "ttlive_url_redirect_fail");
        jSONObject5.put("category", jSONObject);
        jSONObject5.put(MiPushMessage.KEY_EXTRA, jSONObject3);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        C937270aOA.LIZ("processor", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        this.LIZIZ.LIZ("ttlive_url_redirect_fail", jSONObject, jSONObject2, jSONObject3, jSONObject4);
    }

    public final void LIZIZ(C1F5J c1f5j, WebcastRedirectReportInfo webcastRedirectReportInfo) throws JSONException {
        int i;
        int i2;
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : webcastRedirectReportInfo.LIZIZ().entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        jSONObject.put("status_code", 1);
        if (c1f5j.LIZIZ.length() == 0) {
            i = 1;
        } else {
            i = 0;
        }
        jSONObject.put("entry_value", i ^ 1);
        String str = c1f5j.LJ;
        if (str != null && str.length() != 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        jSONObject.put("default_schema_value", i2 ^ 1);
        jSONObject.put("entry_key", c1f5j.LIZIZ);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry2 : ((Map) webcastRedirectReportInfo.LIZJ.getValue()).entrySet()) {
            jSONObject2.put((String) entry2.getKey(), ((Number) entry2.getValue()).longValue());
        }
        jSONObject2.put("duration", 0);
        JSONObject jSONObject3 = new JSONObject();
        for (Map.Entry<String, String> entry3 : webcastRedirectReportInfo.LIZJ().entrySet()) {
            jSONObject3.put(entry3.getKey(), entry3.getValue());
        }
        jSONObject3.put("origin_schema", c1f5j.LIZ);
        jSONObject3.put("setting_value", "");
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("virtual_aid", "88888");
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("event", "ttlive_url_redirect_status");
        jSONObject5.put("category", jSONObject);
        jSONObject5.put(MiPushMessage.KEY_EXTRA, jSONObject3);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        C937270aOA.LIZ("processor", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        this.LIZIZ.LIZ("ttlive_url_redirect_status", jSONObject, jSONObject2, jSONObject3, jSONObject4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebcastRedirect(List<? extends C1F58> interceptors, C1F5D report, Map<String, String> globalCategory) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(globalCategory, "globalCategory");
        this.LIZ = interceptors;
        this.LIZIZ = report;
        this.LIZJ = globalCategory;
    }
}
