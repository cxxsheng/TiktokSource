package X;

import java.io.Closeable;
import java.io.IOException;

/* renamed from: X.19rh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21713819rh implements InterfaceC21714119rk {
    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
