package X;

/* renamed from: X.0fuv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149780fuv {
    /* JADX WARN: Removed duplicated region for block: B:49:0x00af A[PHI: r5
      0x00af: PHI (r5v6 java.lang.String) = (r5v0 java.lang.String), (r5v7 java.lang.String) binds: [B:15:0x0023, B:13:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(java.lang.String r15, boolean r16, android.os.Bundle r17) {
        /*
            r4 = 0
            r2 = r17
            if (r2 == 0) goto Lb7
            java.lang.String r0 = "uri_string"
            java.lang.String r10 = r2.getString(r0)
        Lb:
            java.lang.String r9 = "enter_from"
            java.lang.String r3 = ""
            if (r2 == 0) goto L17
            java.lang.String r6 = r2.getString(r9)
            if (r6 != 0) goto L18
        L17:
            r6 = r3
        L18:
            java.lang.String r8 = "gd_label"
            if (r2 == 0) goto L22
            java.lang.String r5 = r2.getString(r8)
            if (r5 != 0) goto Laf
        L22:
            r5 = r3
            if (r2 != 0) goto Laf
            r1 = r4
        L26:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r7 = "schema"
            if (r0 != 0) goto L53
            java.lang.String r0 = "schema://mall/xtab?"
            java.lang.String r0 = O.O.C(r0, r1)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r6 = r0.getQueryParameter(r9)
            if (r6 != 0) goto L3f
            r6 = r3
        L3f:
            java.lang.String r5 = r0.getQueryParameter(r8)
            if (r5 != 0) goto L46
            r5 = r3
        L46:
            if (r2 == 0) goto L4c
            java.lang.String r4 = r2.getString(r7, r3)
        L4c:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L53
            r10 = r4
        L53:
            java.lang.String r11 = "home_init_tab_switch_result"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r4 = "1"
            if (r16 == 0) goto Lac
            r1 = r4
        L5e:
            java.lang.String r0 = "is_success"
            r2.appendParam(r0, r1)
            java.lang.String r1 = "unknown"
            if (r15 != 0) goto L68
            r15 = r1
        L68:
            java.lang.String r0 = "tab_name"
            r2.appendParam(r0, r15)
            if (r10 != 0) goto L70
            r10 = r1
        L70:
            r2.appendParam(r7, r10)
            r2.appendParam(r8, r5)
            r2.appendParam(r9, r6)
            java.lang.String r0 = "is_cold"
            r2.appendParam(r0, r4)
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            X.0fq8 r0 = r0.getHomeRouteAbility()
            if (r0 == 0) goto L95
            android.os.Bundle r1 = r0.getRouteParams()
            if (r1 == 0) goto L95
            java.lang.String r0 = "tabid"
            java.lang.String r0 = r1.getString(r0)
            if (r0 == 0) goto L95
            r3 = r0
        L95:
            java.lang.String r0 = "land_tab_id"
            r2.appendParam(r0, r3)
            java.util.Map r12 = r2.builder()
            java.lang.String r13 = "com.ss.android.ugc.aweme.main.MainFragMobHelper"
            java.lang.String r14 = "com.ss.android.ugc.aweme.main.MainFragMobHelper"
            java.lang.String r15 = "reportInitTabSwitchResult"
            java.lang.String r16 = "(ZLjava/lang/String;Landroid/os/Bundle;Z)V"
            java.lang.String r17 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r11, r12, r13, r14, r15, r16, r17)
            return
        Lac:
            java.lang.String r1 = "0"
            goto L5e
        Laf:
            java.lang.String r0 = "routerParams"
            java.lang.String r1 = r2.getString(r0, r3)
            goto L26
        Lb7:
            r10 = r4
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1149780fuv.LIZ(java.lang.String, boolean, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6 A[PHI: r1
      0x00a6: PHI (r1v10 java.lang.String) = (r1v0 java.lang.String), (r1v11 java.lang.String) binds: [B:15:0x0021, B:13:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(android.os.Bundle r13, java.lang.String r14, boolean r15) {
        /*
            r9 = 0
            if (r13 == 0) goto Lae
            java.lang.String r0 = "uri_string"
            java.lang.String r8 = r13.getString(r0)
        L9:
            java.lang.String r7 = "enter_from"
            java.lang.String r4 = ""
            if (r13 == 0) goto L15
            java.lang.String r3 = r13.getString(r7)
            if (r3 != 0) goto L16
        L15:
            r3 = r4
        L16:
            java.lang.String r6 = "gd_label"
            if (r13 == 0) goto L20
            java.lang.String r1 = r13.getString(r6)
            if (r1 != 0) goto La6
        L20:
            r1 = r4
            if (r13 != 0) goto La6
            r2 = r9
        L24:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            java.lang.String r5 = "schema"
            if (r0 != 0) goto L51
            java.lang.String r0 = "schema://mall/xtab?"
            java.lang.String r0 = O.O.C(r0, r2)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r3 = r0.getQueryParameter(r7)
            if (r3 != 0) goto L3d
            r3 = r4
        L3d:
            java.lang.String r1 = r0.getQueryParameter(r6)
            if (r1 != 0) goto L44
            r1 = r4
        L44:
            if (r13 == 0) goto L4a
            java.lang.String r9 = r13.getString(r5, r4)
        L4a:
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 != 0) goto L51
            r8 = r9
        L51:
            java.lang.String r9 = "home_init_tab"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            if (r14 != 0) goto L5b
            java.lang.String r14 = "unknown"
        L5b:
            java.lang.String r0 = "tab_name"
            r2.appendParam(r0, r14)
            if (r8 != 0) goto L63
            r8 = r4
        L63:
            r2.appendParam(r5, r8)
            r2.appendParam(r6, r1)
            r2.appendParam(r7, r3)
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            X.0fq8 r0 = r0.getHomeRouteAbility()
            if (r0 == 0) goto L83
            android.os.Bundle r1 = r0.getRouteParams()
            if (r1 == 0) goto L83
            java.lang.String r0 = "tabid"
            java.lang.String r0 = r1.getString(r0)
            if (r0 == 0) goto L83
            r4 = r0
        L83:
            java.lang.String r0 = "land_tab_id"
            r2.appendParam(r0, r4)
            if (r15 == 0) goto La3
            java.lang.String r1 = "1"
        L8c:
            java.lang.String r0 = "is_cold"
            r2.appendParam(r0, r1)
            java.util.Map r10 = r2.builder()
            java.lang.String r11 = "com.ss.android.ugc.aweme.main.MainFragMobHelper"
            java.lang.String r12 = "com.ss.android.ugc.aweme.main.MainFragMobHelper"
            java.lang.String r13 = "reportInitTopTab"
            java.lang.String r14 = "(Ljava/lang/String;Landroid/os/Bundle;Z)V"
            java.lang.String r15 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r9, r10, r11, r12, r13, r14, r15)
            return
        La3:
            java.lang.String r1 = "0"
            goto L8c
        La6:
            java.lang.String r0 = "routerParams"
            java.lang.String r2 = r13.getString(r0, r4)
            goto L24
        Lae:
            r8 = r9
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1149780fuv.LIZIZ(android.os.Bundle, java.lang.String, boolean):void");
    }
}
