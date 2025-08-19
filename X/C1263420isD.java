package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;

/* renamed from: X.0isD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263420isD {
    public static int LIZ = -1;
    public static int LIZIZ = -1;

    public static long LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
        if (jCurrentTimeMillis <= 0) {
            return -1L;
        }
        return jCurrentTimeMillis;
    }

    public static long LIZIZ() {
        long foregroundUseTime = AppMonitor.INSTANCE.getForegroundUseTime(System.currentTimeMillis());
        if (foregroundUseTime <= 0) {
            return -1L;
        }
        return foregroundUseTime;
    }

    public static int LIZJ(String str) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        String strLJFF = C0IJF.LJIIL().LJFF(applicationContext, str);
        String releaseBuild = appContextManager.getReleaseBuild();
        if (TextUtils.isEmpty(strLJFF)) {
            C0IJF.LJIIL().LJIIJJI(applicationContext, str, releaseBuild);
            return 3;
        }
        if (!TextUtils.equals(strLJFF, releaseBuild)) {
            C0IJF.LJIIL().LJIIJJI(applicationContext, str, releaseBuild);
            return 2;
        }
        return 1;
    }
}
