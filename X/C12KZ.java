package X;

import android.os.Build;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12KZ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12KZ {
    public static View.AccessibilityDelegate LIZ(View view) throws IllegalAccessException, IllegalArgumentException {
        Object obj;
        Intrinsics.checkNotNullParameter(view, "view");
        if (Build.VERSION.SDK_INT >= 29) {
            return view.getAccessibilityDelegate();
        }
        Field field = C19805612Uh.LJII;
        if (field == null) {
            return null;
        }
        try {
            obj = field.get(view);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sight.ScrollableViewDetector$Companion", "getAccessibilityDelegate", "java/lang/Exception", ProfileManager.VERSION);
            obj = null;
        }
        if (!(obj instanceof View.AccessibilityDelegate)) {
            return null;
        }
        return (View.AccessibilityDelegate) obj;
    }
}
