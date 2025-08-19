package X;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2315491FdY implements InterfaceC2316301Fer {
    public InputStream LIZ;

    @Override // X.InterfaceC2316301Fer
    public void close() throws IOException {
        InputStream inputStream = this.LIZ;
        if (inputStream == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputStream");
            inputStream = null;
        }
        inputStream.close();
    }

    public int LIZ(byte[] b, int i) {
        Intrinsics.checkNotNullParameter(b, "b");
        InputStream inputStream = this.LIZ;
        if (inputStream == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputStream");
            inputStream = null;
        }
        return inputStream.read(b, 0, i);
    }
}
