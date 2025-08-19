package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.service.network.AnnieCall;
import com.bytedance.android.annie.service.network.AnnieNetworkError;
import com.bytedance.android.annie.service.network.AnnieResponse;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.ApiHookImpl;
import com.bytedance.android.live.core.ILiveCoreService;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nDO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430310nDO implements IAnnieNetworkService {
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> getCommonParams() {
        /*
            r1 = this;
            X.0nCW r0 = X.C1429770nCW.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L24
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r0 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r0
            if (r0 == 0) goto L1e
            java.util.Map r0 = r0.getCommonParams()
        L1c:
            if (r0 != 0) goto L23
        L1e:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
        L23:
            return r0
        L24:
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r0 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r0
            if (r0 == 0) goto L1e
            java.util.Map r0 = r0.getCommonParams()
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1430310nDO.getCommonParams():java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getHostDomain() {
        /*
            r1 = this;
            X.0nCW r0 = X.C1429770nCW.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L21
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r0 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r0
            if (r0 == 0) goto L1e
            java.lang.String r0 = r0.getHostDomain()
        L1c:
            if (r0 != 0) goto L20
        L1e:
            java.lang.String r0 = ""
        L20:
            return r0
        L21:
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r0 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r0
            if (r0 == 0) goto L1e
            java.lang.String r0 = r0.getHostDomain()
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1430310nDO.getHostDomain():java.lang.String");
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final String getNetworkAccessType() {
        String strLIZ = NetworkUtils.LIZ(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).context(), TokenCert.Companion.with("bpea-annie_network_annie_init_network_access"));
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getNetworkAccessType(...)");
        String upperCase = strLIZ.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final AnnieCall<AnnieResponse> LLIL(final InterfaceC1430280nDL<HttpResponse> interfaceC1430280nDL) {
        if (interfaceC1430280nDL != null) {
            return new AnnieCall<AnnieResponse>() { // from class: X.0nDK
                @Override // com.bytedance.android.annie.service.network.AnnieCall
                public final void cancel() {
                    interfaceC1430280nDL.cancel();
                }

                @Override // com.bytedance.android.annie.service.network.AnnieCall
                public final AnnieResponse execute() throws Throwable {
                    Object objCreateFailure;
                    try {
                        objCreateFailure = interfaceC1430280nDL.LIZ();
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.se.AnnieNetworkServiceImpl$convertLiveCallToAnnieCall$1", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    C1430310nDO c1430310nDO = this;
                    ArrayList arrayList = null;
                    if (Result.m1873isSuccessimpl(objCreateFailure)) {
                        HttpResponse httpResponse = (HttpResponse) objCreateFailure;
                        Intrinsics.checkNotNull(httpResponse);
                        c1430310nDO.getClass();
                        AnnieResponse annieResponse = new AnnieResponse();
                        annieResponse.setBody(httpResponse.LJ);
                        List<NameValuePair> list = httpResponse.LIZJ;
                        if (list != null) {
                            arrayList = new ArrayList();
                            for (NameValuePair nameValuePair : list) {
                                arrayList.add(new Pair(nameValuePair.getName(), nameValuePair.getValue()));
                            }
                        }
                        annieResponse.setHeaders(arrayList);
                        annieResponse.setMimeType(httpResponse.LIZLLL);
                        annieResponse.setReason(httpResponse.LJI);
                        annieResponse.setStatusCode(httpResponse.LIZIZ);
                        annieResponse.setStream(httpResponse.LJFF);
                        annieResponse.setUrl(httpResponse.LIZ);
                        return annieResponse;
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl == null) {
                        return null;
                    }
                    if (thM1869exceptionOrNullimpl instanceof NetworkErrorException) {
                        AnnieNetworkError annieNetworkError = new AnnieNetworkError();
                        NetworkErrorException networkErrorException = (NetworkErrorException) thM1869exceptionOrNullimpl;
                        annieNetworkError.setStatusCode(networkErrorException.statusCode);
                        annieNetworkError.setMessage(networkErrorException.getMessage());
                        throw annieNetworkError;
                    }
                    throw thM1869exceptionOrNullimpl;
                }
            };
        }
        return new AnnieCall<AnnieResponse>() { // from class: X.0nDN
            @Override // com.bytedance.android.annie.service.network.AnnieCall
            public final void cancel() {
            }

            @Override // com.bytedance.android.annie.service.network.AnnieCall
            public final AnnieResponse execute() {
                return new AnnieResponse();
            }
        };
    }

    public static List LLIIZ(List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                arrayList.add(new NameValuePair((String) pair.first, (String) pair.second));
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final void handleStatusCodeInterception(JsonObject jsonObject, Context context) throws Resources.NotFoundException {
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        Activity activityLIZ;
        if (jsonObject != null && (jsonElement = jsonObject.get("raw")) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (jsonElement2 = asJsonObject.get("status_code")) != null) {
            int asInt = jsonElement2.getAsInt();
            RequestError requestError = new RequestError();
            ((ILiveCoreService) ServiceManager.LJIIJ(ILiveCoreService.class)).minorInterceptOld(null, asInt, "live_detail", requestError, null);
            String str = requestError.alert;
            if (str != null && str.length() != 0 && (activityLIZ = C1295704vQ.LIZ(context)) != null) {
                ExceptionUtils.displayAlert(activityLIZ, requestError.alert, C1621630sBy.LJJIII(R.string.__res_0x7f119459));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.annie.service.network.AnnieCall<com.bytedance.android.annie.service.network.AnnieResponse> get(java.lang.String r4, java.util.List<android.util.Pair<java.lang.String, java.lang.String>> r5) {
        /*
            r3 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0nCW r0 = X.C1429770nCW.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2e
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r2 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r2
            if (r2 == 0) goto L45
            java.lang.String r1 = com.bytedance.android.live.browser.jsbridge.ApiHookImpl.LIZ(r4)
            java.util.List r0 = LLIIZ(r5)
            X.0nDL r0 = r2.get(r1, r0)
        L29:
            com.bytedance.android.annie.service.network.AnnieCall r0 = r3.LLIL(r0)
            return r0
        L2e:
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r2 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r2
            if (r2 == 0) goto L45
            java.lang.String r1 = com.bytedance.android.live.browser.jsbridge.ApiHookImpl.LIZ(r4)
            java.util.List r0 = LLIIZ(r5)
            X.0nDL r0 = r2.get(r1, r0)
            goto L29
        L45:
            r0 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1430310nDO.get(java.lang.String, java.util.List):com.bytedance.android.annie.service.network.AnnieCall");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.annie.service.network.AnnieCall<com.bytedance.android.annie.service.network.AnnieResponse> get(java.lang.String r6, java.util.List<android.util.Pair<java.lang.String, java.lang.String>> r7, java.lang.Boolean r8) {
        /*
            r5 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0nCW r0 = X.C1429770nCW.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4 = 1
            if (r0 == 0) goto L39
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r3 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r3
            if (r3 == 0) goto L5a
            java.lang.String r2 = com.bytedance.android.live.browser.jsbridge.ApiHookImpl.LIZ(r6)
            java.util.List r1 = LLIIZ(r7)
            if (r8 == 0) goto L2c
            boolean r4 = r8.booleanValue()
        L2c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            X.0nDL r0 = r3.get(r2, r1, r0)
        L34:
            com.bytedance.android.annie.service.network.AnnieCall r0 = r5.LLIL(r0)
            return r0
        L39:
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r3 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r3
            if (r3 == 0) goto L5a
            java.lang.String r2 = com.bytedance.android.live.browser.jsbridge.ApiHookImpl.LIZ(r6)
            java.util.List r1 = LLIIZ(r7)
            if (r8 == 0) goto L51
            boolean r4 = r8.booleanValue()
        L51:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            X.0nDL r0 = r3.get(r2, r1, r0)
            goto L34
        L5a:
            r0 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1430310nDO.get(java.lang.String, java.util.List, java.lang.Boolean):com.bytedance.android.annie.service.network.AnnieCall");
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final InputStream doPost(String url, String str, Map<String, String> map, Map<String, Object> map2) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (C1429770nCW.LIZ.getValue().booleanValue()) {
            InputStream inputStreamDoPost = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).doPost(ApiHookImpl.LIZ(url), str, map, map2);
            Intrinsics.checkNotNull(inputStreamDoPost);
            return inputStreamDoPost;
        }
        InputStream inputStreamDoPost2 = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).doPost(ApiHookImpl.LIZ(url), str, map, map2);
        Intrinsics.checkNotNull(inputStreamDoPost2);
        return inputStreamDoPost2;
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final void handleFetchError(View view, String url, String method, Throwable error) {
        int i;
        InterfaceC1482300oZF interfaceC1482300oZFWebViewMonitorHelper;
        NetworkErrorException networkErrorException;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(error, "error");
        if ((error instanceof NetworkErrorException) && (networkErrorException = (NetworkErrorException) error) != null) {
            i = networkErrorException.statusCode;
        } else {
            i = -1;
        }
        if (view == null) {
            return;
        }
        if (view instanceof WebView) {
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
            if (iBaseBrowserService != null && (interfaceC1482300oZFWebViewMonitorHelper = iBaseBrowserService.webViewMonitorHelper()) != null) {
                interfaceC1482300oZFWebViewMonitorHelper.LIZ((WebView) view, url, method, i, error.getMessage());
                return;
            }
            return;
        }
        IBrowserService iBrowserService = (IBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBrowserService == null) {
            return;
        }
        iBrowserService.reportLynxFetchJsbError(view, url, method, i, error.getMessage());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.annie.service.network.AnnieCall<com.bytedance.android.annie.service.network.AnnieResponse> post(java.lang.String r4, java.util.List<android.util.Pair<java.lang.String, java.lang.String>> r5, java.lang.String r6, byte[] r7) {
        /*
            r3 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0nCW r0 = X.C1429770nCW.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2e
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r2 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r2
            if (r2 == 0) goto L45
            java.lang.String r1 = com.bytedance.android.live.browser.jsbridge.ApiHookImpl.LIZ(r4)
            java.util.List r0 = LLIIZ(r5)
            X.0nDL r0 = r2.post(r1, r0, r6, r7)
        L29:
            com.bytedance.android.annie.service.network.AnnieCall r0 = r3.LLIL(r0)
            return r0
        L2e:
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r2 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r2
            if (r2 == 0) goto L45
            java.lang.String r1 = com.bytedance.android.live.browser.jsbridge.ApiHookImpl.LIZ(r4)
            java.util.List r0 = LLIIZ(r5)
            X.0nDL r0 = r2.post(r1, r0, r6, r7)
            goto L29
        L45:
            r0 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1430310nDO.post(java.lang.String, java.util.List, java.lang.String, byte[]):com.bytedance.android.annie.service.network.AnnieCall");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.annie.service.network.AnnieCall<com.bytedance.android.annie.service.network.AnnieResponse> downloadFile(boolean r7, int r8, java.lang.String r9, java.util.List<android.util.Pair<java.lang.String, java.lang.String>> r10, java.lang.Object r11) {
        /*
            r6 = this;
            java.lang.String r0 = "url"
            r3 = r9
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0nCW r0 = X.C1429770nCW.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5 = r11
            r2 = r8
            r1 = r7
            if (r0 == 0) goto L2e
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r0 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r0
            if (r0 == 0) goto L41
            java.util.List r4 = LLIIZ(r10)
            X.0nDL r0 = r0.downloadFile(r1, r2, r3, r4, r5)
        L29:
            com.bytedance.android.annie.service.network.AnnieCall r0 = r6.LLIL(r0)
            return r0
        L2e:
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r0 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r0
            if (r0 == 0) goto L41
            java.util.List r4 = LLIIZ(r10)
            X.0nDL r0 = r0.downloadFile(r1, r2, r3, r4, r5)
            goto L29
        L41:
            r0 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1430310nDO.downloadFile(boolean, int, java.lang.String, java.util.List, java.lang.Object):com.bytedance.android.annie.service.network.AnnieCall");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.annie.service.network.AnnieCall<com.bytedance.android.annie.service.network.AnnieResponse> downloadFileStreaming(boolean r7, int r8, java.lang.String r9, java.util.List<android.util.Pair<java.lang.String, java.lang.String>> r10, java.lang.Object r11) {
        /*
            r6 = this;
            java.lang.String r0 = "url"
            r3 = r9
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0nCW r0 = X.C1429770nCW.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5 = r11
            r2 = r8
            r1 = r7
            if (r0 == 0) goto L2e
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r0 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r0
            if (r0 == 0) goto L41
            java.util.List r4 = LLIIZ(r10)
            X.0nDL r0 = r0.downloadFileStreaming(r1, r2, r3, r4, r5)
        L29:
            com.bytedance.android.annie.service.network.AnnieCall r0 = r6.LLIL(r0)
            return r0
        L2e:
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r0 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r0
            if (r0 == 0) goto L41
            java.util.List r4 = LLIIZ(r10)
            X.0nDL r0 = r0.downloadFileStreaming(r1, r2, r3, r4, r5)
            goto L29
        L41:
            r0 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1430310nDO.downloadFileStreaming(boolean, int, java.lang.String, java.util.List, java.lang.Object):com.bytedance.android.annie.service.network.AnnieCall");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.annie.service.network.AnnieCall<com.bytedance.android.annie.service.network.AnnieResponse> post(java.lang.String r9, java.util.List<android.util.Pair<java.lang.String, java.lang.String>> r10, java.lang.String r11, byte[] r12, java.lang.Boolean r13) {
        /*
            r8 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0nCW r0 = X.C1429770nCW.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            r6 = r12
            r5 = r11
            if (r0 == 0) goto L3b
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r2 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r2
            if (r2 == 0) goto L5c
            java.lang.String r3 = com.bytedance.android.live.browser.jsbridge.ApiHookImpl.LIZ(r9)
            java.util.List r4 = LLIIZ(r10)
            if (r13 == 0) goto L2e
            boolean r1 = r13.booleanValue()
        L2e:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r1)
            X.0nDL r0 = r2.post(r3, r4, r5, r6, r7)
        L36:
            com.bytedance.android.annie.service.network.AnnieCall r0 = r8.LLIL(r0)
            return r0
        L3b:
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r2 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r2
            if (r2 == 0) goto L5c
            java.lang.String r3 = com.bytedance.android.live.browser.jsbridge.ApiHookImpl.LIZ(r9)
            java.util.List r4 = LLIIZ(r10)
            if (r13 == 0) goto L53
            boolean r1 = r13.booleanValue()
        L53:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r1)
            X.0nDL r0 = r2.post(r3, r4, r5, r6, r7)
            goto L36
        L5c:
            r0 = 0
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1430310nDO.post(java.lang.String, java.util.List, java.lang.String, byte[], java.lang.Boolean):com.bytedance.android.annie.service.network.AnnieCall");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.annie.service.network.AnnieCall<com.bytedance.android.annie.service.network.AnnieResponse> uploadFile(int r10, java.lang.String r11, java.util.List<android.util.Pair<java.lang.String, java.lang.String>> r12, java.lang.String r13, byte[] r14, long r15, java.lang.String r17) {
        /*
            r9 = this;
            java.lang.String r0 = "url"
            r2 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            X.0nCW r0 = X.C1429770nCW.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r8 = r17
            r5 = r14
            r4 = r13
            r6 = r15
            r1 = r10
            if (r0 == 0) goto L31
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r0 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r0
            if (r0 == 0) goto L44
            java.util.List r3 = LLIIZ(r12)
            X.0nDL r0 = r0.uploadFile(r1, r2, r3, r4, r5, r6, r8)
        L2c:
            com.bytedance.android.annie.service.network.AnnieCall r0 = r9.LLIL(r0)
            return r0
        L31:
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r0 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r0
            if (r0 == 0) goto L44
            java.util.List r3 = LLIIZ(r12)
            X.0nDL r0 = r0.uploadFile(r1, r2, r3, r4, r5, r6, r8)
            goto L2c
        L44:
            r0 = 0
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1430310nDO.uploadFile(int, java.lang.String, java.util.List, java.lang.String, byte[], long, java.lang.String):com.bytedance.android.annie.service.network.AnnieCall");
    }
}
