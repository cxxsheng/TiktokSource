package X;

import android.content.Context;
import com.GlobalProxyLancet;
import java.io.File;
import okhttp3.ConnectionPool;

/* renamed from: X.0jIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280020jIz {
    public static final C1280020jIz LIZ = new C1280020jIz();
    public static final String LIZIZ = ConnectionPool.class.getName();
    public static final C08GS LIZJ = C08GS.LIZ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static volatile File LJFF;

    public final void LIZ(Context context) {
        if (LJFF == null) {
            synchronized (this) {
                if (LJFF == null) {
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
                    if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.mkdir();
                    }
                    LJFF = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "tasco_monitor");
                }
            }
        }
    }
}
