package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TDA, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TDA implements C0TD9 {
    public final C0TD9 LIZ;

    @Override // X.C0TD9
    public final List<C0TFA> LIZ(int i, boolean z) {
        return this.LIZ.LIZ(i, z);
    }

    @Override // X.C0TD9
    public final List<C0TFA> LIZIZ(int i) {
        return this.LIZ.LIZIZ(i);
    }

    public C0TDA() {
        C0TD8 real = C0TD8.LIZ;
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }
}
