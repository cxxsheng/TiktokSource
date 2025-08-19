package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1882690yz2 implements InterfaceC1101350eeo {
    @Override // X.InterfaceC1101350eeo
    public abstract void LIZ(int i, int i2, String str, String str2);

    @Override // X.InterfaceC1101350eeo
    public void LIZIZ(int i, String outFile, String speakerId, String str, boolean z) {
        Intrinsics.checkNotNullParameter(outFile, "outFile");
        Intrinsics.checkNotNullParameter(speakerId, "speakerId");
    }

    @Override // X.InterfaceC1101350eeo
    public final void LIZJ(int i) {
    }

    @Override // X.InterfaceC1101350eeo
    public final void LIZLLL(int i) {
    }

    @Override // X.InterfaceC1101350eeo
    public final void LJ(int i, String result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // X.InterfaceC1101350eeo
    public abstract void onCancel(int i);
}
