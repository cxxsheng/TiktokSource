package X;

import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353970DnU implements C02E7 {
    @Override // X.C02E7
    public boolean isNull(Object obj) {
        return obj == null;
    }

    @Override // X.C02E7
    public boolean isTruthyValue(Object obj) {
        return !isFalsyValue(obj);
    }

    @Override // X.C02E7
    public boolean isPositive(Integer num) {
        if (num == null || num.intValue() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.C02E7
    public JSONObject parse(String str) {
        if (str != null) {
            return ECHybridGsonUtilKt.toJSONObjectOrNull(str);
        }
        return null;
    }

    @Override // X.C02E7
    public boolean isFalsyValue(Object obj) {
        if (obj == null || Intrinsics.areEqual(obj, (Object) 0) || Intrinsics.areEqual(obj, "") || Intrinsics.areEqual(obj, Boolean.FALSE)) {
            return true;
        }
        return false;
    }

    @Override // X.C02E7
    public String transMegaObjectToMegaObjectId(JSONObject megaObject) {
        Intrinsics.checkNotNullParameter(megaObject, "megaObject");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ECMegaUrlDataUtils.INSTANCE.setMegaObjectById(string, megaObject);
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0077 A[RETURN] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map<java.lang.String, ? extends java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    @Override // X.C02E7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T get(java.util.Map<java.lang.String, ? extends java.lang.Object> r6, java.lang.String r7, T r8) {
        /*
            r5 = this;
            if (r7 == 0) goto L84
            kotlin.text.Regex r1 = new kotlin.text.Regex     // Catch: java.lang.Exception -> L78
            java.lang.String r0 = "\\[|\\].|\\."
            r1.<init>(r0)     // Catch: java.lang.Exception -> L78
            r0 = 0
            java.util.List r0 = r1.split(r7, r0)     // Catch: java.lang.Exception -> L78
            r4 = 0
            if (r0 == 0) goto L36
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Exception -> L78
            r3.<init>()     // Catch: java.lang.Exception -> L78
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> L78
        L1a:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L37
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Exception -> L78
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L78
            int r0 = r0.length()     // Catch: java.lang.Exception -> L78
            if (r0 <= 0) goto L2f
            r0 = 1
            goto L30
        L2f:
            r0 = 0
        L30:
            if (r0 == 0) goto L1a
            r3.add(r1)     // Catch: java.lang.Exception -> L78
            goto L1a
        L36:
            r3 = r4
        L37:
            if (r3 == 0) goto L72
            java.util.Iterator r2 = r3.iterator()     // Catch: java.lang.Exception -> L78
        L3d:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L72
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Exception -> L78
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L78
            boolean r0 = r6 instanceof java.util.Map     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L5d
            r0 = r6
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Exception -> L78
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L5d
            java.util.Map r6 = (java.util.Map) r6     // Catch: java.lang.Exception -> L78
            java.lang.Object r6 = r6.get(r1)     // Catch: java.lang.Exception -> L78
            goto L3d
        L5d:
            boolean r0 = r6 instanceof java.util.List     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L84
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r1)     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L84
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Exception -> L78
            int r0 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Exception -> L78
            java.lang.Object r6 = r6.get(r0)     // Catch: java.lang.Exception -> L78
            goto L3d
        L72:
            if (r6 == 0) goto L75
            r4 = r6
        L75:
            if (r4 == 0) goto L84
            return r4
        L78:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.y.bu.abi.ope148"
            java.lang.String r2 = "g"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L84:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C353970DnU.get(java.util.Map, java.lang.String, java.lang.Object):java.lang.Object");
    }
}
