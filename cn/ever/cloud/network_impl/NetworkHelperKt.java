package cn.ever.cloud.network_impl;

import cn.ever.cloud.network.retrofit.NetCall;
import cn.ever.cloud.network.retrofit.NetRequest;
import cn.ever.cloud.network.retrofit.NetResponse;
import cn.ever.cloud.network.retrofit.NetTypedInput;
import cn.ever.cloud.network.retrofit.NetTypedOutput;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class NetworkHelperKt {
    public static final NetCall toNetCall(final SsCall toNetCall) {
        Intrinsics.checkNotNullParameter(toNetCall, "$this$toNetCall");
        return new NetCall() { // from class: cn.ever.cloud.network_impl.NetworkHelperKt.toNetCall.1
            @Override // cn.ever.cloud.network.retrofit.NetCall
            public void cancel() {
                toNetCall.cancel();
            }

            @Override // cn.ever.cloud.network.retrofit.NetCall
            public NetResponse execute() {
                Response responseExecute = toNetCall.execute();
                if (responseExecute != null) {
                    return NetworkHelperKt.toNetResponse(responseExecute);
                }
                return null;
            }

            @Override // cn.ever.cloud.network.retrofit.NetCall
            public NetRequest getRequest() {
                Request request = toNetCall.getRequest();
                if (request != null) {
                    return NetworkHelperKt.toNetRequest(request);
                }
                return null;
            }

            @Override // cn.ever.cloud.network.retrofit.NetCall
            public boolean setThrottleNetSpeed(long j) {
                return toNetCall.setThrottleNetSpeed(j);
            }
        };
    }

    public static final NetTypedInput toNetTypedInput(final TypedInput toNetTypedInput) {
        Intrinsics.checkNotNullParameter(toNetTypedInput, "$this$toNetTypedInput");
        return new NetTypedInput() { // from class: cn.ever.cloud.network_impl.NetworkHelperKt.toNetTypedInput.1
            @Override // cn.ever.cloud.network.retrofit.NetTypedInput
            public InputStream in() {
                return toNetTypedInput.in();
            }

            @Override // cn.ever.cloud.network.retrofit.NetTypedInput
            public long length() {
                return toNetTypedInput.length();
            }

            @Override // cn.ever.cloud.network.retrofit.NetTypedInput
            public String mimeType() {
                return toNetTypedInput.mimeType();
            }
        };
    }

    public static final NetTypedOutput toNetTypedOutput(final TypedOutput toNetTypedOutput) {
        Intrinsics.checkNotNullParameter(toNetTypedOutput, "$this$toNetTypedOutput");
        return new NetTypedOutput() { // from class: cn.ever.cloud.network_impl.NetworkHelperKt.toNetTypedOutput.1
            @Override // cn.ever.cloud.network.retrofit.NetTypedOutput
            public String fileName() {
                return toNetTypedOutput.fileName();
            }

            @Override // cn.ever.cloud.network.retrofit.NetTypedOutput
            public long length() {
                return toNetTypedOutput.length();
            }

            @Override // cn.ever.cloud.network.retrofit.NetTypedOutput
            public String mimeType() {
                return toNetTypedOutput.mimeType();
            }

            @Override // cn.ever.cloud.network.retrofit.NetTypedOutput
            public void writeTo(OutputStream outputStream) {
                toNetTypedOutput.writeTo(outputStream);
            }
        };
    }

    public static final TypedOutput toTypedOutput(final NetTypedOutput toTypedOutput) {
        Intrinsics.checkNotNullParameter(toTypedOutput, "$this$toTypedOutput");
        return new TypedOutput() { // from class: cn.ever.cloud.network_impl.NetworkHelperKt.toTypedOutput.1
            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public String md5Stub() {
                return null;
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public String fileName() {
                return toTypedOutput.fileName();
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public long length() {
                return toTypedOutput.length();
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
            public String mimeType() {
                return toTypedOutput.mimeType();
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public void writeTo(OutputStream outputStream) {
                toTypedOutput.writeTo(outputStream);
            }
        };
    }

    public static final NetRequest toNetRequest(Request toNetRequest) {
        Intrinsics.checkNotNullParameter(toNetRequest, "$this$toNetRequest");
        String method = toNetRequest.getMethod();
        Intrinsics.checkNotNullExpressionValue(method, "method");
        String url = toNetRequest.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "url");
        List<Header> headers = toNetRequest.getHeaders();
        Intrinsics.checkNotNullExpressionValue(headers, "headers");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(headers, 10));
        for (Header it : headers) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            arrayList.add(TuplesKt.to(it.getName(), it.getValue()));
        }
        Map map = MapsKt__MapsKt.toMap(arrayList);
        TypedOutput body = toNetRequest.getBody();
        Intrinsics.checkNotNullExpressionValue(body, "body");
        return new NetRequest(method, url, map, toNetTypedOutput(body), toNetRequest.getPriorityLevel(), toNetRequest.isResponseStreaming(), toNetRequest.getMaxLength(), toNetRequest.isAddCommonParam(), toNetRequest.getExtraInfo());
    }

    public static final NetResponse toNetResponse(Response toNetResponse) {
        Intrinsics.checkNotNullParameter(toNetResponse, "$this$toNetResponse");
        int status = toNetResponse.getStatus();
        String reason = toNetResponse.getReason();
        List<Header> headers = toNetResponse.getHeaders();
        Intrinsics.checkNotNullExpressionValue(headers, "headers");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(headers, 10));
        for (Header it : headers) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            arrayList.add(TuplesKt.to(it.getName(), it.getValue()));
        }
        Map map = MapsKt__MapsKt.toMap(arrayList);
        TypedInput body = toNetResponse.getBody();
        Intrinsics.checkNotNullExpressionValue(body, "body");
        return new NetResponse(status, reason, map, toNetTypedInput(body), toNetResponse.getExtraInfo());
    }

    public static final Request toSsRequest(NetRequest toSsRequest) {
        TypedOutput typedOutput;
        Intrinsics.checkNotNullParameter(toSsRequest, "$this$toSsRequest");
        String method = toSsRequest.getMethod();
        String url = toSsRequest.getUrl();
        Map<String, String> headers = toSsRequest.getHeaders();
        ArrayList arrayList = new ArrayList(headers.size());
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            arrayList.add(new Header(entry.getKey(), entry.getValue()));
        }
        NetTypedOutput body = toSsRequest.getBody();
        if (body != null) {
            typedOutput = toTypedOutput(body);
        } else {
            typedOutput = null;
        }
        return new Request(method, url, arrayList, typedOutput, toSsRequest.getPriorityLevel(), toSsRequest.getResponseStreaming(), toSsRequest.getMaxLength(), toSsRequest.getAddCommonParams(), toSsRequest.getExtraInfo());
    }
}
