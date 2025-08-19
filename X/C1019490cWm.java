package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0cWm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019490cWm {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r15, java.lang.String r16, java.lang.String r17) {
        /*
            r5 = r17
            java.lang.String r8 = "bundle"
            java.lang.String r7 = "channel"
            java.lang.String r6 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r6)
            android.net.Uri r0 = android.net.Uri.parse(r15)     // Catch: java.lang.Throwable -> L71
            java.lang.String r4 = r0.getQueryParameter(r7)     // Catch: java.lang.Throwable -> L71
            java.lang.String r9 = r0.getQueryParameter(r8)     // Catch: java.lang.Throwable -> L71
            if (r9 == 0) goto L28
            java.lang.String r0 = "/"
            java.lang.String[] r10 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L71
            r11 = 0
            r13 = 6
            r14 = 0
            r12 = r11
            java.util.List r2 = kotlin.text.StringsKt.split$default(r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L71
            goto L29
        L28:
            r2 = 0
        L29:
            r9 = 0
            if (r2 == 0) goto L36
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Throwable -> L71
            r1 = 1
            r0 = r0 ^ 1
            if (r0 != r1) goto L36
            goto L37
        L36:
            r1 = 0
        L37:
            java.lang.String r3 = ""
            if (r1 == 0) goto L3c
            goto L3e
        L3c:
            r0 = r3
            goto L44
        L3e:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r2)     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L71
        L44:
            java.lang.String r2 = "local_service_opt_event"
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L71
            r1.<init>()     // Catch: java.lang.Throwable -> L71
            r1.put(r7, r4)     // Catch: java.lang.Throwable -> L71
            r1.put(r8, r0)     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = "code"
            r1.put(r0, r9)     // Catch: java.lang.Throwable -> L71
            r1.put(r6, r15)     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = "strategy"
            r4 = r16
            r1.put(r0, r4)     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = "errorMsg"
            if (r5 != 0) goto L65
            r5 = r3
        L65:
            r1.put(r0, r5)     // Catch: java.lang.Throwable -> L71
            X.C1002310c54.LIZLLL(r2, r1)     // Catch: java.lang.Throwable -> L71
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L71
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L71
            return
        L71:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.cu.mob.pre72"
            java.lang.String r2 = "ofai1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1019490cWm.LIZ(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static void LIZIZ(String schema, String str, ResourceInfo resourceInfo) {
        List listSplit$default;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            Uri uri = Uri.parse(schema);
            String queryParameter = uri.getQueryParameter("channel");
            String queryParameter2 = uri.getQueryParameter("bundle");
            if (queryParameter2 != null) {
                listSplit$default = StringsKt__StringsKt.split$default((CharSequence) queryParameter2, new String[]{"/"}, false, 0, 6, (Object) null);
            } else {
                listSplit$default = null;
            }
            if (listSplit$default == null || !(!listSplit$default.isEmpty())) {
                str2 = "";
            } else {
                str2 = (String) CollectionsKt___CollectionsKt.first(listSplit$default);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("channel", queryParameter);
            jSONObject.put("bundle", str2);
            jSONObject.put("code", 1);
            jSONObject.put("schema", schema);
            jSONObject.put("strategy", str);
            if (resourceInfo != null) {
                jSONObject.put("version", resourceInfo.getVersion());
                jSONObject.put("resFrom", resourceInfo.getStatisticFrom());
                if (resourceInfo.isFromMemory()) {
                    str3 = "memory";
                } else if (resourceInfo.isCache()) {
                    str3 = "disk";
                } else {
                    str3 = "remote";
                }
                jSONObject.put("type", str3);
            }
            C1002310c54.LIZLLL("local_service_opt_event", jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.mob.pre72", "osu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
