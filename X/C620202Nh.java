package X;

import android.net.Uri;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.02Nh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C620202Nh {
    public final Uri LIZ;
    public final Map<String, Object> LIZIZ;
    public final ArrayList<Map<String, Object>> LIZJ;
    public final String LIZLLL;

    public final String LIZ() {
        String str;
        Map map;
        Object obj = this.LIZIZ.get("biz_context");
        Object obj2 = null;
        if ((obj instanceof Map) && (map = (Map) obj) != null) {
            obj2 = map.get("scene_type");
        }
        if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
            return "";
        }
        return str;
    }

    public static Map LIZIZ(Object obj) {
        Map mutableMap;
        Map map;
        if (TypeIntrinsics.isMutableMap(obj)) {
            if (!TypeIntrinsics.isMutableMap(obj) || (map = (Map) obj) == null) {
                return new LinkedHashMap();
            }
            return map;
        }
        if (obj instanceof String) {
            JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull((String) obj);
            if (jSONObjectOrNull != null && (mutableMap = MapsKt__MapsKt.toMutableMap(StringExtensionsKt.LJFF(jSONObjectOrNull))) != null) {
                return mutableMap;
            }
            return new LinkedHashMap();
        }
        return new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C620202Nh(android.net.Uri r9) {
        /*
            r8 = this;
            java.lang.String r4 = "c.b.a.sh.sl.act1.pdp9"
            java.lang.String r3 = "1"
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r8.<init>()
            r8.LIZ = r9
            java.lang.String r0 = "pass_through"
            r8.LIZLLL = r0
            r5 = 0
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Throwable -> L4f
            r1.<init>()     // Catch: java.lang.Throwable -> L4f
            java.util.Set r2 = r9.getQueryParameterNames()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r0 = "getQueryParameterNames(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Throwable -> L4f
            java.util.Iterator r7 = r2.iterator()     // Catch: java.lang.Throwable -> L4f
        L27:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L4b
            java.lang.Object r6 = r7.next()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L4f
            if (r6 == 0) goto L27
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Throwable -> L4f
            if (r0 != 0) goto L27
            java.lang.String r2 = r9.getQueryParameter(r6)     // Catch: java.lang.Throwable -> L4f
            if (r2 == 0) goto L27
            boolean r0 = kotlin.text.StringsKt.isBlank(r2)     // Catch: java.lang.Throwable -> L4f
            if (r0 != 0) goto L27
            r1.put(r6, r2)     // Catch: java.lang.Throwable -> L4f
            goto L27
        L4b:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L4f
            goto L5f
        L4f:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "quigqma"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r3)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r2)
            kotlin.Result.m1866constructorimpl(r1)
        L5f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L66
            r1 = r5
        L66:
            java.util.HashMap r1 = (java.util.HashMap) r1
            if (r1 != 0) goto L6f
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
        L6f:
            r8.LIZIZ = r1
            java.lang.String r0 = r8.LIZLLL
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto Lb5
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto Lb5
            java.lang.String r0 = r8.LIZLLL
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto L8b
            java.lang.String r5 = r0.toString()
        L8b:
            java.lang.String r0 = "null"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto Lb5
            com.google.gson.Gson r2 = com.bytedance.android.ec.core.utils.GsonHelper.get()     // Catch: java.lang.Exception -> Lbb
            java.lang.String r0 = r8.LIZLLL     // Catch: java.lang.Exception -> Lbb
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Exception -> Lbb
            java.lang.String r1 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> Lbb
            X.01Rg r0 = new X.01Rg     // Catch: java.lang.Exception -> Lbb
            r0.<init>()     // Catch: java.lang.Exception -> Lbb
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> Lbb
            java.lang.Object r1 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> Lbb
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> Lbb
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Exception -> Lbb
            goto Lca
        Lb5:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto Lcf
        Lbb:
            r2 = move-exception
            java.lang.String r1 = "<i"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r1, r0, r3)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r2)
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        Lca:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r1)
        Lcf:
            r8.LIZJ = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C620202Nh.<init>(android.net.Uri):void");
    }
}
