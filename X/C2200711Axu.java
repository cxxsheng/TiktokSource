package X;

import com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.model.OrderLogisticsData;
import com.ss.android.ugc.aweme.commerce.sdk.profile.OrderStatusCode;
import com.ss.android.ugc.aweme.commercialize.model.OrderMessage;

/* renamed from: X.1Axu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200711Axu {
    public static final /* synthetic */ int LIZJ = 0;
    public final OrderMessage LIZ;
    public final OrderLogisticsData LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c A[PHI: r0
      0x001c: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v5 java.lang.String) binds: [B:10:0x0019, B:5:0x000a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.model.OrderLogisticsData r0 = r3.LIZIZ
            java.lang.String r2 = "unknown_message"
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.LIZLLL()
            if (r0 != 0) goto L1c
        Lc:
            return r2
        Ld:
            com.ss.android.ugc.aweme.commercialize.model.OrderMessage r0 = r3.LIZ
            if (r0 == 0) goto Lc
            long r0 = r0.getUpdateime()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            if (r0 != 0) goto L1c
            return r2
        L1c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2200711Axu.LIZ():java.lang.String");
    }

    public final String LIZIZ() {
        OrderLogisticsData orderLogisticsData = this.LIZIZ;
        if (orderLogisticsData != null) {
            return orderLogisticsData.LIZIZ();
        }
        OrderMessage orderMessage = this.LIZ;
        if (orderMessage != null) {
            return orderMessage.getToastContent();
        }
        return null;
    }

    public final long LIZLLL() {
        OrderLogisticsData orderLogisticsData = this.LIZIZ;
        if (orderLogisticsData != null) {
            Long lLJ = orderLogisticsData.LJ();
            if (lLJ == null) {
                return 0L;
            }
            return lLJ.longValue();
        }
        OrderMessage orderMessage = this.LIZ;
        if (orderMessage == null) {
            return 0L;
        }
        return orderMessage.getUpdateime();
    }

    public final boolean LIZJ() {
        OrderLogisticsData orderLogisticsData = this.LIZIZ;
        if (orderLogisticsData != null) {
            return orderLogisticsData.LIZJ();
        }
        OrderMessage orderMessage = this.LIZ;
        if (orderMessage != null) {
            Integer statusCode = orderMessage.getStatusCode();
            int iOrdinal = OrderStatusCode.SHOW.ordinal();
            if (statusCode != null && statusCode.intValue() == iOrdinal) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C2200711Axu(OrderMessage orderMessage, OrderLogisticsData orderLogisticsData, int i) {
        orderMessage = (i & 1) != 0 ? null : orderMessage;
        orderLogisticsData = (i & 2) != 0 ? null : orderLogisticsData;
        this.LIZ = orderMessage;
        this.LIZIZ = orderLogisticsData;
    }
}
