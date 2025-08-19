package X;

import O.O;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Lw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563170Lw8 {
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, WeakReference<View>> LIZIZ = new ConcurrentHashMap<>();
    public final int LIZJ = 10000;

    public static String LIZ(View view) {
        String string;
        boolean z;
        CharSequence contentDescription = view.getContentDescription();
        if (contentDescription != null) {
            string = contentDescription.toString();
        } else {
            string = null;
        }
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && (view instanceof TextView)) {
            try {
                return ((TextView) view).getText().toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.acc.pro13.vie51", "rea8lab", "java/lang/Exception", ProfileManager.VERSION);
                AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
                return "";
            }
        }
        return string;
    }
}
