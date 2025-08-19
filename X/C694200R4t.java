package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R4t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694200R4t implements InterfaceC694210R4u {
    public final InterfaceC687550QrG LIZ;

    @Override // X.InterfaceC694210R4u
    public final void run() {
        if (!this.LIZ.vD0().isMuted()) {
            InterfaceC687550QrG cameraApiComponent = this.LIZ;
            Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
            cameraApiComponent.l0().getAudioController().LJI(C1496380ovx.LIZ("bpea-audio_tools_default_record_start"), true);
        }
    }

    public C694200R4t(InterfaceC687550QrG cameraApiComponent) {
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        this.LIZ = cameraApiComponent;
    }
}
