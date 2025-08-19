package X;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D4W, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4W implements C1D4Z {
    public final Bundle LIZ;

    @Override // X.C1D4Z
    public final Bundle LIZ() {
        return this.LIZ;
    }

    public C1D4W(Bundle mobInfo) {
        Unit showInfo = Unit.INSTANCE;
        Intrinsics.checkNotNullParameter(mobInfo, "mobInfo");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        this.LIZ = mobInfo;
    }
}
