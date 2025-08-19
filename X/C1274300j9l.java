package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* renamed from: X.0j9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1274300j9l {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZ), Long.valueOf(this.LIZLLL));
    }

    public static C1274300j9l LIZ(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            C1274300j9l c1274300j9l = new C1274300j9l(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return c1274300j9l;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.profileinstall.pr.ProfileVerifier$Cache", "reaffi", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                dataInputStream.close();
                throw th;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.op.profileinstall.pr.ProfileVerifier$Cache", "reaffi", "java/lang/Throwable", ProfileManager.VERSION);
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public final void LIZIZ(File file) throws IOException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.LIZ);
            dataOutputStream.writeInt(this.LIZIZ);
            dataOutputStream.writeLong(this.LIZJ);
            dataOutputStream.writeLong(this.LIZLLL);
            dataOutputStream.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.profileinstall.pr.ProfileVerifier$Cache", "writeOnFile", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                dataOutputStream.close();
                throw th;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.op.profileinstall.pr.ProfileVerifier$Cache", "writeOnFile", "java/lang/Throwable", ProfileManager.VERSION);
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1274300j9l)) {
            return false;
        }
        C1274300j9l c1274300j9l = (C1274300j9l) obj;
        if (this.LIZIZ == c1274300j9l.LIZIZ && this.LIZJ == c1274300j9l.LIZJ && this.LIZ == c1274300j9l.LIZ && this.LIZLLL == c1274300j9l.LIZLLL) {
            return true;
        }
        return false;
    }

    public C1274300j9l(int i, int i2, long j, long j2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
