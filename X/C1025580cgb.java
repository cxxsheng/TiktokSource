package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cgb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025580cgb implements InterfaceC986403md {
    public final InterfaceC1025590cgc LIZ;

    @Override // X.InterfaceC986403md
    public final void LIZLLL() {
        this.LIZ.onResume(true);
    }

    @Override // X.InterfaceC986403md
    public final void stopPlay() {
        this.LIZ.onPause();
    }

    public C1025580cgb(InterfaceC1025590cgc storyScrollStateManager) {
        Intrinsics.checkNotNullParameter(storyScrollStateManager, "storyScrollStateManager");
        this.LIZ = storyScrollStateManager;
    }

    @Override // X.InterfaceC986403md
    public final void LIZ(AbstractC1678190tfC item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZ.LIZJ(item);
    }

    @Override // X.InterfaceC986403md
    public final void LIZIZ(AbstractC1678190tfC item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZ.LJ(item);
    }

    @Override // X.InterfaceC986403md
    public final void LIZJ(AbstractC1678190tfC item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZ.LIZIZ(item);
    }
}
