package X;

import android.content.Context;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G03, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G03 {
    public static final int LIZ = C2321321Fmx.LIZJ(375);
    public static final int LIZIZ = C2321321Fmx.LIZJ(700);
    public static final int LIZJ = C2321321Fmx.LIZJ(20);
    public static final int LIZLLL = C2321321Fmx.LIZJ(70);

    public static boolean LIZLLL() {
        if (!HostServiceUtilsKt.LJIJ().isPad() && !HostServiceUtilsKt.LJIJ().isFoldDevice()) {
            return false;
        }
        return true;
    }

    public static int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJ(context)) {
            return LIZ;
        }
        return C1555340qT3.LIZIZ();
    }

    public static int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(context);
        duxWindowAdaptManager.getClass();
        BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
        if (Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) || Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) || Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) || Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF)) {
            return 1;
        }
        return 3;
    }

    public static int LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJ(context)) {
            int iLIZ = C1555340qT3.LIZ() - (LIZJ * 2);
            int i = LIZIZ;
            if (iLIZ > i) {
                iLIZ = i;
            }
            return iLIZ - LIZLLL;
        }
        LiveLifeSaaSUtil.LIZ();
        return C2343111Gh0.LJIILLIIL();
    }

    public static boolean LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (HostServiceUtilsKt.LJIJ().isPad()) {
            return true;
        }
        if (HostServiceUtilsKt.LJIJ().isFoldDevice() && LIZIZ(context) == 3) {
            return true;
        }
        return false;
    }
}
