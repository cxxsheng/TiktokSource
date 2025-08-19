package X;

import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N4D, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N4D {
    public final C590830Mze LIZ;
    public final List<C0N4E> LIZIZ;

    public C0N4D(C590830Mze mallContext) {
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        this.LIZ = mallContext;
        this.LIZIZ = new ArrayList();
    }

    public final void LIZ(boolean z) {
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "search_cart_corner_send_event", this.LIZ.c, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("data", Boolean.valueOf(z))), false, false));
    }
}
