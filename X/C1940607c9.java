package X;

/* renamed from: X.07c9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1940607c9 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051 A[PHI: r9
      0x0051: PHI (r9v1 boolean) = (r9v0 boolean), (r9v4 boolean), (r9v4 boolean) binds: [B:40:0x00cf, B:15:0x0041, B:17:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9 A[PHI: r7 r9
      0x00c9: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:19:0x0053, B:17:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x00c9: PHI (r9v3 boolean) = (r9v1 boolean), (r9v4 boolean) binds: [B:19:0x0053, B:17:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r10, com.bytedance.ies.sdk.widgets.DataCenter r11, boolean r12, java.lang.String r13, java.lang.String r14) {
        /*
            java.lang.String r0 = "toolbarId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r5 = "reason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r5)
            java.lang.String r0 = "5"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
            if (r0 == 0) goto L1b
            if (r11 == 0) goto L1b
            java.lang.String r1 = "data_game_promote_has_toolbar_error"
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r11.lambda$put$1(r1, r0)
        L1b:
            X.07cA r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: X.07cA
                static {
                    /*
                        X.07cA r0 = new X.07cA
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.07cA) X.07cA.LIZ X.07cA
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1940707cA.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "Toolbar错误日志上报配置"
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        java.lang.String r0 = "live_toolbar_error_report_enable"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1940707cA.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L2a
            return
        L2a:
            r4 = 0
            if (r11 == 0) goto Lce
            java.lang.String r1 = "data_is_anchor"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r11.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lce
            boolean r9 = r0.booleanValue()
        L3d:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt.safeRoom(r11)
            if (r0 == 0) goto L51
            long r0 = r0.getRoomId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r7 = r0.toString()
            if (r7 != 0) goto Lc9
        L51:
            java.lang.String r7 = ""
            if (r11 != 0) goto Lc9
            r8 = 0
        L56:
            r0 = 8
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r0 = "toolbar_id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r10)
            r2[r4] = r0
            java.lang.String r3 = "1"
            java.lang.String r6 = "0"
            if (r9 == 0) goto Lc7
            r1 = r3
        L69:
            java.lang.String r0 = "is_anchor"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 1
            r2[r0] = r1
            java.lang.String r0 = "room_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r7)
            r0 = 2
            r2[r0] = r1
            if (r12 == 0) goto Lc5
            r1 = r3
        L7e:
            java.lang.String r0 = "is_from_im"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r2[r0] = r1
            if (r8 == 0) goto Lc3
            r1 = r3
        L8a:
            java.lang.String r0 = "is_preview"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 4
            r2[r0] = r1
            r1 = 5
            kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r13)
            r2[r1] = r0
            boolean r0 = com.bytedance.android.livesdk.utils.OrientationUtils.LJIIL()
            if (r0 == 0) goto La1
            r3 = r6
        La1:
            java.lang.String r0 = "is_portrait"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
            r0 = 6
            r2[r0] = r1
            java.lang.String r0 = "extra"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r14)
            r0 = 7
            r2[r0] = r1
            java.util.Map r3 = kotlin.collections.MapsKt.mutableMapOf(r2)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.String r1 = "livesdk_toolbar_error_event"
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r2.sendLog(r1, r3, r0)
            return
        Lc3:
            r1 = r6
            goto L8a
        Lc5:
            r1 = r6
            goto L7e
        Lc7:
            r1 = r6
            goto L69
        Lc9:
            boolean r8 = com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt.isInPreview(r11)
            goto L56
        Lce:
            r9 = 0
            if (r11 == 0) goto L51
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1940607c9.LIZ(java.lang.String, com.bytedance.ies.sdk.widgets.DataCenter, boolean, java.lang.String, java.lang.String):void");
    }
}
