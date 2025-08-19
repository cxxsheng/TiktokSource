package X;

import com.bytedance.wave.core.WaveException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I4G, reason: invalid class name */
/* loaded from: classes49.dex */
public abstract class C1I4G extends C1I4P {
    public C1I4G(C1I45 c1i45) {
        super(c1i45);
    }

    @Override // X.C1I47, X.InterfaceC2381371I3w
    public final void LJ(WaveException e, C0T5O happenTime) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        LIZIZ("setFailed");
    }

    @Override // X.C1I47, X.InterfaceC2381371I3w
    public void LJII(Object obj, boolean z, C0T5O happenTime) {
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        LIZIZ("setSuccess");
    }
}
