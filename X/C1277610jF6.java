package X;

import com.GlobalProxyLancet;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpMethod;
import okio.BufferedSink;

/* renamed from: X.0jF6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277610jF6 implements InterfaceC1292740jdV {
    public final OkHttpClient LIZ;

    public C1277610jF6() {
        OkHttpClient.Builder builderNewBuilder = new OkHttpClient().newBuilder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builderNewBuilder.connectTimeout(60000L, timeUnit);
        builderNewBuilder.readTimeout(60000L, timeUnit);
        builderNewBuilder.writeTimeout(60000L, timeUnit);
        builderNewBuilder.followRedirects(false);
        builderNewBuilder.followSslRedirects(false);
        this.LIZ = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
    }

    @Override // com.bytedance.retrofit2.client.Client
    public final SsCall newSsCall(final Request request) {
        if (request != null) {
            return new AbstractC1277600jF5(this, request) { // from class: X.0jF4
                public final Request a;
                public final Call b;
                public final String c;
                public final /* synthetic */ C1277610jF6 d;

                @Override // com.bytedance.retrofit2.client.SsCall
                public final Request getRequest() {
                    return this.a;
                }

                @Override // com.bytedance.retrofit2.client.SsCall
                public final void cancel() {
                    this.b.cancel();
                }

                @Override // com.bytedance.retrofit2.client.SsCall
                public final Response execute() {
                    byte[] bytes;
                    okhttp3.Response responseExecute = this.b.execute();
                    String str = this.c;
                    int iCode = responseExecute.code();
                    String strMessage = responseExecute.message();
                    Headers headers = responseExecute.headers();
                    Intrinsics.checkNotNullExpressionValue(headers, "headers(...)");
                    ArrayList arrayList = new ArrayList();
                    int size = headers.size();
                    for (int i = 0; i < size; i++) {
                        arrayList.add(i, new Header(headers.name(i), headers.value(i)));
                    }
                    Intrinsics.checkNotNull(responseExecute);
                    String strHeader = responseExecute.header("Content-Type");
                    ResponseBody responseBodyBody = responseExecute.body();
                    if (responseBodyBody == null || (bytes = responseBodyBody.bytes()) == null) {
                        bytes = "".getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    }
                    return new Response(str, iCode, strMessage, arrayList, new TypedByteArray(strHeader, bytes, new String[0]));
                }

                /* JADX WARN: Type inference failed for: r0v5, types: [T, okhttp3.MediaType] */
                {
                    RequestBody requestBodyCreate;
                    Intrinsics.checkNotNullParameter(request, "retrofitRequest");
                    this.d = this;
                    this.a = request;
                    String url = request.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                    this.c = url;
                    Request.Builder builder = new Request.Builder();
                    builder.url(url);
                    if (!HttpMethod.permitsRequestBody(request.getMethod())) {
                        builder.method(request.getMethod(), null);
                    } else {
                        String method = request.getMethod();
                        final TypedOutput body = request.getBody();
                        if (body == null) {
                            requestBodyCreate = RequestBody.create((MediaType) null, "body=null");
                            Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
                        } else {
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            objectRef.element = MediaType.parse(body.mimeType());
                            requestBodyCreate = new RequestBody() { // from class: X.0jKc
                                @Override // okhttp3.RequestBody
                                public final long contentLength() {
                                    return body.length();
                                }

                                @Override // okhttp3.RequestBody
                                public final MediaType contentType() {
                                    return objectRef.element;
                                }

                                @Override // okhttp3.RequestBody
                                public final void writeTo(BufferedSink sink) {
                                    Intrinsics.checkNotNullParameter(sink, "sink");
                                    body.writeTo(sink.outputStream());
                                }
                            };
                        }
                        builder.method(method, requestBodyCreate);
                    }
                    List<Header> headers = request.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers, "getHeaders(...)");
                    Intrinsics.checkNotNull(builder);
                    for (Header header : headers) {
                        builder.addHeader(header.getName(), header.getValue());
                    }
                    okhttp3.Request requestBuild = builder.build();
                    Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
                    Call callNewCall = this.d.LIZ.newCall(requestBuild);
                    Intrinsics.checkNotNullExpressionValue(callNewCall, "newCall(...)");
                    this.b = callNewCall;
                }
            };
        }
        throw new RuntimeException("request is null");
    }
}
