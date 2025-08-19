package X;

import java.net.URI;

/* renamed from: X.0jJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public interface InterfaceC1280590jJu {
    public static final C1280610jJw LIZ = new InterfaceC1280590jJu() { // from class: X.0jJw
        @Override // X.InterfaceC1280590jJu
        public final boolean LIZ(C1280640jJz c1280640jJz, URI uri) {
            return true;
        }
    };

    boolean LIZ(C1280640jJz c1280640jJz, URI uri);

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0jJw] */
    static {
        new InterfaceC1280590jJu() { // from class: X.0jJv
            @Override // X.InterfaceC1280590jJu
            public final boolean LIZ(C1280640jJz c1280640jJz, URI uri) {
                return C1280640jJz.LIZ(c1280640jJz.d, uri.getHost());
            }
        };
    }
}
