package X;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.lynx.service.network.NetApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.ExpandCallback;
import com.bytedance.retrofit2.RequestBuilder;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.http.RequestContext;
import com.lynx.jsbridge.network.HttpRequest;
import com.lynx.jsbridge.network.HttpResponse;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.service.LynxHttpRequestCallback;
import com.lynx.tasm.utils.ReadableMapUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1Em7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2295321Em7 implements Runnable {
    public CallbackRunnable _d_p;
    public final HttpRequest a;
    public final LynxHttpRequestCallback b;
    public final AtomicBoolean c = new AtomicBoolean(false);

    @Override // java.lang.Runnable
    public final void run() {
        TypedByteArray typedByteArray;
        Call<TypedInput> callDoPost;
        HttpRequest httpRequest = this.a;
        String str = httpRequest.LIZ;
        String str2 = httpRequest.LIZIZ;
        JavaOnlyMap javaOnlyMap = httpRequest.LIZLLL;
        if (str2 != null) {
            JavaOnlyMap javaOnlyMap2 = httpRequest.LJ;
            boolean z = javaOnlyMap2.getBoolean("needCommonParams", true);
            ReadableMap map = javaOnlyMap2.getMap("params", new JavaOnlyMap());
            int i = javaOnlyMap2.getInt("priorityLevel", 1);
            Map<String, String> mapConvertReadableMapToStringStringMap = ReadableMapUtils.ConvertReadableMapToStringStringMap(map);
            try {
                Pair<String, String> url = UrlUtils.parseUrl(str2, mapConvertReadableMapToStringStringMap);
                String str3 = (String) url.second;
                String str4 = (String) url.first;
                InterfaceC1532660psT interfaceC1532660psT = C1532620psP.LIZ;
                if (interfaceC1532660psT == null) {
                    interfaceC1532660psT = new InterfaceC1532660psT() { // from class: X.0psV
                        /* JADX WARN: Removed duplicated region for block: B:11:0x0065  */
                        @Override // X.InterfaceC1532660psT
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final X.InterfaceC1532670psU LIZ(java.lang.String r11) {
                            /*
                                r10 = this;
                                X.0psX r1 = new X.0psX
                                r1.<init>()
                                com.bytedance.retrofit2.Retrofit$Builder r6 = new com.bytedance.retrofit2.Retrofit$Builder
                                r6.<init>()
                                r6.setEndpoint(r11)
                                com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor r0 = new com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor
                                r0.<init>()
                                r6.httpExecutor(r0)
                                com.bytedance.ttnet.retrofit.SsInterceptor r0 = new com.bytedance.ttnet.retrofit.SsInterceptor
                                r0.<init>()
                                r6.addInterceptor(r0)
                                r6.client(r1)
                                r2 = 8400100(0x802ce4, float:1.1771047E-38)
                                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
                                if (r0 != 0) goto L65
                                r1 = 0
                                java.lang.Object[] r7 = new java.lang.Object[r1]
                                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
                                if (r0 != 0) goto L65
                                com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                r2.<init>()
                                com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
                                java.lang.String r0 = "()Lcom/bytedance/retrofit2/Retrofit;"
                                r9.<init>(r1, r0)
                                r0 = 186696008(0xb20c148, float:3.0960288E-32)
                                r9.setHashTokenValue(r0)
                                r9.psm = r1
                                r3 = 8400100(0x802ce4, float:1.1771047E-38)
                                java.lang.String r4 = "com/bytedance/retrofit2/Retrofit$Builder"
                                java.lang.String r5 = "build"
                                java.lang.String r8 = "com.bytedance.retrofit2.Retrofit"
                                com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
                                boolean r0 = r1.isIntercept()
                                if (r0 == 0) goto L65
                                java.lang.Object r0 = r1.getReturnValue()
                                com.bytedance.retrofit2.Retrofit r0 = (com.bytedance.retrofit2.Retrofit) r0
                            L5f:
                                X.0psW r1 = new X.0psW
                                r1.<init>(r0)
                                return r1
                            L65:
                                com.bytedance.retrofit2.Retrofit r0 = r6.build()
                                goto L5f
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1532680psV.LIZ(java.lang.String):X.0psU");
                        }
                    };
                }
                InterfaceC1532670psU interfaceC1532670psULIZ = interfaceC1532660psT.LIZ(str4);
                Map<String, String> mapConvertReadableMapToStringStringMap2 = ReadableMapUtils.ConvertReadableMapToStringStringMap(javaOnlyMap);
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : mapConvertReadableMapToStringStringMap2.entrySet()) {
                    if (entry.getValue() != null) {
                        arrayList.add(new Header(entry.getKey(), entry.getValue()));
                    }
                }
                RequestContext requestContext = new RequestContext();
                requestContext.isCustomizedCookie = this.a.LIZLLL.hasKey("Cookie");
                if (str.equalsIgnoreCase("GET")) {
                    if (i == 0) {
                        callDoPost = ((NetApi) interfaceC1532670psULIZ.create(NetApi.class)).doGetLow(z, -1, str3, mapConvertReadableMapToStringStringMap, arrayList, requestContext);
                    } else if (i == 2) {
                        callDoPost = ((NetApi) interfaceC1532670psULIZ.create(NetApi.class)).doGetHigh(z, -1, str3, mapConvertReadableMapToStringStringMap, arrayList, requestContext);
                    } else if (i == 3) {
                        callDoPost = ((NetApi) interfaceC1532670psULIZ.create(NetApi.class)).doGetImmediate(z, -1, str3, mapConvertReadableMapToStringStringMap, arrayList, requestContext);
                    } else {
                        callDoPost = ((NetApi) interfaceC1532670psULIZ.create(NetApi.class)).doGet(z, -1, str3, mapConvertReadableMapToStringStringMap, arrayList, requestContext);
                    }
                } else if (str.equalsIgnoreCase("POST")) {
                    String string = javaOnlyMap.getString("Content-Type");
                    byte[] bArr = this.a.LIZJ;
                    if (bArr != null) {
                        typedByteArray = new TypedByteArray(string, bArr, new String[0]);
                    } else {
                        typedByteArray = new TypedByteArray(string, new byte[0], new String[0]);
                    }
                    if (i == 0) {
                        callDoPost = ((NetApi) interfaceC1532670psULIZ.create(NetApi.class)).doPostLow(z, -1, str3, mapConvertReadableMapToStringStringMap, arrayList, typedByteArray, requestContext);
                    } else if (i == 2) {
                        callDoPost = ((NetApi) interfaceC1532670psULIZ.create(NetApi.class)).doPostHigh(z, -1, str3, mapConvertReadableMapToStringStringMap, arrayList, typedByteArray, requestContext);
                    } else if (i == 3) {
                        callDoPost = ((NetApi) interfaceC1532670psULIZ.create(NetApi.class)).doPostImmediate(z, -1, str3, mapConvertReadableMapToStringStringMap, arrayList, typedByteArray, requestContext);
                    } else {
                        callDoPost = ((NetApi) interfaceC1532670psULIZ.create(NetApi.class)).doPost(z, -1, str3, mapConvertReadableMapToStringStringMap, arrayList, typedByteArray, requestContext);
                    }
                } else {
                    throw new IllegalArgumentException("Unsupported HTTP Method.");
                }
                callDoPost.enqueue(new ExpandCallback<TypedInput>() { // from class: X.1Em6
                    @Override // com.bytedance.retrofit2.ExpandCallback
                    public final void onAsyncPreRequest(RequestBuilder requestBuilder) {
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<TypedInput> call, SsResponse<TypedInput> ssResponse) {
                    }

                    @Override // com.bytedance.retrofit2.ExpandCallback
                    public final void onAsyncResponse(Call<TypedInput> call, SsResponse<TypedInput> ssResponse) {
                        if (!this.a.c.compareAndSet(false, true)) {
                            return;
                        }
                        final RunnableC2295321Em7 runnableC2295321Em7 = this.a;
                        runnableC2295321Em7.getClass();
                        final HttpResponse httpResponse = new HttpResponse();
                        httpResponse.LIZJ = runnableC2295321Em7.a.LIZIZ;
                        try {
                            try {
                                TraceEvent.beginSection("NetworkModule.callback", new HashMap<String, String>(httpResponse) { // from class: com.bytedance.lynx.service.network.LynxHttpService$NetTask$1
                                    public final /* synthetic */ HttpResponse val$response;

                                    {
                                        this.val$response = httpResponse;
                                        put("url", httpResponse.getUrl());
                                    }
                                });
                                httpResponse.LIZ = ssResponse.code();
                                RunnableC2295321Em7.LIZ(httpResponse, ssResponse.headers());
                                if (ssResponse.body() != null) {
                                    httpResponse.LJ = RunnableC2295321Em7.LIZJ(ssResponse.body().in());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ly.se.n.LynxHttpService$NetTask", "onRequestResponse", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(e.getClass().getSimpleName());
                                sb.append(Constants.COLON_SEPARATOR);
                                sb.append(e.getMessage());
                                RunnableC2295321Em7.LIZIZ(httpResponse, StringBuilderCache.release(sb), 499, 0);
                                if (call != null) {
                                }
                            }
                            TraceEvent.endSection("NetworkModule.callback");
                            LLog.i("NetworkModule", "onRequestResponse");
                            runnableC2295321Em7.b.invoke(httpResponse);
                        } finally {
                            if (call != null) {
                                call.cancel();
                            }
                        }
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<TypedInput> call, Throwable th) {
                        if (!this.a.c.compareAndSet(false, true)) {
                            return;
                        }
                        RunnableC2295321Em7 runnableC2295321Em7 = this.a;
                        runnableC2295321Em7.getClass();
                        HttpResponse httpResponse = new HttpResponse();
                        httpResponse.LIZJ = runnableC2295321Em7.a.LIZIZ;
                        if (th instanceof NetworkNotAvailabeException) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(th.getClass().getSimpleName());
                            sb.append(Constants.COLON_SEPARATOR);
                            sb.append(th.getMessage());
                            RunnableC2295321Em7.LIZIZ(httpResponse, StringBuilderCache.release(sb), 499, ((NetworkNotAvailabeException) th).getCronetInternalErrorCode());
                        } else if (th instanceof CronetIOException) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(th.getClass().getSimpleName());
                            sb2.append(Constants.COLON_SEPARATOR);
                            sb2.append(th.getMessage());
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            CronetIOException cronetIOException = (CronetIOException) th;
                            sb2.append(cronetIOException.getStatusCode());
                            RunnableC2295321Em7.LIZIZ(httpResponse, StringBuilderCache.release(sb2), cronetIOException.getStatusCode(), cronetIOException.getCronetInternalErrorCode());
                        } else if (th instanceof HttpResponseException) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(th.getClass().getSimpleName());
                            sb3.append(Constants.COLON_SEPARATOR);
                            sb3.append(th.getMessage());
                            sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            HttpResponseException httpResponseException = (HttpResponseException) th;
                            sb3.append(httpResponseException.getStatusCode());
                            RunnableC2295321Em7.LIZIZ(httpResponse, StringBuilderCache.release(sb3), httpResponseException.getStatusCode(), 0);
                        } else if (th instanceof Exception) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(th.getClass().getSimpleName());
                            sb4.append(Constants.COLON_SEPARATOR);
                            sb4.append(th.getMessage());
                            RunnableC2295321Em7.LIZIZ(httpResponse, StringBuilderCache.release(sb4), 499, 0);
                        }
                        LLog.i("NetworkModule", "onRequestFailure");
                        runnableC2295321Em7.b.invoke(httpResponse);
                    }
                });
                return;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.se.n.LynxHttpService$NetTask", "callFromRequest", "java/io/IOException", ProfileManager.VERSION);
                throw new IllegalArgumentException("Unsupported HTTP url. url is not valid.");
            }
        }
        throw new IllegalArgumentException("Unsupported HTTP url. url is empty.");
    }

    public static byte[] LIZJ(InputStream inputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = bufferedInputStream.read(bArr);
            if (i == -1) {
                bufferedInputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public RunnableC2295321Em7(HttpRequest httpRequest, LynxHttpRequestCallback lynxHttpRequestCallback) {
        this.a = httpRequest;
        this.b = lynxHttpRequestCallback;
    }

    public static void LIZ(HttpResponse httpResponse, List list) {
        ArrayList arrayList = new ArrayList();
        JavaOnlyMap httpHeaders = httpResponse.getHttpHeaders();
        Iterator it = list.iterator();
        String name = "set-cookie";
        while (it.hasNext()) {
            Header header = (Header) it.next();
            if ("set-cookie".equalsIgnoreCase(header.getName())) {
                name = header.getName();
                arrayList.add(header.getValue());
            } else {
                httpHeaders.putString(header.getName(), header.getValue());
            }
        }
        if (arrayList.size() > 0) {
            StringBuilder sb = new StringBuilder();
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                while (true) {
                    sb.append((CharSequence) it2.next());
                    if (!it2.hasNext()) {
                        break;
                    } else {
                        sb.append((CharSequence) ", ");
                    }
                }
            }
            httpHeaders.putString(name, sb.toString());
        }
    }

    public static void LIZIZ(HttpResponse httpResponse, String str, int i, int i2) {
        httpResponse.LIZIZ = str;
        httpResponse.LIZ = i;
        httpResponse.getCustomInfo().put("clientCode", Integer.valueOf(i2));
        httpResponse.getCustomInfo().put("errorMessage", str);
    }
}
