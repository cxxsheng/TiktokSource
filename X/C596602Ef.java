package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02Ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C596602Ef {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZ(String logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = new JSONObject(logExtra);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.par1.par19", "jstrtstrma", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            itKeys.remove();
            map.put(next, strOptString);
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, com.ss.android.ugc.aweme.feed.model.AwemeRawAd> LIZIZ(java.lang.String r7) {
        /*
            if (r7 == 0) goto La
            int r0 = r7.length()     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto La
            r0 = 0
            goto Lb
        La:
            r0 = 1
        Lb:
            if (r0 != 0) goto L13
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L50
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L50
            goto L18
        L13:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L50
            r6.<init>()     // Catch: java.lang.Throwable -> L50
        L18:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L50
            r5.<init>()     // Catch: java.lang.Throwable -> L50
            java.util.Iterator r4 = r6.keys()     // Catch: java.lang.Throwable -> L50
        L21:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto L4c
            java.lang.Object r3 = r4.next()     // Catch: java.lang.Throwable -> L50
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L50
            com.google.gson.Gson r2 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L50
            r2.<init>()     // Catch: java.lang.Throwable -> L50
            java.lang.String r1 = r6.optString(r3)     // Catch: java.lang.Throwable -> L50
            X.02Eg r0 = new X.02Eg     // Catch: java.lang.Throwable -> L50
            r0.<init>()     // Catch: java.lang.Throwable -> L50
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Throwable -> L50
            java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L50
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = (com.ss.android.ugc.aweme.feed.model.AwemeRawAd) r0     // Catch: java.lang.Throwable -> L50
            r4.remove()     // Catch: java.lang.Throwable -> L50
            r5.put(r3, r0)     // Catch: java.lang.Throwable -> L50
            goto L21
        L4c:
            kotlin.Result.m1866constructorimpl(r5)     // Catch: java.lang.Throwable -> L50
            goto L64
        L50:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.par1.par19"
            java.lang.String r0 = "paraadma"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r5)
        L64:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r5)
            if (r0 == 0) goto L6b
            r5 = 0
        L6b:
            java.util.Map r5 = (java.util.Map) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C596602Ef.LIZIZ(java.lang.String):java.util.Map");
    }
}
