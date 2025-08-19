package X;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jF7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277620jF7 {
    public static final <T> SsResponse<T> LIZIZ(T t2, Call<Object> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Request request = call.request();
        Intrinsics.checkNotNullExpressionValue(request, "call.request()");
        SsResponse<T> response = SsResponse.success(t2, new Response(request.getUrl(), CameraPositionSearchWaitTime.DEFAULT, "", CollectionsKt__CollectionsKt.emptyList(), null));
        Intrinsics.checkNotNullExpressionValue(response, "response");
        return response;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(java.lang.String r4, java.lang.String r5, X.InterfaceC1277640jF9 r6) {
        /*
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.net.Uri r3 = android.net.Uri.parse(r5)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.util.Set r1 = r3.getQueryParameterNames()
            java.lang.String r0 = "uri.queryParameterNames"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.List r2 = kotlin.collections.CollectionsKt.toList(r1)
            X.0jF8 r0 = new java.util.Comparator<java.lang.String>() { // from class: X.0jF8
                static {
                    /*
                        X.0jF8 r0 = new X.0jF8
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0jF8) X.0jF8.a X.0jF8
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1277630jF8.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1277630jF8.<init>():void");
                }

                @Override // java.util.Comparator
                public final int compare(java.lang.String r2, java.lang.String r3) {
                    /*
                        r1 = this;
                        java.lang.String r2 = (java.lang.String) r2
                        java.lang.String r3 = (java.lang.String) r3
                        java.lang.String r0 = "o1"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        java.lang.String r0 = "o2"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                        int r0 = r2.compareTo(r3)
                        if (r0 >= 0) goto L16
                        r0 = -1
                        return r0
                    L16:
                        r0 = 1
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1277630jF8.compare(java.lang.Object, java.lang.Object):int");
                }
            }
            java.util.Collections.sort(r2, r0)
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            android.net.Uri$Builder r4 = r0.path(r4)
            r1 = 1
            if (r6 == 0) goto L97
            java.util.List r0 = r6.LIZIZ()
            if (r0 == 0) goto L64
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r1) goto L64
            java.util.Iterator r2 = r2.iterator()
        L43:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Laf
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.List r0 = r6.LIZIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L43
            java.lang.String r0 = r3.getQueryParameter(r1)
            r4.appendQueryParameter(r1, r0)
            goto L43
        L64:
            java.util.List r0 = r6.LIZ()
            if (r0 == 0) goto L97
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r1) goto L97
            java.util.Iterator r2 = r2.iterator()
        L76:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Laf
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.List r0 = r6.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L76
            java.lang.String r0 = r3.getQueryParameter(r1)
            r4.appendQueryParameter(r1, r0)
            goto L76
        L97:
            java.util.Iterator r2 = r2.iterator()
        L9b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Laf
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = r3.getQueryParameter(r1)
            r4.appendQueryParameter(r1, r0)
            goto L9b
        Laf:
            java.lang.String r0 = r4.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1277620jF7.LIZ(java.lang.String, java.lang.String, X.0jF9):java.lang.String");
    }
}
