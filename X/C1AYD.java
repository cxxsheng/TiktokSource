package X;

import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYD, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AYD {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedPacketOpenRequest:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1AYD)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1AYD) obj).LIZ}, new Object[]{this.LIZ});
    }

    public C1AYD(String orderNo) {
        int intValue;
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        this.LIZ = orderNo;
        this.LIZIZ = TTCJPayUtils.Companion.getInstance().getSDKVersion();
        this.LIZJ = "";
        if (C1754270vdu.LIZIZ().LJJJI()) {
            intValue = (ABManager.getInstance().getIntValue(true, "im_redpacket_entry_option", 31744, 0) & 16) >> 4;
        } else {
            intValue = 0;
        }
        this.LJ = intValue;
        this.LJFF = C1754270vdu.LIZIZ().LJJJI() ? (ABManager.getInstance().getIntValue(true, "im_redpacket_entry_option", 31744, 0) & 32) >> 5 : 0;
    }
}
