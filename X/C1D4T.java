package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D4T, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4T implements InterfaceC2254121D4l {
    public final Bundle LIZ;
    public final C1D4I LIZIZ;
    public final C2254011D4a LIZJ;

    @Override // X.C1D4Z
    public final Bundle LIZ() {
        return this.LIZ;
    }

    @Override // X.C1D4Z
    public final Object LIZIZ() {
        return this.LIZIZ;
    }

    public C1D4T(Bundle mobInfo, C1D4I showInfo) {
        C2254011D4a c2254011D4a = new C2254011D4a();
        Intrinsics.checkNotNullParameter(mobInfo, "mobInfo");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        this.LIZ = mobInfo;
        this.LIZIZ = showInfo;
        this.LIZJ = c2254011D4a;
    }
}
