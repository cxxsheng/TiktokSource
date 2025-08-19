package X;

import com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomePageSLOMonitor;

/* renamed from: X.1BSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209521BSx extends HomePageSLOMonitor {
    public static final C2209521BSx LIZJ = new C2209521BSx();

    public C2209521BSx() {
        super("routetab");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001c A[PHI: r2
      0x001c: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:12:0x001a, B:10:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r10, java.lang.String r11, android.os.Bundle r12) throws org.json.JSONException {
        /*
            r9 = this;
            java.lang.String r7 = "enter_from"
            java.lang.String r6 = "unknown"
            java.lang.String r5 = ""
            if (r12 == 0) goto Le
            java.lang.String r4 = r12.getString(r7, r5)
            if (r4 != 0) goto Lf
        Le:
            r4 = r6
        Lf:
            java.lang.String r3 = "enter_method"
            if (r12 == 0) goto L19
            java.lang.String r2 = r12.getString(r3, r5)
            if (r2 != 0) goto L1c
        L19:
            r2 = r6
            if (r12 == 0) goto L27
        L1c:
            java.lang.String r1 = "route_scene"
            java.lang.String r0 = "schema_route"
            java.lang.String r0 = r12.getString(r1, r0)
            if (r0 == 0) goto L27
            r6 = r0
        L27:
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 != 0) goto L45
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            androidx.lifecycle.LifecycleOwner r8 = r0.getMainActivityLifecycleOwner()
            if (r8 == 0) goto L45
            X.1BQo r1 = X.C2208911BQo.LIZIZ
            if (r11 != 0) goto L65
            r0 = r5
        L3a:
            X.1BMs r0 = r1.LIZIZ(r8, r0)
            if (r0 == 0) goto L45
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L45
            r5 = r0
        L45:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "target_tab"
            r1.put(r0, r11)
            java.lang.String r0 = "scene"
            r1.put(r0, r6)
            r1.put(r7, r4)
            r1.put(r3, r2)
            java.lang.String r0 = "parent_tab"
            r1.put(r0, r5)
            java.lang.String r0 = "switch"
            r9.LIZIZ(r10, r0, r1)
            return
        L65:
            r0 = r11
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2209521BSx.LJ(int, java.lang.String, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001c A[PHI: r3
      0x001c: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:12:0x001a, B:10:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r10, java.lang.String r11, boolean r12, android.os.Bundle r13) throws org.json.JSONException {
        /*
            r9 = this;
            java.lang.String r0 = ""
            java.lang.String r7 = "enter_from"
            java.lang.String r6 = "unknown"
            if (r13 == 0) goto Le
            java.lang.String r5 = r13.getString(r7, r0)
            if (r5 != 0) goto Lf
        Le:
            r5 = r6
        Lf:
            java.lang.String r4 = "enter_method"
            if (r13 == 0) goto L19
            java.lang.String r3 = r13.getString(r4, r0)
            if (r3 != 0) goto L1c
        L19:
            r3 = r6
            if (r13 == 0) goto L27
        L1c:
            java.lang.String r1 = "route_scene"
            java.lang.String r0 = "schema_route"
            java.lang.String r0 = r13.getString(r1, r0)
            if (r0 == 0) goto L27
            r6 = r0
        L27:
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            r2 = 0
            if (r0 != 0) goto L63
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 != 0) goto L63
            if (r12 != 0) goto L63
            r1 = 1
        L37:
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            java.lang.String r0 = "target_tab"
            r8.put(r0, r10)
            java.lang.String r0 = "target_url"
            r8.put(r0, r11)
            if (r1 == 0) goto L60
            java.lang.String r1 = "1"
        L4a:
            java.lang.String r0 = "is_degrade_url"
            r8.put(r0, r1)
            java.lang.String r0 = "scene"
            r8.put(r0, r6)
            r8.put(r7, r5)
            r8.put(r4, r3)
            java.lang.String r0 = "result"
            r9.LIZIZ(r2, r0, r8)
            return
        L60:
            java.lang.String r1 = "0"
            goto L4a
        L63:
            r1 = 0
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2209521BSx.LIZLLL(java.lang.String, java.lang.String, boolean, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026 A[PHI: r3
      0x0026: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:12:0x0024, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r10, java.lang.String r11, java.lang.String r12, boolean r13, android.os.Bundle r14, java.lang.String r15) throws org.json.JSONException {
        /*
            r9 = this;
            java.lang.String r0 = "cause"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "extraInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = ""
            java.lang.String r7 = "enter_from"
            java.lang.String r6 = "unknown"
            if (r14 == 0) goto L18
            java.lang.String r5 = r14.getString(r7, r0)
            if (r5 != 0) goto L19
        L18:
            r5 = r6
        L19:
            java.lang.String r4 = "enter_method"
            if (r14 == 0) goto L23
            java.lang.String r3 = r14.getString(r4, r0)
            if (r3 != 0) goto L26
        L23:
            r3 = r6
            if (r14 == 0) goto L31
        L26:
            java.lang.String r1 = "route_scene"
            java.lang.String r0 = "schema_route"
            java.lang.String r0 = r14.getString(r1, r0)
            if (r0 == 0) goto L31
            r6 = r0
        L31:
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            r2 = 1
            if (r0 != 0) goto L77
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            if (r0 != 0) goto L77
            if (r13 != 0) goto L77
            r8 = 1
        L41:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "target_tab"
            r1.put(r0, r11)
            java.lang.String r0 = "target_url"
            r1.put(r0, r12)
            if (r8 == 0) goto L74
            java.lang.String r8 = "1"
        L54:
            java.lang.String r0 = "is_degrade_url"
            r1.put(r0, r8)
            java.lang.String r0 = "scene"
            r1.put(r0, r6)
            r1.put(r7, r5)
            r1.put(r4, r3)
            java.lang.String r0 = "extra"
            r1.put(r0, r15)
            java.lang.String r0 = "failed_cause"
            r1.put(r0, r10)
            java.lang.String r0 = "result"
            r9.LIZIZ(r2, r0, r1)
            return
        L74:
            java.lang.String r8 = "0"
            goto L54
        L77:
            r8 = 0
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2209521BSx.LIZJ(java.lang.String, java.lang.String, java.lang.String, boolean, android.os.Bundle, java.lang.String):void");
    }
}
