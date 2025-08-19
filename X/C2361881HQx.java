package X;

import com.bytedance.ies.motion.SensitivityParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361881HQx implements InterfaceC20017713Dw {
    public final int LIZ;

    @Override // X.InterfaceC20017713Dw
    public final void reset() {
    }

    public C2361881HQx(SensitivityParam config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config.getAccelerationThreshold() * config.getAccelerationThreshold();
    }
}
