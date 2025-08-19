package X;

import android.os.SystemClock;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OIK, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OIK {
    public static final boolean LIZ(C0OP6 c0op6) {
        Intrinsics.checkNotNullParameter(c0op6, "<this>");
        TransmitHandler transmitHandler = C0OP7.LIZ;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ECUICampaign campaign = c0op6.getCampaign();
        if (campaign != null && campaign.isCampaign().booleanValue() && campaign.startTime <= jElapsedRealtime && jElapsedRealtime <= campaign.endTime) {
            return true;
        }
        return false;
    }
}
