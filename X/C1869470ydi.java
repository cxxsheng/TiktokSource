package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ydi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869470ydi implements InterfaceC1869510ydm {
    public final AbstractC1869420ydd LIZ;
    public volatile boolean LIZIZ;
    public volatile String LIZJ;

    @Override // X.InterfaceC1869510ydm
    public final void cancel() {
        this.LIZIZ = true;
    }

    @Override // X.InterfaceC1869510ydm
    public final AbstractC1869420ydd LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1869510ydm
    public final String LIZJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1869510ydm
    public final boolean isCancelled() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1869510ydm
    public final void LIZIZ(String templateUUID) {
        Intrinsics.checkNotNullParameter(templateUUID, "templateUUID");
        this.LIZJ = templateUUID;
    }

    public C1869470ydi(AbstractC1869420ydd loadResource) {
        Intrinsics.checkNotNullParameter(loadResource, "loadResource");
        this.LIZ = loadResource;
    }
}
