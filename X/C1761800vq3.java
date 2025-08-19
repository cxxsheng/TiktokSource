package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761800vq3 implements InterfaceC1761790vq2 {
    public static final C1761800vq3 LIZ = new C1761800vq3();

    @Override // X.InterfaceC1761790vq2
    public final void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1764640vud.LIZ().getLogger().LIZ(message);
    }

    @Override // X.InterfaceC1761790vq2
    public final void logD(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1764640vud.LIZ().getLogger().logD(message);
    }

    @Override // X.InterfaceC1761790vq2
    public final void logE(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1764640vud.LIZ().getLogger().logE(message);
    }
}
