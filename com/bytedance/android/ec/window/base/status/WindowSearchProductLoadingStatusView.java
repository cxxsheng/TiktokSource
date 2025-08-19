package com.bytedance.android.ec.window.base.status;

import X.AbstractC606460Njl;
import X.AbstractC606610Nk0;
import X.C606500Njp;
import X.C606570Njw;
import android.content.Context;
import android.view.View;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowSearchProductLoadingStatusView extends AbstractC606610Nk0 {
    public final Map<? extends AbstractC606460Njl, C606500Njp<? extends View>> LIZ() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(C606570Njw.LIZ, new C606500Njp(new ALambdaS845S0100000_14(this, 97), null, null)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowSearchProductLoadingStatusView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
