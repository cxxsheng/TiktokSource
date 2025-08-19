package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qFB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546740qFB {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(C1546810qFI timeStampMap, C1546800qFH durationMap) throws JSONException {
        Intrinsics.checkNotNullParameter(timeStampMap, "timeStampMap");
        Intrinsics.checkNotNullParameter(durationMap, "durationMap");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timing", timeStampMap.LIZ);
        jSONObject.put("duration", durationMap.LIZ);
        return jSONObject;
    }

    public static JSONObject LJFF(C1546810qFI timeStampMap, C1546800qFH durationMap) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(timeStampMap, "timeStampMap");
        Intrinsics.checkNotNullParameter(durationMap, "durationMap");
        JSONObject jSONObject = new JSONObject();
        C823300WBh.LIZIZ(jSONObject, durationMap.LIZ);
        jSONObject.put("tti_time", jSONObject.optLong("tti"));
        jSONObject.put("lynx_tti_time", jSONObject.optLong("lynx_tti"));
        Long lValueOf = Long.valueOf(timeStampMap.LIZIZ("draw_end"));
        if (lValueOf.longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jSONObject.put("draw_end", lValueOf.longValue());
        }
        Long lValueOf2 = Long.valueOf(timeStampMap.LIZIZ("update_draw_end"));
        if (lValueOf2.longValue() > 0) {
            jSONObject.put("update_draw_end", lValueOf2.longValue());
        }
        return jSONObject;
    }

    public static long LJ(String str, String str2, HashMap map) {
        Long l;
        Object obj = map.get(str);
        Long l2 = null;
        if (obj instanceof Long) {
            l = (Long) obj;
        } else {
            l = null;
        }
        Object obj2 = map.get(str2);
        if (obj2 instanceof Long) {
            l2 = (Long) obj2;
        }
        if (l != null && l2 != null) {
            return l2.longValue() - l.longValue();
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.util.Map r7, X.C1546810qFI r8, X.C1546800qFH r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1546740qFB.LIZIZ(java.util.Map, X.0qFI, X.0qFH):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.util.Map r4, java.util.Map r5, X.C1546810qFI r6, X.C1546800qFH r7) throws org.json.JSONException {
        /*
            java.lang.String r0 = "timeStampMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "durationMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            if (r4 == 0) goto L51
            java.lang.String r2 = "metrics"
            java.lang.Object r0 = r4.get(r2)
            if (r0 != 0) goto L1e
            java.lang.Object r1 = r4.get(r2)
            boolean r0 = r1 instanceof java.util.HashMap
            if (r0 == 0) goto L51
            if (r1 == 0) goto L51
        L1e:
            java.lang.Object r4 = r4.get(r2)
            java.lang.String r0 = "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, kotlin.Any> }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            java.util.HashMap r4 = (java.util.HashMap) r4
            java.util.Set r0 = r4.keySet()
            java.util.Iterator r3 = r0.iterator()
        L31:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.Object r1 = r4.get(r2)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Long"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Long r1 = (java.lang.Long) r1
            r7.LIZJ(r1, r2)
            goto L31
        L51:
            if (r5 == 0) goto L6a
            java.lang.String r0 = "draw_end"
            java.lang.Object r0 = r5.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L6a
            long r2 = r0.longValue()
            java.lang.String r1 = "update_draw_end"
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r6.LIZJ(r0, r1)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1546740qFB.LIZJ(java.util.Map, java.util.Map, X.0qFI, X.0qFH):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.util.Map r5, java.util.Map r6, X.C1546810qFI r7, X.C1546800qFH r8) throws org.json.JSONException {
        /*
            java.lang.String r0 = "timeStampMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "durationMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Long"
            java.lang.String r3 = "key"
            if (r5 == 0) goto L51
            java.lang.String r2 = "metrics"
            java.lang.Object r0 = r5.get(r2)
            if (r0 != 0) goto L22
            java.lang.Object r1 = r5.get(r2)
            boolean r0 = r1 instanceof java.util.HashMap
            if (r0 == 0) goto L51
            if (r1 == 0) goto L51
        L22:
            java.lang.Object r5 = r5.get(r2)
            java.lang.String r0 = "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, kotlin.Any> }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            java.util.HashMap r5 = (java.util.HashMap) r5
            java.util.Set r0 = r5.keySet()
            java.util.Iterator r2 = r0.iterator()
        L35:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.Object r0 = r5.get(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r4)
            java.lang.Long r0 = (java.lang.Long) r0
            r8.LIZJ(r0, r1)
            goto L35
        L51:
            boolean r0 = r6 instanceof java.util.HashMap
            if (r0 == 0) goto Lc1
            java.util.HashMap r6 = (java.util.HashMap) r6
            if (r6 == 0) goto Lc1
            java.util.Set r0 = r6.keySet()
            java.util.Iterator r2 = r0.iterator()
        L61:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.Object r0 = r6.get(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r4)
            java.lang.Long r0 = (java.lang.Long) r0
            r7.LIZJ(r0, r1)
            goto L61
        L7d:
            java.lang.String r1 = "create_vdom_start"
            java.lang.String r0 = "create_vdom_end"
            long r2 = LJ(r1, r0, r6)
            java.lang.String r1 = "create_vdom"
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r8.LIZJ(r0, r1)
            java.lang.String r1 = "dispatch_start"
            java.lang.String r0 = "dispatch_end"
            long r2 = LJ(r1, r0, r6)
            java.lang.String r1 = "dispatch"
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r8.LIZJ(r0, r1)
            java.lang.String r1 = "layout_start"
            java.lang.String r0 = "layout_end"
            long r2 = LJ(r1, r0, r6)
            java.lang.String r1 = "layout"
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r8.LIZJ(r0, r1)
            java.lang.String r1 = "ui_operation_flush_start"
            java.lang.String r0 = "ui_operation_flush_end"
            long r2 = LJ(r1, r0, r6)
            java.lang.String r1 = "ui_operation_flush"
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r8.LIZJ(r0, r1)
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1546740qFB.LIZLLL(java.util.Map, java.util.Map, X.0qFI, X.0qFH):void");
    }
}
