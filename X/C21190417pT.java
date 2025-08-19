package X;

import com.bytedance.android.live.incentive.balance.RequestFrom;
import com.bytedance.android.live.incentive.balance.UpdateReason;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17pT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21190417pT {
    public final UpdateReason LIZ;

    public C21190417pT(UpdateReason updateReason) {
        RequestFrom requestFrom = RequestFrom.ExchangePanel;
        Intrinsics.checkNotNullParameter(updateReason, "updateReason");
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        this.LIZ = updateReason;
    }
}
