package X;

import com.bytedance.classroom.hostapi.dependency.network.ClassroomHttpCall;
import com.bytedance.classroom.hostapi.dependency.network.HttpResponse;
import com.bytedance.classroom.hostapi.dependency.network.NameValuePair;
import com.bytedance.classroom.hostapi.foundation.IHostNetwork;
import com.bytedance.classroom.hostapi.platform.IHostALog;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostALog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zVF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902660zVF implements SsCall {
    public final Request a;
    public final IHostNetwork b;
    public ClassroomHttpCall<HttpResponse> c;

    @Override // com.bytedance.retrofit2.client.SsCall
    public final boolean setThrottleNetSpeed(long j) {
        return false;
    }

    @Override // com.bytedance.retrofit2.client.SsCall
    public final Request getRequest() {
        return this.a;
    }

    @Override // com.bytedance.retrofit2.client.SsCall
    public final void cancel() {
        try {
            ClassroomHttpCall<HttpResponse> classroomHttpCall = this.c;
            if (classroomHttpCall != null) {
                classroomHttpCall.cancel();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cla.sd.pla.abi.cla17", "can1", "java/lang/Throwable", ProfileManager.VERSION);
            IBaseHostALog iBaseHostALog = (IBaseHostALog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostALog.class));
            if (iBaseHostALog != null) {
                iBaseHostALog.e("ClassroomTransferNetworkCall", th);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.bytedance.classroom.hostapi.foundation.IHostNetwork, com.bytedance.classroom.hostapi.foundation.base.IBaseHostNetwork] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.bytedance.classroom.hostapi.foundation.IHostNetwork, com.bytedance.classroom.hostapi.foundation.base.IBaseHostNetwork] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.classroom.hostapi.foundation.IHostNetwork, com.bytedance.classroom.hostapi.foundation.base.IBaseHostNetwork] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    @Override // com.bytedance.retrofit2.client.SsCall
    public final Response execute() {
        ?? EmptyList;
        String strMimeType;
        ClassroomHttpCall<HttpResponse> classroomHttpCallPost;
        ?? EmptyList2;
        TypedInput typedByteArray;
        String method = this.a.getMethod();
        Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
        String upperCase = method.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (ArraysKt___ArraysKt.contains(new String[]{"GET", "POST"}, upperCase)) {
            List<Header> headers = this.a.getHeaders();
            int iIntValue = 0;
            if (headers != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : headers) {
                    String name = ((Header) obj).getName();
                    if (name != null && !StringsKt__StringsKt.isBlank(name)) {
                        arrayList.add(obj);
                    }
                }
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Header header = (Header) it.next();
                    String name2 = header.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    EmptyList.add(new NameValuePair(name2, header.getValue()));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String strMimeType2 = null;
            if (Intrinsics.areEqual(this.a.getMethod(), "GET")) {
                ?? r1 = this.b;
                String url = this.a.getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                classroomHttpCallPost = r1.get(url, EmptyList);
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                TypedOutput body = this.a.getBody();
                if (body != null) {
                    body.writeTo(byteArrayOutputStream);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                if (this.a.getBody() instanceof MultipartTypedOutput) {
                    ?? r12 = this.b;
                    String url2 = this.a.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                    classroomHttpCallPost = r12.get(url2, EmptyList);
                } else {
                    ?? r3 = this.b;
                    String url3 = this.a.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url3, "getUrl(...)");
                    TypedOutput body2 = this.a.getBody();
                    if (body2 != null) {
                        strMimeType = body2.mimeType();
                    } else {
                        strMimeType = null;
                    }
                    classroomHttpCallPost = r3.post(url3, EmptyList, strMimeType, byteArray);
                }
            }
            this.c = classroomHttpCallPost;
            final HttpResponse httpResponseExecute = classroomHttpCallPost.execute();
            List<NameValuePair> headers2 = httpResponseExecute.getHeaders();
            if (headers2 != null) {
                EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(headers2, 10));
                for (NameValuePair nameValuePair : headers2) {
                    EmptyList2.add(new Header(nameValuePair.getName(), nameValuePair.getValue()));
                }
            } else {
                EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            if (this.a.isResponseStreaming()) {
                typedByteArray = new TypedInput() { // from class: X.0zVG
                    @Override // com.bytedance.retrofit2.mime.TypedInput
                    public final InputStream in() {
                        byte[] body3 = httpResponseExecute.getBody();
                        if (body3 == null) {
                            body3 = new byte[0];
                        }
                        return new ByteArrayInputStream(body3);
                    }

                    @Override // com.bytedance.retrofit2.mime.TypedInput
                    public final long length() {
                        TypedOutput body3 = this.LIZ.a.getBody();
                        if (body3 != null) {
                            return body3.length();
                        }
                        return 0L;
                    }

                    @Override // com.bytedance.retrofit2.mime.TypedInput
                    public final String mimeType() {
                        TypedOutput body3 = this.LIZ.a.getBody();
                        if (body3 != null) {
                            return body3.mimeType();
                        }
                        return null;
                    }
                };
            } else {
                TypedOutput body3 = this.a.getBody();
                if (body3 != null) {
                    strMimeType2 = body3.mimeType();
                }
                typedByteArray = new TypedByteArray(strMimeType2, httpResponseExecute.getBody(), new String[0]);
            }
            String url4 = this.a.getUrl();
            Integer statusCode = httpResponseExecute.getStatusCode();
            if (statusCode != null) {
                iIntValue = statusCode.intValue();
            }
            String reason = httpResponseExecute.getReason();
            if (reason == null) {
                reason = "";
            }
            return new Response(url4, iIntValue, reason, EmptyList2, typedByteArray);
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }

    public C1902660zVF(Request request, IHostNetwork network) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(network, "network");
        this.a = request;
        this.b = network;
    }
}
