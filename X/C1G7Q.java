package X;

import android.app.Application;
import com.GlobalProxyLancet;
import java.io.File;

/* renamed from: X.1G7Q, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G7Q {
    public final Application LIZ;
    public File LIZIZ;
    public File LIZJ;
    public File LIZLLL;
    public File LJ;
    public File LJFF;
    public boolean LJI = true;
    public boolean LJII;

    public final File LIZ() {
        if (this.LIZJ == null) {
            this.LIZJ = new File(LIZIZ(), "local-record.info");
        }
        return this.LIZJ;
    }

    public final File LIZIZ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ), "reparo-root");
        }
        return this.LIZIZ;
    }

    public C1G7Q(Application application) {
        this.LIZ = application;
    }
}
