package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qXO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558030qXO {
    public final C1557980qXJ LIZ;

    public C1558030qXO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new C1557980qXJ(context);
    }

    public final void LIZ(AbstractC1557970qXI handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ.LIZIZ.add(handler);
    }
}
