package X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822380xPl {
    public static final C1822380xPl LIZ = new C1822380xPl();

    public static float LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C0W46.LIZ(context) - C0W46.LIZIZ(context);
    }

    public static float LIZIZ(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            i = displayMetrics.widthPixels;
        } else {
            i = 0;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(int r15, boolean r16, boolean r17, int r18, java.util.List r19, kotlin.jvm.functions.Function2 r20) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1822380xPl.LIZJ(int, boolean, boolean, int, java.util.List, kotlin.jvm.functions.Function2):void");
    }
}
