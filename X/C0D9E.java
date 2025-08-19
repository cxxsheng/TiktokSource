package X;

/* renamed from: X.0D9E, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D9E {
    public static final C0D9E LIZ = new C0D9E();

    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Long LIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r9) {
        /*
            r8 = 0
            if (r9 == 0) goto L58
            com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO r7 = X.C339470DCk.LIZJ(r9)
            r5 = 1
            r6 = 0
            if (r7 == 0) goto L68
            long r3 = java.lang.System.currentTimeMillis()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r3 = r3 / r0
            long r1 = r7.getStartTime()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L68
            r4 = 1
        L1c:
            if (r9 == 0) goto L66
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct r3 = r9.getProductPrice()
        L22:
            if (r7 == 0) goto L64
            int r2 = r7.getActivityType()
        L28:
            if (r9 == 0) goto L60
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct r0 = r9.getPrivilegeInfo()
            if (r0 == 0) goto L60
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct r0 = r0.getActivities()
            if (r0 == 0) goto L60
            com.bytedance.android.ec.model.response.anchorv3.PromotionIPActivity r1 = r0.getIpActivity()
        L3a:
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r9.getBaseInfo()
            if (r0 == 0) goto L44
            boolean r6 = r0.isSoldOut()
        L44:
            if (r2 != r5) goto L59
            if (r4 == 0) goto L59
            if (r1 == 0) goto L4c
            if (r6 == 0) goto L59
        L4c:
            if (r3 == 0) goto L58
            com.bytedance.android.ec.model.response.anchorv3.PromotionSeckillPrice r0 = r3.getSeckillPrice()
            if (r0 == 0) goto L58
            java.lang.Long r8 = r0.getSeckillMinPrice()
        L58:
            return r8
        L59:
            if (r3 == 0) goto L58
            java.lang.Long r8 = r3.getMinPrice()
            return r8
        L60:
            r1 = r8
            if (r9 == 0) goto L44
            goto L3a
        L64:
            r2 = -1
            goto L28
        L66:
            r3 = r8
            goto L22
        L68:
            r4 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0D9E.LIZ(com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct):java.lang.Long");
    }
}
