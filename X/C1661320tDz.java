package X;

/* renamed from: X.0tDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661320tDz {
    public static <Data> C1660930tDM LIZ(InterfaceC1661290tDw<Data> interfaceC1661290tDw) {
        if (interfaceC1661290tDw.isPaused()) {
            return interfaceC1661290tDw.resume();
        }
        if (!interfaceC1661290tDw.isPlaying()) {
            return interfaceC1661290tDw.start();
        }
        return new C1660930tDM(false, "player is playing");
    }
}
