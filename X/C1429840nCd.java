package X;

import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.method.abs.RequestResultModel;
import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.android.annie.service.latch.ILatchService;
import com.bytedance.android.annie.service.network.AnnieNetworkError;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.auth.SecurityContextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nCd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429840nCd extends AbstractC1411230mic<C1429870nCg, RequestResultModel> {
    public static final List<String> a = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{FetchV3Method.METHOD_GET, "post"});
    public static final List<String> b = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"json", "text"});
    public static final List<String> c = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"application/x-www-form-urlencoded", "application/json"});

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public static void LJIIIIZZ(C1429870nCg c1429870nCg) {
        String strLJI = c1429870nCg.LJI();
        if (strLJI != null && !StringsKt__StringsKt.isBlank(strLJI)) {
            List<String> list = a;
            String strLIZJ = c1429870nCg.LIZJ();
            Intrinsics.checkNotNull(strLIZJ);
            if (list.contains(strLIZJ)) {
                String strLIZ = C1429900nCj.LIZ(c1429870nCg.LIZIZ());
                Iterator<String> it = c.iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsJVMKt.startsWith$default(strLIZ, it.next(), false, 2, null)) {
                        List<String> list2 = b;
                        String strLJFF = c1429870nCg.LJFF();
                        Intrinsics.checkNotNull(strLJFF);
                        if (list2.contains(strLJFF)) {
                            return;
                        }
                        "invalid response type".toString();
                        throw new IllegalStateException("invalid response type");
                    }
                }
                " invalid content-type ".toString();
                throw new IllegalStateException(" invalid content-type ");
            }
            " invalid method ".toString();
            throw new IllegalStateException(" invalid method ");
        }
        " invalid url ".toString();
        throw new IllegalStateException(" invalid url ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Number tryGetErrorCodeFromMessage(String str) {
        Integer num = 0;
        if (str == null) {
            return num;
        }
        try {
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "InternalErrorCode=", 0, false, 6, (Object) null);
            String strSubstring = str.substring(iLastIndexOf$default + 18, StringsKt__StringsKt.indexOf$default((CharSequence) str, ',', iLastIndexOf$default, false, 4, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return Integer.valueOf(Integer.parseInt(strSubstring));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.br.met.req20", "trgercodfme", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                num = objCreateFailure;
            }
            return num;
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [X.0nCh] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String lowerCase;
        Object objCreateFailure;
        JsonObject jsonObjectLIZIZ;
        JsonObject jsonObjectLIZIZ2;
        String string;
        JsonElement jsonElement;
        C1429870nCg params = (C1429870nCg) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZJ = params.LIZJ();
        if (strLIZJ != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            lowerCase = strLIZJ.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = FetchV3Method.METHOD_GET;
        }
        params.LJIIIZ(lowerCase);
        Boolean boolLIZLLL = params.LIZLLL();
        if (boolLIZLLL == null) {
            boolLIZLLL = Boolean.TRUE;
        }
        params.LJIIJ(boolLIZLLL);
        String strLJFF = params.LJFF();
        if (strLJFF == null) {
            strLJFF = "json";
        }
        params.LJIIJJI(strLJFF);
        try {
            LJIIIIZZ(params);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.br.met.req20", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            RequestResultModel requestResultModel = new RequestResultModel();
            requestResultModel.LIZIZ(RequestResultModel.Code.InvalidParam);
            requestResultModel.LJ(thM1869exceptionOrNullimpl.getMessage());
            finishWithResult(requestResultModel);
            return;
        }
        ?? r7 = new InterfaceC1429910nCk() { // from class: X.0nCh
            @Override // X.InterfaceC1429910nCk
            public final void LIZIZ(RequestResultModel response) {
                Intrinsics.checkNotNullParameter(response, "response");
                try {
                    this.LIZ.finishWithResult(response);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.RequestMethod$invoke$callback$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    List<C18N8> list = C18N3.LIZ;
                    C18N3.LIZ(new C18N5("RequestMethod", LogLevel.ERROR, e, null, 8), true);
                }
            }

            @Override // X.InterfaceC1429910nCk
            public final void LIZ(Throwable throwable) {
                int iValueOf;
                AnnieNetworkError annieNetworkError;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                try {
                    C1429840nCd c1429840nCd = this.LIZ;
                    RequestResultModel requestResultModel2 = new RequestResultModel();
                    C1429840nCd c1429840nCd2 = this.LIZ;
                    requestResultModel2.LIZIZ(RequestResultModel.Code.Failed);
                    requestResultModel2.LIZ(c1429840nCd2.tryGetErrorCodeFromMessage(throwable.getMessage()));
                    if ((throwable instanceof AnnieNetworkError) && (annieNetworkError = (AnnieNetworkError) throwable) != null) {
                        iValueOf = Integer.valueOf(annieNetworkError.getStatusCode());
                    } else {
                        iValueOf = 0;
                    }
                    requestResultModel2.LIZLLL(iValueOf);
                    requestResultModel2.LJ(throwable.getMessage());
                    c1429840nCd.finishWithResult(requestResultModel2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.RequestMethod$invoke$callback$1", "ofa", "java/lang/Exception", ProfileManager.VERSION);
                    List<C18N8> list = C18N3.LIZ;
                    C18N3.LIZ(new C18N5("RequestMethod", LogLevel.ERROR, e, null, 8), true);
                }
            }
        };
        if (Intrinsics.areEqual(params.LJII(), Boolean.TRUE)) {
            RequestResultModel requestResultModel2 = new RequestResultModel();
            requestResultModel2.LJ("prefetch not impl");
            requestResultModel2.LIZIZ(RequestResultModel.Code.InvalidParam);
            finishWithResult(requestResultModel2);
            return;
        }
        String strLJI = params.LJI();
        Intrinsics.checkNotNull(strLJI);
        JsonObject jsonObjectLJ = params.LJ();
        Object obj2 = null;
        if (jsonObjectLJ != null) {
            Uri.Builder builderBuildUpon = Uri.parse(strLJI).buildUpon();
            Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObjectLJ.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "params.entrySet()");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                try {
                    jsonElement = (JsonElement) entry.getValue();
                } catch (UnsupportedOperationException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.req20", "ap", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
                    JsonElement jsonElement2 = (JsonElement) entry.getValue();
                    if (jsonElement2 != null) {
                        string = jsonElement2.toString();
                    }
                }
                if (jsonElement != null) {
                    string = jsonElement.getAsString();
                    if (string == null) {
                    }
                    builderBuildUpon.appendQueryParameter(str, string);
                }
                string = "";
                builderBuildUpon.appendQueryParameter(str, string);
            }
            strLJI = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(strLJI, "parse(this).buildUpon()\n…\n            }.toString()");
        }
        params.LJIIL(strLJI);
        JsonObject jsonObjectLIZIZ3 = params.LIZIZ();
        if (jsonObjectLIZIZ3 == null) {
            jsonObjectLIZIZ3 = new JsonObject();
        }
        List<String> list = SecurityContextUtils.LIZ;
        String strLIZIZ = SecurityContextUtils.LIZIZ(context);
        Set<String> setKeySet = jsonObjectLIZIZ3.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "this.keySet()");
        Iterator<T> it2 = setKeySet.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (StringsKt__StringsJVMKt.equals((String) next, "x-security-argus", true)) {
                obj2 = next;
                break;
            }
        }
        String str2 = (String) obj2;
        if (str2 != null) {
            jsonObjectLIZIZ3.remove(str2);
        }
        jsonObjectLIZIZ3.addProperty("x-security-argus", strLIZIZ);
        params.LJIIIIZZ(jsonObjectLIZIZ3);
        if ((context.getHybridView() instanceof WebView) && (jsonObjectLIZIZ2 = params.LIZIZ()) != null) {
            jsonObjectLIZIZ2.addProperty("hybrid-app-engine", "webview");
        }
        View hybridView = context.getHybridView();
        if (hybridView != null) {
            ILatchService iLatchService = (ILatchService) Annie.LJIIIZ(ILatchService.class, "host");
            if ((iLatchService.LJI(hybridView) || iLatchService.LL(hybridView)) && (jsonObjectLIZIZ = params.LIZIZ()) != null) {
                jsonObjectLIZIZ.addProperty("hybrid-app-engine", "lynx");
            }
        }
        C1429850nCe c1429850nCe = new C1429850nCe(params, r7, context);
        String strLIZJ2 = c1429850nCe.LIZIZ.LIZJ();
        Intrinsics.checkNotNull(strLIZJ2);
        Observable.just(strLIZJ2).subscribeOn(Schedulers.io()).map(new AFunctionS463S0100000_30(c1429850nCe, 4)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(c1429850nCe, 6), new AConsumerS117S0100000_30(c1429850nCe, 7));
    }
}
