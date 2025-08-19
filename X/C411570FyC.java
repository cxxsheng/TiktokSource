package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0FyC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411570FyC {
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static final Map<String, Long> LIZ = new LinkedHashMap();
    public static final Map<String, Long> LIZIZ = new LinkedHashMap();
    public static String LJ = "";
    public static final RunnableC411580FyD LJFF = RunnableC411580FyD.a;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() {
        /*
            boolean r0 = X.C411570FyC.LIZLLL
            if (r0 != 0) goto L5
            return
        L5:
            r9 = 0
            X.C411570FyC.LIZLLL = r9
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.Map<java.lang.String, java.lang.Long> r0 = X.C411570FyC.LIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r6 = r0.iterator()
        L19:
            boolean r0 = r6.hasNext()
            r7 = 0
            if (r0 == 0) goto L59
            java.lang.Object r2 = r6.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.util.Map<java.lang.String, java.lang.Long> r1 = X.C411570FyC.LIZIZ
            java.lang.Object r0 = r2.getKey()
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L56
            long r4 = r0.longValue()
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 == 0) goto L56
            java.lang.Object r0 = r2.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            long r4 = r4 - r0
            java.lang.String r1 = java.lang.String.valueOf(r4)
        L4e:
            java.lang.Object r0 = r2.getKey()
            r3.put(r0, r1)
            goto L19
        L56:
            java.lang.String r1 = "intercepted_no_first_frame"
            goto L4e
        L59:
            java.util.Map<java.lang.String, java.lang.Long> r0 = X.C411570FyC.LIZIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r6 = r0.iterator()
        L65:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lab
            java.lang.Object r5 = r6.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.util.Map<java.lang.String, java.lang.Long> r4 = X.C411570FyC.LIZ
            java.lang.Object r0 = r5.getKey()
            java.util.LinkedHashMap r4 = (java.util.LinkedHashMap) r4
            java.lang.Object r0 = r4.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto La8
            long r1 = r0.longValue()
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 == 0) goto La8
            java.lang.Object r0 = r5.getKey()
            java.lang.Object r0 = r4.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto La5
            long r0 = r0.longValue()
        L99:
            java.lang.String r1 = java.lang.String.valueOf(r0)
        L9d:
            java.lang.Object r0 = r5.getKey()
            r3.put(r0, r1)
            goto L65
        La5:
            r0 = 0
            goto L99
        La8:
            java.lang.String r1 = "first_frame_no_intercepted"
            goto L9d
        Lab:
            java.util.Map<java.lang.String, java.lang.Long> r0 = X.C411570FyC.LIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            java.util.Map<java.lang.String, java.lang.Long> r0 = X.C411570FyC.LIZIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "splash_aweme_id"
            java.lang.String r0 = X.C411570FyC.LJ
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r9] = r0
            java.lang.String r0 = "intercept_info"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
            r0 = 1
            r2[r0] = r1
            kotlin.collections.MapsKt.mapOf(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C411570FyC.LIZ():void");
    }
}
