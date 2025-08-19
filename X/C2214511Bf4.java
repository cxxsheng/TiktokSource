package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bf4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214511Bf4 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.retrofit2.SsResponse r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "ssResponse"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.List r0 = r6.headers()     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L37
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L81
            r4.<init>()     // Catch: java.lang.Throwable -> L81
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L81
        L19:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L81
            r6 = 1
            if (r0 == 0) goto L39
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L81
            r0 = r2
            com.bytedance.retrofit2.client.Header r0 = (com.bytedance.retrofit2.client.Header) r0     // Catch: java.lang.Throwable -> L81
            java.lang.String r1 = "x-tt-logid"
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L81
            boolean r0 = kotlin.text.StringsKt.equals(r1, r0, r6)     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L19
            r4.add(r2)     // Catch: java.lang.Throwable -> L81
            goto L19
        L37:
            r5 = 0
            goto L7d
        L39:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r4)     // Catch: java.lang.Throwable -> L81
            com.bytedance.retrofit2.client.Header r0 = (com.bytedance.retrofit2.client.Header) r0     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L37
            java.lang.String r5 = r0.getValue()     // Catch: java.lang.Throwable -> L81
            if (r5 == 0) goto L37
            X.1Bf1 r1 = X.C2214481Bf1.LIZ     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = "Live"
            r1.getClass()     // Catch: java.lang.Throwable -> L81
            X.1Bf0 r4 = X.C2214481Bf1.LIZ(r0)     // Catch: java.lang.Throwable -> L81
            X.1Bey r3 = new X.1Bey     // Catch: java.lang.Throwable -> L81
            r3.<init>()     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = "api_request_response"
            r3.LIZIZ = r0     // Catch: java.lang.Throwable -> L81
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = "path"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r7)     // Catch: java.lang.Throwable -> L81
            r0 = 0
            r2[r0] = r1     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = "log_id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r5)     // Catch: java.lang.Throwable -> L81
            r2[r6] = r0     // Catch: java.lang.Throwable -> L81
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)     // Catch: java.lang.Throwable -> L81
            r3.LIZJ = r0     // Catch: java.lang.Throwable -> L81
            X.1Bez r1 = r3.LIZ()     // Catch: java.lang.Throwable -> L81
            r0 = 4
            r4.LJ(r0, r1)     // Catch: java.lang.Throwable -> L81
        L7d:
            kotlin.Result.m1866constructorimpl(r5)     // Catch: java.lang.Throwable -> L81
            return
        L81:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.liv.ut.ecn3"
            java.lang.String r2 = "mo"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2214511Bf4.LIZ(com.bytedance.retrofit2.SsResponse, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.1Bf5] */
    public static void LIZIZ(String url, String method, List paramList) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(paramList, "paramList");
        Intrinsics.checkNotNullParameter(method, "method");
        try {
            C2214481Bf1.LIZ.getClass();
            C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
            ?? r1 = new Object() { // from class: X.1Bf5

                @SerializedName("host")
                public String LIZ;

                @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
                public String LIZIZ;

                @SerializedName("method")
                public String LIZJ;

                public final void LIZ(String str) {
                    this.LIZJ = str;
                }

                public final void LIZIZ(String str) {
                    this.LIZIZ = str;
                }
            };
            r1.LIZIZ(url);
            r1.LIZ(method);
            c2214471Bf0LIZ.LIZ(null, r1);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.ecn3", "mo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
