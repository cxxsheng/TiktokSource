package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.0ThR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757900ThR {
    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.pu.bas32", "clostr1", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    public static FileInputStream LIZJ(File file) {
        try {
            return new FileInputStream(file);
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.pu.bas32", "gfiinpstr1", "java/io/FileNotFoundException", ProfileManager.VERSION);
            return null;
        }
    }

    public static byte[] LIZLLL(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        if (inputStream != null) {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream(524288);
                try {
                    try {
                        LIZIZ(inputStream, byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        LIZ(byteArrayOutputStream);
                        return byteArray;
                    } catch (IOException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.pu.bas32", "reainpstr1", "java/io/IOException", ProfileManager.VERSION);
                        LIZ(byteArrayOutputStream);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    LIZ(byteArrayOutputStream2);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                byteArrayOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                LIZ(byteArrayOutputStream2);
                throw th;
            }
        }
        return null;
    }

    public static void LIZIZ(InputStream inputStream, OutputStream outputStream) throws IOException {
        try {
            try {
                byte[] bArr = new byte[524288];
                if (!(inputStream instanceof BufferedInputStream)) {
                    inputStream = new BufferedInputStream(inputStream, 524288);
                }
                if (!(outputStream instanceof BufferedOutputStream)) {
                    outputStream = new BufferedOutputStream(outputStream, 524288);
                }
                int i = inputStream.read(bArr);
                if (i != -1) {
                    outputStream.write(bArr, 0, i);
                    outputStream.flush();
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.pu.bas32", "copwitoutclo8", "java/io/IOException", ProfileManager.VERSION);
                StorageManagerService.LIZ().showStorageFullDialog();
                throw e;
            }
        } finally {
            LIZ(inputStream);
        }
    }
}
