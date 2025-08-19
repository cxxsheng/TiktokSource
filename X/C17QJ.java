package X;

import com.bytedance.android.live.revenue.common.HybridPropertyUtilsKt;
import java.util.LinkedHashMap;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17QJ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17QJ implements C07VH, C17W3 {
    public static final C1757920vjn a = new C1757920vjn();
    public static final C17QM b;
    public static final C17QN c;
    public static final long d;
    public static final C19780612Kr e;
    public static final C19780612Kr f;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void LJIILL() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    static {
        ReadOnlyProperty readOnlyProperty = C17QK.LJFF;
        KProperty<?>[] kPropertyArr = C17QK.LIZ;
        C17QM c17qm = (C17QM) readOnlyProperty.getValue(null, kPropertyArr[4]);
        b = c17qm;
        C17QN c17qn = (C17QN) C17QK.LJI.getValue(null, kPropertyArr[5]);
        c = c17qn;
        d = 604800000L;
        e = HybridPropertyUtilsKt.LIZIZ(c17qm.LIZIZ(), new LinkedHashMap());
        f = HybridPropertyUtilsKt.LIZIZ(c17qn.LIZIZ(), new LinkedHashMap());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.17QL] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.17QI] */
    @Override // X.C07VH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStart() throws java.lang.NumberFormatException {
        /*
            r10 = this;
            X.17QM r0 = X.C17QJ.b
            boolean r0 = r0.LIZ()
            r8 = 0
            java.lang.String r5 = "cache_timestamp"
            if (r0 == 0) goto L77
            X.0rPs r0 = X.C313670CBe.LJ()
            X.04Zt r0 = r0.k5()
            if (r0 == 0) goto L77
            java.lang.Object r1 = r0.getValue()
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L77
            java.lang.String r0 = "auto_open_task_panel_source"
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto L77
            X.0vjn r4 = X.C17QJ.a
            r4.getClass()
            X.12Kr r3 = X.C17QJ.e
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = X.C1757920vjn.LIZ
            r1 = 0
            r0 = r2[r1]
            java.lang.Object r0 = r3.getValue(r4, r0)
            java.util.Map r0 = (java.util.Map) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L5d
            r0 = r2[r1]
            java.lang.Object r0 = r3.getValue(r4, r0)
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Ld1
            long r6 = java.lang.Long.parseLong(r0)
        L52:
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = X.C17QJ.d
            long r2 = r2 - r0
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 >= 0) goto L77
        L5d:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            X.0Zje r1 = new X.0Zje
            X.17QL r0 = new X.17QL
            r0.<init>()
            r1.<init>(r2, r0)
            java.lang.Class<X.0skl> r0 = X.InterfaceC1643200skl.class
            X.0P7M r0 = X.C658270Pl8.LIZ(r0)
            X.0skl r0 = (X.InterfaceC1643200skl) r0
            r0.SG0(r1)
        L77:
            X.17QN r0 = X.C17QJ.c
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto Ld0
            X.0vjn r4 = X.C17QJ.a
            r4.getClass()
            X.12Kr r3 = X.C17QJ.f
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = X.C1757920vjn.LIZ
            r1 = 1
            r0 = r2[r1]
            java.lang.Object r0 = r3.getValue(r4, r0)
            java.util.Map r0 = (java.util.Map) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb6
            r0 = r2[r1]
            java.lang.Object r0 = r3.getValue(r4, r0)
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lab
            long r8 = java.lang.Long.parseLong(r0)
        Lab:
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = X.C17QJ.d
            long r2 = r2 - r0
            int r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r0 >= 0) goto Ld0
        Lb6:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            X.0Zjc r1 = new X.0Zjc
            X.17QI r0 = new X.17QI
            r0.<init>()
            r1.<init>(r2, r0)
            java.lang.Class<X.0skl> r0 = X.InterfaceC1643200skl.class
            X.0P7M r0 = X.C658270Pl8.LIZ(r0)
            X.0skl r0 = (X.InterfaceC1643200skl) r0
            r0.SG0(r1)
        Ld0:
            return
        Ld1:
            r6 = 0
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17QJ.onStart():void");
    }
}
