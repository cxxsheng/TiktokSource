package X;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02G7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02G7 {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZIZ(Uri uri) {
        if (uri == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (uri.isOpaque()) {
            return MapsKt__MapsKt.emptyMap();
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames.isEmpty()) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String key : queryParameterNames) {
            Intrinsics.checkExpressionValueIsNotNull(key, "key");
            linkedHashMap.put(key, uri.getQueryParameter(key));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x002d A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZ(android.os.Bundle r12, java.util.List r13) {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "extractBundle"
            java.lang.String r4 = "c.b.squirtle.sec.ut.DistilComplexTools"
            if (r12 != 0) goto L18
            kotlin.Pair r2 = new kotlin.Pair
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            r2.<init>(r1, r0)
            return r2
        L18:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Set r0 = r12.keySet()     // Catch: java.lang.Throwable -> Lb4
            r11 = 0
            if (r0 == 0) goto Lb0
            java.util.Iterator r10 = r0.iterator()     // Catch: java.lang.Throwable -> Lb4
        L2d:
            boolean r0 = r10.hasNext()     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto Lae
            java.lang.Object r8 = r10.next()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> Lb4
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> Lb4
            r1.<init>()     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r9 = r12.get(r8)     // Catch: java.lang.Throwable -> L4a
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L48
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L48
            goto L56
        L48:
            r0 = move-exception
            goto L4c
        L4a:
            r0 = move-exception
            r9 = r11
        L4c:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)     // Catch: java.lang.Throwable -> Lb4
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lb4
        L56:
            if (r9 == 0) goto L2d
            boolean r0 = r9 instanceof java.lang.String     // Catch: java.lang.Throwable -> Lb4
            if (r0 != 0) goto La3
            boolean r0 = r9 instanceof java.lang.Character     // Catch: java.lang.Throwable -> Lb4
            if (r0 != 0) goto La3
            boolean r0 = r9 instanceof java.lang.Boolean     // Catch: java.lang.Throwable -> Lb4
            if (r0 != 0) goto La3
            boolean r0 = r9 instanceof java.lang.Number     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto L8c
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "integer"
            r1.element = r0     // Catch: java.lang.Throwable -> Lb4
        L70:
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r8, r0)     // Catch: java.lang.Throwable -> Lb4
            T r0 = r1.element     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Lb4
            r2.put(r8, r0)     // Catch: java.lang.Throwable -> Lb4
            boolean r0 = r13.isEmpty()     // Catch: java.lang.Throwable -> Lb4
            if (r0 != 0) goto L88
            boolean r0 = r13.contains(r8)     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto L2d
        L88:
            r3.put(r8, r9)     // Catch: java.lang.Throwable -> Lb4
            goto L2d
        L8c:
            boolean r0 = r9 instanceof android.os.Bundle     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto L99
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "bundle"
            r1.element = r0     // Catch: java.lang.Throwable -> Lb4
            goto L70
        L99:
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "str"
            r1.element = r0     // Catch: java.lang.Throwable -> Lb4
            goto L70
        La3:
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = X.C02G6.LIZ(r9)     // Catch: java.lang.Throwable -> Lb4
            r1.element = r0     // Catch: java.lang.Throwable -> Lb4
            goto L70
        Lae:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb4
        Lb0:
            kotlin.Result.m1866constructorimpl(r11)     // Catch: java.lang.Throwable -> Lb4
            goto Lbf
        Lb4:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        Lbf:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02G7.LIZ(android.os.Bundle, java.util.List):kotlin.Pair");
    }
}
