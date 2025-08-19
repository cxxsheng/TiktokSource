package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttapkdiffpatch.applier.decoder.TTPatchParseException;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* renamed from: X.19wR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21743219wR {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public File LJ;

    public final void LIZ(File file) throws TTPatchParseException {
        C21743119wQ c21743119wQ;
        FileInputStream fileInputStream;
        long j;
        byte[] bArr;
        if (this.LJ != null) {
            return;
        }
        if (file != null) {
            try {
                fileInputStream = new FileInputStream(this.LIZ);
                try {
                    fileInputStream.skip(this.LIZIZ);
                    c21743119wQ = new C21743119wQ(fileInputStream);
                    try {
                        j = this.LIZJ;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.s.a.ttapkdiffpatch.applier.TTPatch$DiffFileStub", "writeToTempFile", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            C1791980wcj.LIZ(c21743119wQ);
                            C1791980wcj.LIZ(fileInputStream);
                            this.LJ = file;
                            return;
                        } catch (Throwable th2) {
                            C1791980wcj.LIZ(c21743119wQ);
                            C1791980wcj.LIZ(fileInputStream);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c21743119wQ = null;
                }
            } catch (Throwable th4) {
                th = th4;
                c21743119wQ = null;
                fileInputStream = null;
            }
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    if (32768 < j) {
                        bArr = new byte[32768];
                    } else {
                        bArr = new byte[(int) j];
                    }
                    while (j > 0) {
                        int i = c21743119wQ.read(bArr, 0, bArr.length);
                        if (i == -1) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                        j -= i;
                        if (j <= 32768 && j > 0) {
                            bArr = new byte[(int) j];
                        }
                    }
                    bufferedOutputStream.flush();
                    C1791980wcj.LIZ(bufferedOutputStream);
                    long value = c21743119wQ.b.getValue();
                    if (value != this.LIZLLL) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("except crc32 is ");
                        sb.append(this.LIZLLL);
                        sb.append(" but actual crc32 is ");
                        sb.append(value);
                        throw new TTPatchParseException(1009, StringBuilderCache.release(sb));
                    }
                    C1791980wcj.LIZ(c21743119wQ);
                    C1791980wcj.LIZ(fileInputStream);
                    this.LJ = file;
                    return;
                } catch (Throwable th5) {
                    bufferedOutputStream.flush();
                    C1791980wcj.LIZ(bufferedOutputStream);
                    throw th5;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        throw new TTPatchParseException(1004, "cannot create diff file");
    }

    public C21743219wR(String str, long j, long j2, long j3) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
    }
}
