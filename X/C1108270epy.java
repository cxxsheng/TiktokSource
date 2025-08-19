package X;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0epy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108270epy {
    public static DisplayMetrics LIZIZ(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            return displayMetrics;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.ui.pen13", "gdis1met2", "java/lang/Exception", ProfileManager.VERSION);
            return displayMetrics;
        }
    }

    public static float LIZ(Context context, DisplayMetrics displayMetrics, float f) {
        return displayMetrics.heightPixels - UIUtils.dip2Px(context, f);
    }
}
