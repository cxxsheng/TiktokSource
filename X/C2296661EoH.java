package X;

import android.content.Context;
import com.tt.miniapp.offlinezip.OfflineZipFileHelper;
import java.io.File;

/* renamed from: X.1EoH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2296661EoH {
    public static volatile boolean LIZ;
    public static volatile File LIZIZ;
    public static volatile File LIZJ;
    public static volatile File LIZLLL;
    public static volatile File LJ;

    public static void LIZ(Context context) {
        if (LIZIZ != null) {
            return;
        }
        synchronized ("favorite_guide") {
            if (LIZIZ != null) {
                return;
            }
            File moduleDir = OfflineZipFileHelper.INSTANCE.getModuleDir(context, "favorite_guide");
            if (moduleDir.exists() && moduleDir.canRead()) {
                LIZIZ = moduleDir;
                File file = new File(LIZIZ, "lottie_replay_guide.json");
                if (file.exists()) {
                    LIZJ = file;
                }
                File file2 = new File(LIZIZ, "images");
                if (file2.exists()) {
                    LIZLLL = file2;
                }
                File file3 = new File(LIZIZ, "shadow.png");
                if (file3.exists()) {
                    LJ = file3;
                }
            }
        }
    }
}
