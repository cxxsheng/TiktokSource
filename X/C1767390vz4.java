package X;

/* renamed from: X.0vz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1767390vz4 implements InterfaceC1768100w0D {
    public static volatile C1767390vz4 a;

    @Override // X.InterfaceC1768100w0D
    public final void onCaptureStarted(int i, int i2) {
    }

    @Override // X.InterfaceC1768100w0D
    public final void onCaptureStopped(int i) {
    }

    @Override // X.InterfaceC1768100w0D
    public final void onError(int i, String str) {
    }

    @Override // X.InterfaceC1768100w0D
    public final void onInfo(int i, int i2, String str) {
    }

    @Override // X.InterfaceC1768100w0D
    public final void onInfoForTrack(int i, int i2, String str, long j) {
    }

    public static C1767390vz4 LIZ() {
        C1767390vz4 c1767390vz4;
        synchronized (C1767390vz4.class) {
            if (a == null) {
                synchronized (C1767390vz4.class) {
                    a = new C1767390vz4();
                }
            }
            c1767390vz4 = a;
        }
        return c1767390vz4;
    }
}
