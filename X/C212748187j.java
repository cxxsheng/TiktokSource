package X;

import com.google.common.base.Preconditions;
import com.google.common.io.ByteStreams;
import com.google.common.io.FileWriteMode;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayDeque;

/* renamed from: X.187j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212748187j {
    public static void LIZ(File file, File file2) throws Throwable {
        Preconditions.checkArgument(!file.equals(file2), "Source %s and destination %s must be different", file, file2);
        C212752187n c212752187n = new C212752187n(file);
        C212746187h c212746187h = new C212746187h(file2, new FileWriteMode[0]);
        Preconditions.checkNotNull(c212746187h);
        C212749187k c212749187k = new C212749187k(C212749187k.d);
        try {
            FileInputStream fileInputStream = new FileInputStream(c212752187n.LIZ);
            ((ArrayDeque) c212749187k.b).addFirst(fileInputStream);
            FileOutputStream fileOutputStream = new FileOutputStream(c212746187h.LIZ, c212746187h.LIZIZ.contains(FileWriteMode.APPEND));
            ((ArrayDeque) c212749187k.b).addFirst(fileOutputStream);
            ByteStreams.copy(fileInputStream, fileOutputStream);
        } finally {
        }
    }
}
