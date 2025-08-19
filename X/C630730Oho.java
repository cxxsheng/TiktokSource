package X;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Oho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630730Oho implements InterfaceC629370Ofc {
    public final AbstractC643800P6x LIZ;

    public C630730Oho(AbstractC643800P6x impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.LIZ = impl;
    }

    @Override // X.InterfaceC629370Ofc
    public final void onSupportCaptureResolution(int i, int i2, List<Pair<Integer, Integer>> list) {
        this.LIZ.LIZIZ(i, i2, list);
    }
}
