package X;

import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nSY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439710nSY implements InterfaceC21104417bb {
    public final InterfaceC2381661I4z LIZ;
    public final C1439700nSX LIZIZ;
    public InterfaceC1439730nSa LIZJ;

    public final void LIZLLL() {
        ((InterfaceC1439720nSZ) C1486650ogG.LIZJ(InterfaceC1439720nSZ.class)).LLJJIJI(this);
        this.LIZ.LLLLJ(this.LIZIZ);
        this.LIZJ = null;
    }

    public final void LJ() {
        this.LIZ.LLJJIJIIJIL(this.LIZIZ);
        ((InterfaceC1439720nSZ) C1486650ogG.LIZJ(InterfaceC1439720nSZ.class)).v0(this);
    }

    @Override // X.InterfaceC21104417bb
    public final void LIZ(C21104217bZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
    }

    @Override // X.InterfaceC21104417bb
    public final void LIZIZ(C21104217bZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0nSX] */
    public C1439710nSY(InterfaceC2381661I4z stickerHandler) {
        Intrinsics.checkNotNullParameter(stickerHandler, "stickerHandler");
        this.LIZ = stickerHandler;
        this.LIZIZ = new InterfaceC671050QDs() { // from class: X.0nSX
            @Override // X.InterfaceC671050QDs
            public final void qg(C638600OuV msg, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
                InterfaceC1439730nSa interfaceC1439730nSa = this.a.LIZJ;
                if (interfaceC1439730nSa != null) {
                    interfaceC1439730nSa.LIZ(msg.LIZ, msg.LIZIZ, msg.LIZJ, msg.LIZLLL);
                }
            }
        };
    }

    @Override // X.InterfaceC21104417bb
    public final void LIZJ(int i, int i2, int i3, String str) {
        this.LIZ.LLJILLL(new C638600OuV(i, i2, i3, str), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, "StickerMessageManager_sendMsgToEffect");
    }
}
