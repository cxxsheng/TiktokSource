package X;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.0cDD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007360cDD {
    public static int LIZLLL() {
        IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
        C840900Ws1.LIZLLL();
        int iLIZJ = C840900Ws1.LIZJ();
        int iLIZIZ = C840900Ws1.LIZIZ();
        if (iPadCommonServiceLIZJ.LIZIZ()) {
            return Math.max(iLIZJ, iLIZIZ);
        }
        return Math.min(iLIZJ, iLIZIZ);
    }

    public static boolean LJ() {
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null || Build.VERSION.SDK_INT < 24) {
            return false;
        }
        return mainActivity.isInMultiWindowMode();
    }

    public static int LIZIZ() {
        int iLIZJ = (LIZJ() - DimensUtilKt.LIZIZ(96)) - DuxUnitExtensionKt.LIZ(24);
        if (iLIZJ > DimensUtilKt.LIZIZ(716)) {
            return DimensUtilKt.LIZIZ(716);
        }
        return iLIZJ;
    }

    public static int LIZJ() {
        IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
        int iLIZLLL = C840900Ws1.LIZLLL();
        int iLIZJ = C840900Ws1.LIZJ();
        int iLIZIZ = C840900Ws1.LIZIZ() - iLIZLLL;
        if (iPadCommonServiceLIZJ.LIZIZ()) {
            return Math.min(iLIZJ, iLIZIZ);
        }
        return Math.max(iLIZJ, iLIZIZ);
    }

    public static int[] LIZ() {
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null) {
            return new int[]{C840900Ws1.LIZJ(), C840900Ws1.LIZIZ()};
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = mainActivity.getWindow().getWindowManager().getCurrentWindowMetrics().getBounds();
            return new int[]{bounds.right - bounds.left, (bounds.bottom - bounds.top) - C840900Ws1.LIZLLL()};
        }
        return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
    }
}
