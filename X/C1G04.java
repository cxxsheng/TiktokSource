package X;

import android.content.Context;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G04, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G04 {
    public static final int LIZ = C1FZO.LIZJ(375);
    public static final int LIZIZ = C1FZO.LIZJ(700);
    public static final int LIZJ = C1FZO.LIZJ(20);
    public static final int LIZLLL = C1FZO.LIZJ(70);

    public static boolean LIZLLL() {
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return false;
        }
        return true;
    }

    public static int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJ(context)) {
            return LIZ;
        }
        return C0BUG.LIZIZ();
    }

    public static int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(context);
        duxWindowAdaptManager.getClass();
        BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
        if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF)) {
            return 3;
        }
        return 1;
    }

    public static int LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJ(context)) {
            int iLIZ = C0BUG.LIZ() - (LIZJ * 2);
            int i = LIZIZ;
            if (iLIZ > i) {
                iLIZ = i;
            }
            return iLIZ - LIZLLL;
        }
        AppContextManager.INSTANCE.getApplicationContext();
        return C2343121Gh1.LJIILLIIL();
    }

    public static boolean LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return true;
        }
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && LIZIZ(context) == 3) {
            return true;
        }
        return false;
    }
}
