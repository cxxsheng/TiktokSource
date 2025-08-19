package X;

import com.bef.effectsdk.BuildConfig;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvServiceImpl;

/* renamed from: X.0Gr4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432630Gr4 {
    public static int LIZ;
    public static InterfaceC432780GrJ LIZIZ;

    public static String LIZ(boolean z) {
        return z ? "79.0.0" : "32.0.2";
    }

    public static String LIZIZ() {
        C2268221DjV.LIZ().LJJZZIII().getEffectSDKVersion();
        return BuildConfig.VERSION_NAME;
    }

    public static void LIZJ(MvServiceImpl mvServiceImpl) {
        if (mvServiceImpl == null) {
            int i = LIZ - 1;
            LIZ = i;
            if (i <= 0) {
                LIZIZ = null;
                return;
            }
            return;
        }
        LIZIZ = mvServiceImpl;
        LIZ++;
    }
}
