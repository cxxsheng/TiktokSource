package X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458380HrV {
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LIZ(X.AbstractC2328601Fyh r3) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r2 = "key_list_block_indent"
            java.util.WeakHashMap<java.lang.Object, java.util.Map<java.lang.String, java.lang.Object>> r1 = X.C442850HIa.LIZ
            monitor-enter(r1)
            java.lang.Object r0 = r1.get(r3)     // Catch: java.lang.Throwable -> L25
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L18
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L25
            if (r0 != 0) goto L19
        L18:
            r0 = 0
        L19:
            monitor-exit(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L23
            int r0 = r0.intValue()
            return r0
        L23:
            r0 = 0
            return r0
        L25:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C458380HrV.LIZ(X.1Fyh):int");
    }

    public static final void LIZIZ(AbstractC2328601Fyh abstractC2328601Fyh, int i) {
        Intrinsics.checkNotNullParameter(abstractC2328601Fyh, "<this>");
        Integer numValueOf = Integer.valueOf(i);
        WeakHashMap<Object, Map<String, Object>> weakHashMap = C442850HIa.LIZ;
        synchronized (weakHashMap) {
            Map<String, Object> linkedHashMap = weakHashMap.get(abstractC2328601Fyh);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
                weakHashMap.put(abstractC2328601Fyh, linkedHashMap);
            }
            linkedHashMap.put("key_list_block_indent", numValueOf);
        }
    }
}
