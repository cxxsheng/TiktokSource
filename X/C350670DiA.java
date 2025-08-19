package X;

import android.net.Uri;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.shopping.buynow.data.model.BuyNowShape;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350670DiA {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ(Uri uri) {
        String host;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return Intrinsics.areEqual(host, "continue_pay");
    }

    @JvmStatic
    public static final int LIZ(IBuyNowQuery iBuyNowQuery) {
        String queryParam;
        if (iBuyNowQuery != null) {
            queryParam = iBuyNowQuery.getQueryParam("shape");
        } else {
            queryParam = null;
        }
        return C337620D5h.LJIILJJIL(queryParam, BuyNowShape.DEFAULT.getShape());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZJ(com.bytedance.android.ec.model.order.IBuyNowQuery r3) {
        /*
            r2 = 0
            if (r3 == 0) goto L30
            java.lang.String r0 = "useRifle"
            java.lang.String r0 = r3.getQueryParam(r0)
        L9:
            java.lang.String r1 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L2d
            java.lang.String r0 = "asPanel"
            java.lang.String r0 = r3.getQueryParam(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L32
        L1d:
            java.lang.String r0 = "type"
            java.lang.String r2 = r3.getQueryParam(r0)
        L23:
            java.lang.String r0 = "popup"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L32
            r0 = 0
            return r0
        L2d:
            if (r3 == 0) goto L23
            goto L1d
        L30:
            r0 = r2
            goto L9
        L32:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C350670DiA.LIZJ(com.bytedance.android.ec.model.order.IBuyNowQuery):boolean");
    }

    @JvmStatic
    public static final boolean LIZLLL(IBuyNowQuery iBuyNowQuery) {
        String queryParam;
        if (iBuyNowQuery != null) {
            queryParam = iBuyNowQuery.getQueryParam("shape");
        } else {
            queryParam = null;
        }
        int iLJIILJJIL = C337620D5h.LJIILJJIL(queryParam, 0);
        if (iLJIILJJIL != BuyNowShape.RECHARGE.getShape() && iLJIILJJIL != BuyNowShape.REFUEL.getShape()) {
            return false;
        }
        return true;
    }
}
