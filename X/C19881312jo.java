package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.util.ArrayList;
import okhttp3.Call;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Converter;
import retrofit2.Response;

/* renamed from: X.12jo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19881312jo<T> implements Call<T> {
    public final C19878212jJ a;
    public final Object[] b;
    public final Call.Factory c;
    public final Converter<ResponseBody, T> d;
    public volatile boolean e;
    public okhttp3.Call f;
    public Throwable g;
    public boolean h;

    @Override // retrofit2.Call
    public final void cancel() {
        okhttp3.Call call;
        this.e = true;
        synchronized (this) {
            call = this.f;
        }
        if (call != null) {
            call.cancel();
        }
    }

    public final Object clone() {
        return new C19881312jo(this.a, this.b, this.c, this.d);
    }

    @Override // retrofit2.Call
    public final retrofit2.Call clone() {
        return new C19881312jo(this.a, this.b, this.c, this.d);
    }

    @Override // retrofit2.Call
    public final boolean isCanceled() {
        boolean z = true;
        if (this.e) {
            return true;
        }
        synchronized (this) {
            okhttp3.Call call = this.f;
            if (call == null || !call.isCanceled()) {
                z = false;
            }
        }
        return z;
    }

    @Override // retrofit2.Call
    public final Response<T> execute() {
        okhttp3.Call callLIZ;
        synchronized (this) {
            if (!this.h) {
                this.h = true;
                Throwable th = this.g;
                if (th != null) {
                    if (!(th instanceof IOException)) {
                        if (th instanceof RuntimeException) {
                            throw ((RuntimeException) th);
                        }
                        throw ((Error) th);
                    }
                    throw ((IOException) th);
                }
                callLIZ = this.f;
                if (callLIZ == null) {
                    try {
                        callLIZ = LIZ();
                        this.f = callLIZ;
                    } catch (IOException | Error | RuntimeException e) {
                        C19882112jw.LJIILIIL(e);
                        this.g = e;
                        throw e;
                    }
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.e) {
            callLIZ.cancel();
        }
        return LIZIZ(callLIZ.execute());
    }

    @Override // retrofit2.Call
    public final synchronized Request request() {
        okhttp3.Call call = this.f;
        if (call != null) {
            return call.request();
        }
        Throwable th = this.g;
        if (th != null) {
            if (!(th instanceof IOException)) {
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                throw ((Error) th);
            }
            throw new RuntimeException("Unable to create request.", this.g);
        }
        try {
            okhttp3.Call callLIZ = LIZ();
            this.f = callLIZ;
            return callLIZ.request();
        } catch (IOException e) {
            this.g = e;
            throw new RuntimeException("Unable to create request.", e);
        } catch (Error e2) {
            e = e2;
            C19882112jw.LJIILIIL(e);
            this.g = e;
            throw e;
        } catch (RuntimeException e3) {
            e = e3;
            C19882112jw.LJIILIIL(e);
            this.g = e;
            throw e;
        }
    }

    public final okhttp3.Call LIZ() {
        HttpUrl httpUrlResolve;
        Call.Factory factory = this.c;
        C19878212jJ c19878212jJ = this.a;
        Object[] objArr = this.b;
        AbstractC19878712jO<?>[] abstractC19878712jOArr = c19878212jJ.LJIIIZ;
        int length = objArr.length;
        if (length == abstractC19878712jOArr.length) {
            C19881212jn c19881212jn = new C19881212jn(c19878212jJ.LIZJ, c19878212jJ.LIZIZ, c19878212jJ.LIZLLL, c19878212jJ.LJ, c19878212jJ.LJFF, c19878212jJ.LJI, c19878212jJ.LJII, c19878212jJ.LJIIIIZZ);
            if (c19878212jJ.LJIIJ) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(objArr[i]);
                abstractC19878712jOArr[i].LIZ(c19881212jn, objArr[i]);
            }
            HttpUrl.Builder builder = c19881212jn.LIZLLL;
            if (builder != null) {
                httpUrlResolve = builder.build();
            } else {
                httpUrlResolve = c19881212jn.LIZIZ.resolve(c19881212jn.LIZJ);
                if (httpUrlResolve == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Malformed URL. Base: ");
                    sb.append(c19881212jn.LIZIZ);
                    sb.append(", Relative: ");
                    sb.append(c19881212jn.LIZJ);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }
            final RequestBody requestBodyCreate = c19881212jn.LJIIJ;
            if (requestBodyCreate == null) {
                FormBody.Builder builder2 = c19881212jn.LJIIIZ;
                if (builder2 != null) {
                    requestBodyCreate = builder2.build();
                } else {
                    MultipartBody.Builder builder3 = c19881212jn.LJIIIIZZ;
                    if (builder3 != null) {
                        requestBodyCreate = builder3.build();
                    } else if (c19881212jn.LJII) {
                        requestBodyCreate = RequestBody.create((MediaType) null, new byte[0]);
                    }
                }
            }
            final MediaType mediaType = c19881212jn.LJI;
            if (mediaType != null) {
                if (requestBodyCreate != null) {
                    requestBodyCreate = new RequestBody(requestBodyCreate, mediaType) { // from class: X.12jt
                        public final RequestBody LIZ;
                        public final MediaType LIZIZ;

                        @Override // okhttp3.RequestBody
                        public final MediaType contentType() {
                            return this.LIZIZ;
                        }

                        @Override // okhttp3.RequestBody
                        public final long contentLength() {
                            return this.LIZ.contentLength();
                        }

                        @Override // okhttp3.RequestBody
                        public final void writeTo(BufferedSink bufferedSink) {
                            this.LIZ.writeTo(bufferedSink);
                        }

                        {
                            this.LIZ = requestBodyCreate;
                            this.LIZIZ = mediaType;
                        }
                    };
                } else {
                    c19881212jn.LJFF.add("Content-Type", mediaType.toString());
                }
            }
            Request.Builder builder4 = c19881212jn.LJ;
            builder4.url(httpUrlResolve);
            builder4.headers(c19881212jn.LJFF.build());
            builder4.method(c19881212jn.LIZ, requestBodyCreate);
            builder4.tag(C1637450sbU.class, new C1637450sbU(c19878212jJ.LIZ, arrayList));
            okhttp3.Call callNewCall = factory.newCall(builder4.build());
            if (callNewCall != null) {
                return callNewCall;
            }
            throw new NullPointerException("Call.Factory returned null.");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Argument count (");
        sb2.append(length);
        sb2.append(") doesn't match expected count (");
        sb2.append(abstractC19878712jOArr.length);
        sb2.append(")");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    @Override // retrofit2.Call
    public final void enqueue(final Callback<T> callback) {
        okhttp3.Call call;
        Throwable th;
        C19882112jw.LIZ(callback, "callback == null");
        synchronized (this) {
            if (!this.h) {
                this.h = true;
                call = this.f;
                th = this.g;
                if (call == null && th == null) {
                    try {
                        okhttp3.Call callLIZ = LIZ();
                        this.f = callLIZ;
                        call = callLIZ;
                    } catch (Throwable th2) {
                        th = th2;
                        C19882112jw.LJIILIIL(th);
                        this.g = th;
                    }
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (th != null) {
            callback.onFailure(this, th);
            return;
        }
        if (this.e) {
            call.cancel();
        }
        call.enqueue(new okhttp3.Callback() { // from class: X.0sbq
            @Override // okhttp3.Callback
            public final void onFailure(okhttp3.Call call2, IOException iOException) throws Throwable {
                try {
                    callback.onFailure(this.LIZIZ, iOException);
                } catch (Throwable th3) {
                    C19882112jw.LJIILIIL(th3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                }
            }

            @Override // okhttp3.Callback
            public final void onResponse(okhttp3.Call call2, okhttp3.Response response) throws Throwable {
                try {
                    try {
                        callback.onResponse(this.LIZIZ, this.LIZIZ.LIZIZ(response));
                    } catch (Throwable th3) {
                        C19882112jw.LJIILIIL(th3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                    }
                } catch (Throwable th4) {
                    C19882112jw.LJIILIIL(th4);
                    try {
                        callback.onFailure(this.LIZIZ, th4);
                    } catch (Throwable th5) {
                        C19882112jw.LJIILIIL(th5);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                    }
                }
            }
        });
    }

    public final Response<T> LIZIZ(okhttp3.Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        Response.Builder builderNewBuilder = response.newBuilder();
        final MediaType mediaTypeContentType = responseBodyBody.contentType();
        final long jContentLength = responseBodyBody.contentLength();
        builderNewBuilder.body(new ResponseBody(mediaTypeContentType, jContentLength) { // from class: X.12jq
            public final MediaType a;
            public final long b;

            @Override // okhttp3.ResponseBody
            public final long contentLength() {
                return this.b;
            }

            @Override // okhttp3.ResponseBody
            public final MediaType contentType() {
                return this.a;
            }

            @Override // okhttp3.ResponseBody
            public final BufferedSource source() {
                throw new IllegalStateException("Cannot read raw response body of a converted body.");
            }

            {
                this.a = mediaTypeContentType;
                this.b = jContentLength;
            }
        });
        okhttp3.Response responseBuild = builderNewBuilder.build();
        int iCode = responseBuild.code();
        if (iCode >= 200 && iCode < 300) {
            if (iCode != 204 && iCode != 205) {
                C19881612jr c19881612jr = new C19881612jr(responseBodyBody);
                try {
                    T tConvert = this.d.convert(c19881612jr);
                    if (responseBuild.isSuccessful()) {
                        return new retrofit2.Response<>(responseBuild, tConvert);
                    }
                    throw new IllegalArgumentException("rawResponse must be successful response");
                } catch (RuntimeException e) {
                    IOException iOException = c19881612jr.c;
                    if (iOException == null) {
                        throw e;
                    }
                    throw iOException;
                }
            }
            responseBodyBody.close();
            if (responseBuild.isSuccessful()) {
                return new retrofit2.Response<>(responseBuild, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        try {
            Buffer buffer = new Buffer();
            responseBodyBody.source().readAll(buffer);
            C19882112jw.LIZ(ResponseBody.create(responseBodyBody.contentType(), responseBodyBody.contentLength(), buffer), "body == null");
            if (!responseBuild.isSuccessful()) {
                return new retrofit2.Response<>(responseBuild, null);
            }
            throw new IllegalArgumentException("rawResponse should not be successful response");
        } finally {
            responseBodyBody.close();
        }
    }

    public C19881312jo(C19878212jJ c19878212jJ, Object[] objArr, Call.Factory factory, Converter<ResponseBody, T> converter) {
        this.a = c19878212jJ;
        this.b = objArr;
        this.c = factory;
        this.d = converter;
    }
}
