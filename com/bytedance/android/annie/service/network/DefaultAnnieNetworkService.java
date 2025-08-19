package com.bytedance.android.annie.service.network;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class DefaultAnnieNetworkService implements IAnnieNetworkService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(7));

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final InputStream doPost(String url, String contentType, Map<String, String> headers, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(params, "params");
        return null;
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final String getHostDomain() {
        return "";
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final String getNetworkAccessType() {
        return "";
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final void handleFetchError(View view, String url, String method, Throwable throwable) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final void handleStatusCodeInterception(JsonObject jsonObject, Context context) {
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final Map<String, String> getCommonParams() {
        return MapsKt__MapsKt.emptyMap();
    }

    public final AnnieCall<AnnieResponse> LLIIZ() {
        return (AnnieCall) this.LIZ.getValue();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final AnnieCall<AnnieResponse> get(String url, List<Pair<String, String>> headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return LLIIZ();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final AnnieCall<AnnieResponse> get(String url, List<Pair<String, String>> list, Boolean bool) {
        Intrinsics.checkNotNullParameter(url, "url");
        return LLIIZ();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final AnnieCall<AnnieResponse> post(String url, List<Pair<String, String>> headers, String mediaType, byte[] body) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(body, "body");
        return LLIIZ();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final AnnieCall<AnnieResponse> post(String url, List<Pair<String, String>> list, String str, byte[] bArr, Boolean bool) {
        Intrinsics.checkNotNullParameter(url, "url");
        return LLIIZ();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final AnnieCall<AnnieResponse> downloadFile(boolean z, int i, String url, List<Pair<String, String>> headers, Object extraInfo) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        return LLIIZ();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final AnnieCall<AnnieResponse> downloadFileStreaming(boolean z, int i, String url, List<Pair<String, String>> headers, Object extraInfo) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        return LLIIZ();
    }

    @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
    public final AnnieCall<AnnieResponse> uploadFile(int i, String url, List<Pair<String, String>> headers, String mediaType, byte[] body, long j, String md5Stub) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(md5Stub, "md5Stub");
        return LLIIZ();
    }
}
