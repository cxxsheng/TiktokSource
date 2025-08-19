package X;

import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;

/* renamed from: X.160P, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C160P {
    public static String LIZ(CouponInfo couponInfo) {
        if (couponInfo.getCouponSource() == 0) {
            return "poi_offline";
        }
        if (couponInfo.getCouponSource() == 1 && couponInfo.getCouponType() == 1) {
            return "ad_online";
        }
        if (couponInfo.getCouponSource() == 1 && couponInfo.getCouponType() == 0) {
            return "ad_offline";
        }
        return "";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0011 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(int r1, android.content.Context r2, boolean r3) {
        /*
            com.ss.android.ugc.aweme.commercialize.coupon.model.CouponCodeStatus r0 = com.ss.android.ugc.aweme.commercialize.coupon.model.CouponCodeStatus.getStatus(r1)
            int[] r1 = X.C160O.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            java.lang.String r0 = ""
            switch(r1) {
                case 1: goto L12;
                case 2: goto L46;
                case 3: goto L39;
                case 4: goto L2c;
                case 5: goto L24;
                case 6: goto L17;
                default: goto L11;
            }
        L11:
            return r0
        L12:
            if (r3 == 0) goto L11
            java.lang.String r0 = "unclaimed"
            return r0
        L17:
            if (r3 == 0) goto L1c
            java.lang.String r0 = "invalidated"
            return r0
        L1c:
            r0 = 2131828612(0x7f111f84, float:1.929017E38)
            java.lang.String r0 = r2.getString(r0)
            return r0
        L24:
            r0 = 2131828630(0x7f111f96, float:1.9290206E38)
            java.lang.String r0 = r2.getString(r0)
            return r0
        L2c:
            if (r3 == 0) goto L31
            java.lang.String r0 = "invalid"
            return r0
        L31:
            r0 = 2131828621(0x7f111f8d, float:1.9290188E38)
            java.lang.String r0 = r2.getString(r0)
            return r0
        L39:
            if (r3 == 0) goto L3e
            java.lang.String r0 = "used"
            return r0
        L3e:
            r0 = 2131828611(0x7f111f83, float:1.9290168E38)
            java.lang.String r0 = r2.getString(r0)
            return r0
        L46:
            if (r3 == 0) goto L4b
            java.lang.String r0 = "valid"
            return r0
        L4b:
            r0 = 2131828641(0x7f111fa1, float:1.9290229E38)
            java.lang.String r0 = r2.getString(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C160P.LIZIZ(int, android.content.Context, boolean):java.lang.String");
    }
}
