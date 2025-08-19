package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D4R, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4R implements InterfaceC2254111D4k {
    public final Bundle LIZ;
    public final int LIZIZ;
    public final C2254021D4b LIZJ;

    @Override // X.C1D4Z
    public final Bundle LIZ() {
        return this.LIZ;
    }

    @Override // X.C1D4Z
    public final Object LIZIZ() {
        return Integer.valueOf(this.LIZIZ);
    }

    public C1D4R(Bundle mobInfo, int i, C2254021D4b c2254021D4b) {
        Intrinsics.checkNotNullParameter(mobInfo, "mobInfo");
        this.LIZ = mobInfo;
        this.LIZIZ = i;
        this.LIZJ = c2254021D4b;
    }
}
