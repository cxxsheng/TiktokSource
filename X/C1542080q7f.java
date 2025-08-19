package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542080q7f {
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("PFJM10");
    public static int LIZIZ;

    public static Display LIZ(Context context) {
        WindowManager windowManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            windowManager = ((Activity) context).getWindowManager();
        } else {
            Object systemService = context.getSystemService("window");
            if (systemService != null) {
                windowManager = (WindowManager) systemService;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
            }
        }
        if (windowManager != null) {
            return windowManager.getDefaultDisplay();
        }
        return null;
    }

    public static int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Display displayLIZ = LIZ(context);
        if (displayLIZ != null) {
            try {
                Point point = new Point();
                displayLIZ.getRealSize(point);
                return point.y;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_lynx_api.ut.ScreenUiUtils", "gscrhe", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
                return 0;
            }
        }
        return 0;
    }

    public static int LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Display displayLIZ = LIZ(context);
        if (displayLIZ != null) {
            try {
                Point point = new Point();
                displayLIZ.getSize(point);
                return point.x;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_lynx_api.ut.ScreenUiUtils", "gscrwid1", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
                return 0;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZLLL(android.content.Context r14) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1542080q7f.LIZLLL(android.content.Context):int");
    }

    public static int LJ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
        return (int) ((f / resources.getDisplayMetrics().density) + 0.5f);
    }
}
