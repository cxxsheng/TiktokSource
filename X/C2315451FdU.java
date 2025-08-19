package X;

import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2315451FdU implements InterfaceC2316301Fer {
    public FileOutputStream LIZ;

    public void LIZ() throws IOException {
        FileOutputStream fileOutputStreamLIZIZ = LIZIZ();
        if (fileOutputStreamLIZIZ != null) {
            fileOutputStreamLIZIZ.close();
        }
    }

    public final FileOutputStream LIZIZ() {
        FileOutputStream fileOutputStream = this.LIZ;
        if (fileOutputStream != null) {
            return fileOutputStream;
        }
        Intrinsics.throwUninitializedPropertyAccessException("outputStream");
        return null;
    }

    @Override // X.InterfaceC2316301Fer
    public void close() throws IOException {
        FileOutputStream fileOutputStreamLIZIZ = LIZIZ();
        if (fileOutputStreamLIZIZ != null) {
            fileOutputStreamLIZIZ.close();
        }
    }

    public void LIZJ(byte[] buffer, int i) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        FileOutputStream fileOutputStreamLIZIZ = LIZIZ();
        if (fileOutputStreamLIZIZ != null) {
            fileOutputStreamLIZIZ.write(buffer, 0, i);
        }
    }
}
