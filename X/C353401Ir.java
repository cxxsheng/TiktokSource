package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("life_feeds_saas")
/* renamed from: X.01Ir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C353401Ir {
    public static final C353401Ir LIZ = new C353401Ir();
    public static final Map<String, Pair<List<String>, C01KT>> LIZIZ;
    public static final Map<String, C01KT> LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    static {
        /*
            X.01Ir r0 = new X.01Ir
            r0.<init>()
            X.C353401Ir.LIZ = r0
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 1
            java.lang.String r2 = "life_feeds_saas"
            r3 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<java.util.Map> r4 = java.util.Map.class
            r5 = 0
            java.lang.Object r6 = r0.getValueSafely(r1, r2, r3, r4, r5)
            java.util.Map r6 = (java.util.Map) r6
            r9 = 0
            if (r6 == 0) goto L8a
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.Set r0 = r6.keySet()
            if (r0 == 0) goto L89
            java.util.Iterator r8 = r0.iterator()
        L2b:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L89
            java.lang.Object r7 = r8.next()
            java.lang.Object r1 = r6.get(r7)     // Catch: java.lang.Throwable -> L75
            boolean r0 = r1 instanceof java.util.Map     // Catch: java.lang.Throwable -> L75
            if (r0 != 0) goto L3e
            r1 = r9
        L3e:
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L75
            if (r1 == 0) goto L73
            java.lang.String r0 = "schema"
            java.lang.Object r4 = r1.get(r0)     // Catch: java.lang.Throwable -> L75
            boolean r0 = r4 instanceof java.util.List     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L73
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Throwable -> L75
            if (r4 == 0) goto L73
            kotlin.Pair r3 = new kotlin.Pair     // Catch: java.lang.Throwable -> L75
            X.01KT r2 = new X.01KT     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = "life_mall_extra_params"
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L75
            boolean r0 = r1 instanceof java.util.Map     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L71
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L75
        L61:
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L75
            r3.<init>(r4, r2)     // Catch: java.lang.Throwable -> L75
            java.lang.Object r0 = r5.put(r7, r3)     // Catch: java.lang.Throwable -> L75
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> L75
        L6d:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L75
            goto L2b
        L71:
            r1 = r9
            goto L61
        L73:
            r0 = r9
            goto L6d
        L75:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.aw.groupon.gue.exp1.LifeMallSaasExp"
            java.lang.String r0 = "<clinit>"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            goto L2b
        L89:
            r9 = r5
        L8a:
            X.C353401Ir.LIZIZ = r9
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            X.C353401Ir.LIZJ = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C353401Ir.<clinit>():void");
    }

    public static C01KT LIZ(String schema) {
        Collection<Pair<List<String>, C01KT>> collectionValues;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Map<String, C01KT> map = LIZJ;
        if (map.containsKey(schema)) {
            return (C01KT) ((LinkedHashMap) map).get(schema);
        }
        if (map.size() >= 10) {
            ((LinkedHashMap) map).clear();
        }
        Map<String, Pair<List<String>, C01KT>> map2 = LIZIZ;
        if (map2 != null && (collectionValues = map2.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                List list = (List) pair.getFirst();
                C01KT c01kt = (C01KT) pair.getSecond();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) obj, false, 2, (Object) null)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    LIZJ.put(schema, c01kt);
                    return c01kt;
                }
            }
        }
        LIZJ.put(schema, null);
        return null;
    }
}
