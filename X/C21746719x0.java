package X;

import com.google.archivepatcher.applier.PatchFormatException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.logging.Logger;

/* renamed from: X.19x0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21746719x0 {
    public static final /* synthetic */ int LIZ = 0;

    static {
        Logger.getLogger(C21746719x0.class.getName());
    }

    public static final long LIZIZ(InputStream inputStream) throws PatchFormatException {
        int i = 0;
        long j = 0;
        do {
            j |= inputStream.read() << i;
            i += 8;
        } while (i < 64);
        if (j != Long.MIN_VALUE) {
            if ((Long.MIN_VALUE & j) != 0) {
                return -(Long.MAX_VALUE & j);
            }
            return j;
        }
        throw new PatchFormatException("read negative zero");
    }

    public static void LIZ(AbstractC21746619wz abstractC21746619wz, OutputStream outputStream, InputStream inputStream) throws IOException {
        byte[] bArr = new byte[16];
        try {
            C21745619wp.LIZIZ(inputStream, bArr, 16);
            String str = new String(bArr, 0, 16, "US-ASCII");
            if ("ENDSLEY/BSDIFF43".equals(str)) {
                long jLIZIZ = abstractC21746619wz.LIZIZ();
                long j = 2147483647L;
                if (jLIZIZ <= 2147483647L) {
                    long jLIZIZ2 = LIZIZ(inputStream);
                    long j2 = 0;
                    if (jLIZIZ2 >= 0 && jLIZIZ2 <= 2147483647L) {
                        byte[] bArr2 = new byte[49152];
                        byte[] bArr3 = new byte[49152];
                        long j3 = 0;
                        long j4 = 0;
                        while (j3 < jLIZIZ2) {
                            long jLIZIZ3 = LIZIZ(inputStream);
                            long jLIZIZ4 = LIZIZ(inputStream);
                            long jLIZIZ5 = LIZIZ(inputStream);
                            if (jLIZIZ3 >= j2 && jLIZIZ3 <= j) {
                                if (jLIZIZ4 >= j2 && jLIZIZ4 <= j) {
                                    if (jLIZIZ5 >= -2147483648L && jLIZIZ5 <= j) {
                                        j3 = j3 + jLIZIZ3 + jLIZIZ4;
                                        if (j3 <= jLIZIZ2) {
                                            long j5 = j4 + jLIZIZ3 + jLIZIZ5;
                                            if (j5 <= jLIZIZ) {
                                                if (j5 >= j2) {
                                                    InputStream inputStreamLIZJ = new C21746419wx(abstractC21746619wz, j4, Math.max(abstractC21746619wz.LIZIZ() - j4, j2)).LIZJ();
                                                    if (jLIZIZ3 > j2) {
                                                        int i = (int) jLIZIZ3;
                                                        while (i > 0) {
                                                            try {
                                                                int iMin = Math.min(i, 49152);
                                                                C21745619wp.LIZIZ(inputStreamLIZJ, bArr2, iMin);
                                                                C21745619wp.LIZIZ(inputStream, bArr3, iMin);
                                                                for (int i2 = 0; i2 < iMin; i2++) {
                                                                    bArr2[i2] = (byte) (bArr2[i2] + bArr3[i2]);
                                                                }
                                                                outputStream.write(bArr2, 0, iMin);
                                                                i -= iMin;
                                                            } catch (Throwable th) {
                                                                try {
                                                                    throw th;
                                                                } catch (Throwable th2) {
                                                                    if (inputStreamLIZJ != null) {
                                                                        try {
                                                                            inputStreamLIZJ.close();
                                                                            throw th2;
                                                                        } catch (Throwable th3) {
                                                                            th.addSuppressed(th3);
                                                                            throw th2;
                                                                        }
                                                                    }
                                                                    throw th2;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (inputStreamLIZJ != null) {
                                                        inputStreamLIZJ.close();
                                                    }
                                                    if (jLIZIZ4 > j2) {
                                                        int i3 = (int) jLIZIZ4;
                                                        while (i3 > 0) {
                                                            int iMin2 = Math.min(49152, i3);
                                                            C21745619wp.LIZIZ(inputStream, bArr2, iMin2);
                                                            outputStream.write(bArr2, 0, iMin2);
                                                            i3 -= iMin2;
                                                        }
                                                    }
                                                    j4 = j5;
                                                    j = 2147483647L;
                                                    j2 = 0;
                                                } else {
                                                    throw new PatchFormatException("expectedFinalOldDataOffset is negative");
                                                }
                                            } else {
                                                throw new PatchFormatException("expectedFinalOldDataOffset too large");
                                            }
                                        } else {
                                            throw new PatchFormatException("expectedFinalNewDataBytesWritten too large");
                                        }
                                    } else {
                                        throw new PatchFormatException("bad offsetToNextInput");
                                    }
                                } else {
                                    throw new PatchFormatException("bad copySegmentLength");
                                }
                            } else {
                                throw new PatchFormatException("bad diffSegmentLength");
                            }
                        }
                        return;
                    }
                    throw new PatchFormatException("bad newSize");
                }
                throw new PatchFormatException("bad oldSize");
            }
            throw new PatchFormatException(String.format("bad signature: found %s should've been %s", str, "ENDSLEY/BSDIFF43"));
        } catch (IOException e) {
            throw new PatchFormatException("truncated signature", e);
        }
    }
}
