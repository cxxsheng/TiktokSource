package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.signature.VerifyException;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.util.concurrent.atomic.AtomicReference;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* renamed from: X.0HV0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HV0 {
    public static final AtomicReference<byte[]> LIZ = new AtomicReference<>();

    public static void LIZIZ(InputStream inputStream) {
        byte[] andSet = LIZ.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[4096];
        }
        while (inputStream.read(andSet, 0, andSet.length) != -1) {
        }
        LIZ.set(andSet);
    }

    public static Certificate[][] LIZ(JarFile jarFile, JarEntry jarEntry) throws IOException {
        InputStream inputStream = null;
        try {
            try {
                InputStream inputStream2 = jarFile.getInputStream(jarEntry);
                LIZIZ(inputStream2);
                Certificate[][] certificateArr = {jarEntry.getCertificates()};
                try {
                    inputStream2.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
                return certificateArr;
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        inputStream.close();
                        throw th;
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                        throw th;
                    }
                }
                throw th;
            }
        } catch (IOException | RuntimeException e3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed reading ");
            sb.append(jarEntry.getName());
            sb.append(" in ");
            sb.append(jarFile);
            throw new VerifyException(5, StringBuilderCache.release(sb), e3);
        }
    }
}
