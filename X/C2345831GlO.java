package X;

import org.json.JSONObject;

/* renamed from: X.1GlO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345831GlO extends AbstractC624930OWi<JSONObject> implements InterfaceC624950OWk {
    public final /* synthetic */ C2260851DUi LIZ = new C2260851DUi("CardClose");

    @Override // X.InterfaceC624950OWk
    public final void logE(String str) {
        this.LIZ.logE(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[PHI: r6 r7
      0x0022: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:32:0x00a5, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0022: PHI (r7v3 java.lang.String) = (r7v1 java.lang.String), (r7v4 java.lang.String) binds: [B:32:0x00a5, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4 A[PHI: r7
      0x00a4: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String), (r7v4 java.lang.String) binds: [B:29:0x00a0, B:9:0x001a, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014 A[PHI: r7
      0x0014: PHI (r7v4 java.lang.String) = (r7v0 java.lang.String), (r7v5 java.lang.String) binds: [B:29:0x00a0, B:7:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC624930OWi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r10, org.json.JSONObject r11, java.lang.Object r12, X.InterfaceC623520OQx r13, X.InterfaceC2346711Gmo r14) {
        /*
            r9 = this;
            org.json.JSONObject r11 = (org.json.JSONObject) r11
            r2 = 0
            r3 = 0
            if (r11 == 0) goto L9f
            java.lang.String r0 = "promotion_id"
            java.lang.String r7 = r11.optString(r0)
            if (r7 == 0) goto L9f
            int r0 = r7.length()
            if (r0 <= 0) goto L9f
        L14:
            java.lang.String r0 = "product_id"
            java.lang.String r6 = r11.optString(r0)
            if (r6 == 0) goto La4
            int r0 = r6.length()
            if (r0 <= 0) goto La4
        L22:
            java.lang.String r0 = "room_id"
            java.lang.String r3 = r11.optString(r0)
            java.lang.String r0 = "room_unique_key"
            java.lang.String r8 = r11.optString(r0)
        L2e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "try close card, roomId="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", promotionId="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", productId="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.1DUi r4 = r9.LIZ
            boolean r0 = r4.LIZ
            if (r0 == 0) goto L5f
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = r4.LIZIZ
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r0 = r1.tag(r0)
            r0.d(r5)
        L5f:
            X.0OUN r0 = com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter.LJFF(r3, r8)
            com.bytedance.android.ec.common.api.IBottomRightCardManager r1 = r0.LJJIJLIJ()
            boolean r0 = r1 instanceof X.C0OTA
            if (r0 == 0) goto L78
            X.0OTA r1 = (X.C0OTA) r1
            if (r1 == 0) goto L78
            r1.LJIIIIZZ(r6, r7, r2)
            if (r14 == 0) goto L77
            r14.onSuccess()
        L77:
            return
        L78:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "cannot find the corresponding card controller "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r9.logE(r0)
            if (r14 == 0) goto L77
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r14.onFail(r2, r0)
            return
        L9f:
            r7 = r3
            if (r11 == 0) goto La4
            goto L14
        La4:
            r6 = r3
            if (r11 != 0) goto L22
            r8 = r3
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2345831GlO.LIZ(android.content.Context, java.lang.Object, java.lang.Object, X.0OQx, X.1Gmo):void");
    }
}
