package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.Buffer;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.http.Streaming;

/* renamed from: X.12jK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19878312jK {
    public final C19878412jL LIZ;
    public final Call.Factory LIZIZ;
    public HttpUrl LIZJ;
    public final List<Converter.Factory> LIZLLL;
    public final List<AbstractC1637480sbX> LJ;
    public final Executor LJFF;
    public final boolean LJI;

    public C19878312jK() {
        C19878412jL c19878412jL = C19878412jL.LIZ;
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LIZ = c19878412jL;
    }

    public final Retrofit LIZIZ() {
        if (this.LIZJ != null) {
            Call.Factory okHttpClient = this.LIZIZ;
            if (okHttpClient == null) {
                okHttpClient = new OkHttpClient();
            }
            Executor executorLIZJ = this.LJFF;
            if (executorLIZJ == null) {
                executorLIZJ = this.LIZ.LIZJ();
            }
            ArrayList arrayList = new ArrayList(this.LJ);
            arrayList.addAll(this.LIZ.LIZ(executorLIZJ));
            ArrayList arrayList2 = new ArrayList(((ArrayList) this.LIZLLL).size() + 1 + this.LIZ.LJ());
            arrayList2.add(new Converter.Factory() { // from class: X.12jh
                public boolean LIZ = true;

                @Override // retrofit2.Converter.Factory
                public final Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                    if (type == ResponseBody.class) {
                        if (C19882112jw.LJIIIIZZ(annotationArr, Streaming.class)) {
                            return new Converter<ResponseBody, ResponseBody>() { // from class: X.12jl
                                @Override // retrofit2.Converter
                                public final ResponseBody convert(ResponseBody responseBody) {
                                    return responseBody;
                                }
                            };
                        }
                        return new Converter<ResponseBody, ResponseBody>() { // from class: X.12jp
                            @Override // retrofit2.Converter
                            public final ResponseBody convert(ResponseBody responseBody) {
                                ResponseBody responseBody2 = responseBody;
                                try {
                                    Buffer buffer = new Buffer();
                                    responseBody2.source().readAll(buffer);
                                    return ResponseBody.create(responseBody2.contentType(), responseBody2.contentLength(), buffer);
                                } finally {
                                    responseBody2.close();
                                }
                            }
                        };
                    }
                    if (type == Void.class) {
                        return new Converter<ResponseBody, Void>() { // from class: X.12ji
                            @Override // retrofit2.Converter
                            public final Void convert(ResponseBody responseBody) {
                                responseBody.close();
                                return null;
                            }
                        };
                    }
                    if (this.LIZ && type == Unit.class) {
                        try {
                            return new Converter<ResponseBody, Unit>() { // from class: X.12jj
                                @Override // retrofit2.Converter
                                public final Unit convert(ResponseBody responseBody) {
                                    responseBody.close();
                                    return Unit.INSTANCE;
                                }
                            };
                        } catch (NoClassDefFoundError unused) {
                            this.LIZ = false;
                            return null;
                        }
                    }
                    return null;
                }

                @Override // retrofit2.Converter.Factory
                public final Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
                    if (RequestBody.class.isAssignableFrom(C19882112jw.LJFF(type))) {
                        return new Converter<RequestBody, RequestBody>() { // from class: X.12jk
                            @Override // retrofit2.Converter
                            public final RequestBody convert(RequestBody requestBody) {
                                return requestBody;
                            }
                        };
                    }
                    return null;
                }
            });
            arrayList2.addAll(this.LIZLLL);
            arrayList2.addAll(this.LIZ.LIZLLL());
            return new Retrofit(okHttpClient, this.LIZJ, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executorLIZJ, this.LJI);
        }
        throw new IllegalStateException("Base URL required.");
    }

    public final void LIZ(String str) {
        HttpUrl httpUrl = HttpUrl.get(str);
        C19882112jw.LIZ(httpUrl, "baseUrl == null");
        if ("".equals(httpUrl.pathSegments().get(r1.size() - 1))) {
            this.LIZJ = httpUrl;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("baseUrl must end in /: ");
        sb.append(httpUrl);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public C19878312jK(Retrofit retrofit) {
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        C19878412jL c19878412jL = C19878412jL.LIZ;
        this.LIZ = c19878412jL;
        this.LIZIZ = retrofit.callFactory;
        this.LIZJ = retrofit.baseUrl;
        int size = retrofit.converterFactories.size() - c19878412jL.LJ();
        for (int i = 1; i < size; i++) {
            this.LIZLLL.add(retrofit.converterFactories.get(i));
        }
        int size2 = retrofit.callAdapterFactories.size() - this.LIZ.LIZIZ();
        for (int i2 = 0; i2 < size2; i2++) {
            this.LJ.add(retrofit.callAdapterFactories.get(i2));
        }
        this.LJFF = retrofit.callbackExecutor;
        this.LJI = retrofit.validateEagerly;
    }
}
