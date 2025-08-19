package X;

import android.content.Context;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.saleticket.ToolbarTicketSaleBehavior;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07NS, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07NS {
    public final ToolbarTicketSaleBehavior LIZ(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new ToolbarTicketSaleBehavior(context, dataCenter);
    }
}
