package X;

/* renamed from: X.15SG, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15SG {
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C20565815Sr LIZ(android.content.Context r18, java.lang.Long r19, com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r20, com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r21, boolean r22, com.bytedance.android.ec.model.response.ExtendTag r23, java.lang.String r24, boolean r25, long r26, boolean r28) {
        /*
            java.lang.String r0 = "context"
            r3 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "checkedStatItem"
            r14 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "checkedTagItem"
            r15 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            if (r23 == 0) goto Led
            java.lang.Integer r0 = r23.getCounter()
            r4 = 0
            if (r0 == 0) goto Led
            int r16 = r0.intValue()
            if (r16 <= 0) goto Led
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            if (r19 == 0) goto Le9
            long r0 = r19.longValue()
        L2f:
            java.lang.String r2 = "product_id"
            r11.putLong(r2, r0)
            boolean r0 = X.C359210Dvw.LIZ()
            r9 = -1
            if (r0 == 0) goto Ld9
            boolean r0 = r14.isStat()
            if (r0 == 0) goto Le5
            long r0 = r14.getId()
        L46:
            java.lang.String r5 = "stat_id"
            r11.putLong(r5, r0)
            java.lang.String r0 = "sku_request_param"
            r1 = r24
            r11.putString(r0, r1)
            java.lang.String r0 = "is_shop"
            r1 = r25
            r11.putBoolean(r0, r1)
            java.lang.String r5 = "shop_id"
            r0 = r26
            r11.putLong(r5, r0)
            java.lang.String r0 = "need_adapt_addr"
            r1 = r28
            r11.putBoolean(r0, r1)
            boolean r0 = X.C359210Dvw.LIZ()
            r7 = 1
            r1 = 1
            if (r0 == 0) goto Lc4
            long r5 = r14.getId()
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 != 0) goto Lcd
            long r5 = r15.getId()
            int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r0 != 0) goto Lcd
        L80:
            com.bytedance.android.ec.core.utils.ResourceHelper$Companion r5 = com.bytedance.android.ec.core.utils.ResourceHelper.Companion
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Integer r0 = r23.getCounter()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1[r4] = r0
            r0 = 2131830905(0x7f112879, float:1.929482E38)
            java.lang.String r10 = r5.getString(r3, r0, r1)
        L95:
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
            if (r19 == 0) goto La2
            java.lang.String r0 = r19.toString()
            if (r0 != 0) goto La4
        La2:
            java.lang.String r0 = ""
        La4:
            r13.put(r2, r0)
            java.lang.Integer r0 = r23.getCounter()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "num"
            r13.put(r0, r1)
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 896(0x380, float:1.256E-42)
            X.15Sr r9 = new X.15Sr
            r12 = r22
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r20, r21)
            return r9
        Lc4:
            long r5 = r15.getId()
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 != 0) goto Lcd
            goto L80
        Lcd:
            com.bytedance.android.ec.core.utils.ResourceHelper$Companion r5 = com.bytedance.android.ec.core.utils.ResourceHelper.Companion
            r1 = 2131830906(0x7f11287a, float:1.9294823E38)
            java.lang.Object[] r0 = new java.lang.Object[r4]
            java.lang.String r10 = r5.getString(r3, r1, r0)
            goto L95
        Ld9:
            boolean r0 = r15.isStat()
            if (r0 == 0) goto Le5
            long r0 = r15.getId()
            goto L46
        Le5:
            r0 = -1
            goto L46
        Le9:
            r0 = 0
            goto L2f
        Led:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15SG.LIZ(android.content.Context, java.lang.Long, com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem, com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem, boolean, com.bytedance.android.ec.model.response.ExtendTag, java.lang.String, boolean, long, boolean):X.15Sr");
    }
}
