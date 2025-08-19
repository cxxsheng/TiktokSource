package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765500Tth {
    public static int LIZ() {
        return ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ();
    }

    public static Context LIZIZ() {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return applicationLIZIZ;
    }

    public static long LIZLLL() {
        return ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LJFF();
    }

    public static boolean LJFF() {
        if (LIZ() == 325528) {
            return true;
        }
        return false;
    }

    public static String LIZJ() {
        String strLIZJ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getChannel(...)");
        return strLIZJ;
    }

    public static long LJ() {
        C2268221DjV.LIZ().getApplicationService().getClass();
        return AppContextManager.INSTANCE.getVersionCode();
    }
}
