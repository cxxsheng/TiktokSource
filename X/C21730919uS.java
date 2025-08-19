package X;

import com.coremedia.iso.boxes.MovieBox;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: X.19uS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21730919uS {
    public static String LIZ(C21714519ro c21714519ro) throws IOException {
        boolean z;
        try {
            C21731119uU c21731119uULIZ = C21730819uR.LIZ(MovieBox.TYPE, C21730819uR.LIZIZ(c21714519ro, 0L, c21714519ro.a.size()));
            if (c21731119uULIZ != null) {
                C21731119uU c21731119uULIZ2 = C21730819uR.LIZ("lpex", C21730819uR.LIZIZ(c21714519ro, c21731119uULIZ.LIZ + c21731119uULIZ.LIZIZ.LIZ(), c21731119uULIZ.LIZIZ.LIZIZ - r0.LIZ()));
                if (c21731119uULIZ2 != null) {
                    c21714519ro.a.position(c21731119uULIZ2.LIZ);
                    ByteBuffer byteBufferLIZIZ = C21730719uQ.LIZIZ(c21714519ro, (int) c21731119uULIZ2.LIZIZ.LIZIZ);
                    byteBufferLIZIZ.position(c21731119uULIZ2.LIZIZ.LIZ());
                    String strLIZ = C21730719uQ.LIZ(18, byteBufferLIZIZ);
                    if (strLIZ.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        if (strLIZ.equals("LivePhotoExtension")) {
                            return C21730719uQ.LIZ(byteBufferLIZIZ.remaining(), byteBufferLIZIZ);
                        }
                    } else {
                        throw new IOException("Failed to find lpex data.");
                    }
                }
                try {
                    c21714519ro.a.close();
                    return null;
                } catch (IOException unused) {
                    return null;
                }
            }
            throw new IOException("Failed to find moov box.");
        } finally {
            try {
                c21714519ro.a.close();
            } catch (IOException unused2) {
            }
        }
    }
}
