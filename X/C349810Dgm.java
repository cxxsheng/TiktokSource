package X;

import com.bytedance.android.ec.model.sku.CartNumWithBusinessLine;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0Dgm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349810Dgm {
    public final JSONObject LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public String LJ;
    public final int LJFF;
    public final List<CartNumWithBusinessLine> LJI;
    public final String LJII;

    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C349810Dgm(org.json.JSONObject r8) {
        /*
            r7 = this;
            java.lang.String r0 = "originData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7.<init>()
            r7.LIZ = r8
            java.lang.String r0 = "status_code"
            int r0 = r8.optInt(r0)
            r7.LIZIZ = r0
            java.lang.String r0 = "msg"
            java.lang.String r0 = r8.optString(r0)
            r7.LIZJ = r0
            java.lang.String r6 = "data"
            org.json.JSONObject r1 = r8.optJSONObject(r6)
            r5 = 0
            if (r1 == 0) goto L3c
            java.lang.String r0 = "cart_id"
            java.lang.String r0 = r1.optString(r0)
        L29:
            r7.LIZLLL = r0
            org.json.JSONObject r1 = r8.optJSONObject(r6)
            if (r1 == 0) goto L3a
            java.lang.String r0 = "cart_num"
            int r0 = r1.optInt(r0)
        L37:
            r7.LJFF = r0
            goto L3e
        L3a:
            r0 = 0
            goto L37
        L3c:
            r0 = r5
            goto L29
        L3e:
            org.json.JSONObject r1 = r8.optJSONObject(r6)     // Catch: java.lang.Exception -> L60
            if (r1 == 0) goto L6f
            com.bytedance.android.ec.core.utils.JsonUtil r2 = com.bytedance.android.ec.core.utils.JsonUtil.INSTANCE     // Catch: java.lang.Exception -> L60
            java.lang.String r0 = "cart_num_with_business_line"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Exception -> L60
            java.lang.String r0 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L60
            java.lang.Class<com.bytedance.android.ec.model.sku.CartNumWithBusinessLine[]> r0 = com.bytedance.android.ec.model.sku.CartNumWithBusinessLine[].class
            java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> L60
            com.bytedance.android.ec.model.sku.CartNumWithBusinessLine[] r0 = (com.bytedance.android.ec.model.sku.CartNumWithBusinessLine[]) r0     // Catch: java.lang.Exception -> L60
            if (r0 == 0) goto L6f
            java.util.List r0 = kotlin.collections.ArraysKt.toList(r0)     // Catch: java.lang.Exception -> L60
            goto L70
        L60:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.sk.ou.bu.car2.rep3.sku35"
            java.lang.String r2 = "<i"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r4)
        L6f:
            r0 = r5
        L70:
            r7.LJI = r0
            org.json.JSONObject r0 = r7.LIZ
            org.json.JSONObject r1 = r0.optJSONObject(r6)
            if (r1 == 0) goto L80
            java.lang.String r0 = "after_add_jump_url"
            java.lang.String r5 = r1.optString(r0)
        L80:
            r7.LJII = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C349810Dgm.<init>(org.json.JSONObject):void");
    }
}
