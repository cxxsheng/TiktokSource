package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.0iwl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266240iwl implements InterfaceC1266420ix3 {
    public final FileOutputStream LIZ;

    @Override // X.InterfaceC1266420ix3
    public final void flush() throws IOException {
        FileOutputStream fileOutputStream = this.LIZ;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.flush();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.dumper.t.JavaStringDumperImpl", "flu", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1266420ix3
    public final void release() throws IOException {
        FileOutputStream fileOutputStream = this.LIZ;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.dumper.t.JavaStringDumperImpl", "rel", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1266420ix3
    public final void LIZ(int i) throws IOException {
        LIZLLL(Integer.toString(i));
    }

    @Override // X.InterfaceC1266420ix3
    public final void LIZIZ(long j) throws IOException {
        LIZLLL(Long.toString(j));
    }

    public C1266240iwl(String str) {
        FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(new File(str));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.dumper.t.JavaStringDumperImpl", "<i", "java/io/IOException", ProfileManager.VERSION);
            fileOutputStream = null;
        }
        this.LIZ = fileOutputStream;
    }

    @Override // X.InterfaceC1266420ix3
    public final void LIZLLL(String str) throws IOException {
        FileOutputStream fileOutputStream = this.LIZ;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.write(str.getBytes());
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.dumper.t.JavaStringDumperImpl", "dumpString", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1266420ix3
    public final void LIZJ(char[] cArr, int i) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append(cArr);
        LIZLLL(sb.toString());
    }
}
