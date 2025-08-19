package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19509011Ef implements InterfaceC19509611El {
    public final InterfaceC19509611El LIZ;
    public boolean LIZIZ;

    @Override // X.InterfaceC19509611El
    public final boolean LIZ(C19510311Es param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZ.LIZ(param);
    }

    @Override // X.InterfaceC19509611El
    public void LIZIZ(C19510111Eq param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LIZIZ(param);
    }

    @Override // X.InterfaceC19509611El
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC19509611El
    public C19508511Ea getDisplayConfig() {
        return this.LIZ.getDisplayConfig();
    }

    @Override // X.InterfaceC19509611El
    public final String getTaskType() {
        return this.LIZ.getTaskType();
    }

    public C19509011Ef(InterfaceC19509611El originTask) {
        Intrinsics.checkNotNullParameter(originTask, "originTask");
        this.LIZ = originTask;
    }
}
