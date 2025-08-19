package X;

import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LifecycleOptExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990520bm3 implements InterfaceC972570bJ6 {
    public final InterfaceC973680bKt LIZ;

    @Override // X.InterfaceC972570bJ6
    public final void LIZ() {
    }

    @Override // X.InterfaceC972570bJ6
    public final boolean LIZIZ() {
        if (((Boolean) NearbyC2LifecycleOptExperiment.LIZ.getValue()).booleanValue()) {
            C990460blx lifecycleOwner = this.LIZ.getLifecycleOwner();
            if (!lifecycleOwner.e || !lifecycleOwner.f || !lifecycleOwner.g) {
                return false;
            }
        }
        return true;
    }

    public C990520bm3(InterfaceC973680bKt c2Context) {
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.LIZ = c2Context;
    }
}
