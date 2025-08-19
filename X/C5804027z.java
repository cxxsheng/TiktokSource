package X;

import android.net.Uri;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.027z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5804027z {
    public static final String LIZ(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNull(uri);
            String string = LIZJ(uri, str2, str3).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ut.uri3", "aporreppar1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(java.lang.String r6, java.lang.String r7, kotlin.Pair<java.lang.String, java.lang.String>... r8) throws org.json.JSONException {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.net.Uri r5 = android.net.Uri.parse(r6)     // Catch: java.lang.Exception -> L5a
            java.lang.String r1 = r5.getQueryParameter(r7)     // Catch: java.lang.Exception -> L5a
            r4 = 0
            if (r1 == 0) goto L21
            int r0 = r1.length()     // Catch: java.lang.Exception -> L5a
            if (r0 != 0) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 == 0) goto L24
        L21:
            java.lang.String r1 = "{}"
        L24:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L5a
            r3.<init>(r1)     // Catch: java.lang.Exception -> L5a
            int r2 = r8.length     // Catch: java.lang.Exception -> L5a
        L2a:
            if (r4 >= r2) goto L44
            r0 = r8[r4]     // Catch: java.lang.Exception -> L5a
            java.lang.Object r1 = r0.getFirst()     // Catch: java.lang.Exception -> L5a
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L5a
            java.lang.Object r0 = r0.getSecond()     // Catch: java.lang.Exception -> L5a
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L5a
            if (r1 == 0) goto L41
            if (r0 == 0) goto L41
            r3.put(r1, r0)     // Catch: java.lang.Exception -> L5a
        L41:
            int r4 = r4 + 1
            goto L2a
        L44:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Exception -> L5a
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)     // Catch: java.lang.Exception -> L5a
            android.net.Uri r0 = LIZJ(r5, r7, r0)     // Catch: java.lang.Exception -> L5a
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Exception -> L5a
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L5a
            return r1
        L5a:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.ut.uri3"
            java.lang.String r2 = "aporrepscjp"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C5804027z.LIZIZ(java.lang.String, java.lang.String, kotlin.Pair[]):java.lang.String");
    }

    public static final Uri LIZJ(Uri uri, String str, String str2) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (str != null && str2 != null) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
            builderBuildUpon.clearQuery();
            boolean z = false;
            for (String str3 : uri.getQueryParameterNames()) {
                if (!Intrinsics.areEqual(str3, str)) {
                    Iterator<String> it = uri.getQueryParameters(str3).iterator();
                    while (it.hasNext()) {
                        builderBuildUpon.appendQueryParameter(str3, it.next());
                    }
                } else {
                    builderBuildUpon.appendQueryParameter(str3, str2);
                    z = true;
                }
            }
            if (!z) {
                builderBuildUpon.appendQueryParameter(str, str2);
            }
            Uri uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            return uriBuild;
        }
        return uri;
    }
}
