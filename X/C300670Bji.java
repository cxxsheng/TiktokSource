package X;

import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300670Bji {
    public static final DisplayMetrics LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;

    static {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        LIZ = displayMetrics;
        LIZIZ = -1;
        LIZJ = -1;
        Object systemService = ApplicationHolder.getApplication().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        LIZIZ = Math.min(i, i2);
        LIZJ = Math.max(i, i2);
    }
}
