package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15yN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20736015yN extends AbstractC20736115yO {
    @Override // X.AbstractC20736115yO
    public final void LIZIZ() {
        if (Intrinsics.areEqual(this.LIZIZ, C20735615yJ.LIZ)) {
            this.LIZIZ.LIZ(this.LIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20736015yN(AbstractC20734715yA task) {
        super(task);
        Intrinsics.checkNotNullParameter(task, "task");
    }

    @Override // X.AbstractC20736115yO
    public final void LIZ(InterfaceC20737515yc newStatus) {
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        if (!Intrinsics.areEqual(this.LIZIZ, C20736915yW.LIZ) && !Intrinsics.areEqual(this.LIZIZ, C20737115yY.LIZ) && !Intrinsics.areEqual(this.LIZIZ, C20737015yX.LIZ)) {
            this.LIZIZ = newStatus;
            newStatus.LIZ(this.LIZ);
        }
    }
}
