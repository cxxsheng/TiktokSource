package com.bytedance.android.ec.store.status;

import X.C0NLO;
import X.C0NLQ;
import X.C0NMF;
import X.C0NMI;
import android.content.Context;
import android.view.View;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StoreSearchProductLoadingStatusView extends C0NLO {
    public final Map<? extends C0NMF, C0NLQ<? extends View>> LIZ() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(C0NMI.LIZ, new C0NLQ(6, new ALambdaS845S0100000_14(this, 65), null)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreSearchProductLoadingStatusView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
