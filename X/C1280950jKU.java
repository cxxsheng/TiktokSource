package X;

import android.text.TextUtils;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: X.0jKU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280950jKU extends C1280980jKX<Response> {
    public final Interceptor.Chain LIZ;
    public final Response LIZIZ;

    @Override // X.C1280960jKV
    public final InterfaceC1280970jKW<Response> createCallback() {
        return new C1280960jKV<Response>() { // from class: X.0jKa
            @Override // X.C1280960jKV, X.InterfaceC1280970jKW
            public final Object onVerifyFail() {
                return this.LIZ.LIZIZ;
            }

            @Override // X.C1280960jKV, X.InterfaceC1280970jKW
            public final Object onVerifySuccess() {
                this.LIZ.LIZ.request().url().toString();
                Interceptor.Chain chain = this.LIZ.LIZ;
                Request request = chain.request();
                String strValueOf = String.valueOf(System.currentTimeMillis());
                HttpUrl httpUrlUrl = request.url();
                Request.Builder builderNewBuilder = request.newBuilder();
                builderNewBuilder.url(httpUrlUrl);
                FormBody formBody = (FormBody) request.body();
                if (formBody != null && formBody.size() > 0) {
                    FormBody.Builder builder = new FormBody.Builder();
                    for (int i = 0; i < formBody.size(); i++) {
                        if (TextUtils.equals(formBody.encodedName(i), "_rticket")) {
                            builder.addEncoded(formBody.encodedName(i), strValueOf);
                        } else {
                            builder.addEncoded(formBody.encodedName(i), formBody.encodedValue(i));
                        }
                    }
                    builderNewBuilder.method(request.method(), builder.build());
                }
                return chain.proceed(builderNewBuilder.build());
            }
        };
    }

    public C1280950jKU(Interceptor.Chain chain, Response response) {
        this.LIZ = chain;
        this.LIZIZ = response;
    }
}
