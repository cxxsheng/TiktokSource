package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import java.io.File;

/* renamed from: X.16E5, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16E5 {
    public static final String LIZ;
    public static final String LIZIZ;

    public static String LIZ() {
        String string;
        Keva repo = Keva.getRepo("poi_repo");
        if (repo == null || (string = repo.getString("poi_mob_check_local_version", "")) == null) {
            return "";
        }
        return string;
    }

    static {
        String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()), "poi_mob_check").getAbsolutePath();
        LIZ = new File(absolutePath, "zip").getAbsolutePath();
        LIZIZ = new File(absolutePath, "unzip").getAbsolutePath();
    }
}
