package X;

import java.io.Closeable;
import java.io.IOException;

/* renamed from: X.19wi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21744919wi {
    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception unused) {
        }
    }
}
