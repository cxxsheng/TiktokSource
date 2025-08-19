package X;

import android.app.Application;
import com.GlobalProxyLancet;
import java.io.File;

/* renamed from: X.1G6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331091G6m {
    public final Application LIZ;
    public File LIZIZ;
    public File LIZJ;
    public File LIZLLL;
    public File LJ;

    public final File LIZ() {
        if (this.LIZJ == null) {
            this.LIZJ = new File(LIZIZ(), "local-record.info");
        }
        return this.LIZJ;
    }

    public final File LIZIZ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ), "hotfix-root");
        }
        return this.LIZIZ;
    }

    public C2331091G6m(Application application) {
        this.LIZ = application;
    }
}
