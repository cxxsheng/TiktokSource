package X;

import android.content.Context;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.GlobalProxyLancet;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1413505Yk {
    public static WeakReference<EditText> LIZ;

    public static void LIZ(Context context, MotionEvent ev) {
        EditText editText;
        InputMethodManager inputMethodManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ev, "ev");
        WeakReference<EditText> weakReference = LIZ;
        if (weakReference != null && (editText = weakReference.get()) != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(editText, iArr);
            int[] iArr2 = {iArr[0], iArr[1], iArr[0] + editText.getWidth(), iArr[1] + editText.getHeight()};
            IBinder windowToken = editText.getWindowToken();
            if (ev.getX() > iArr2[0] && ev.getX() < iArr2[2] && ev.getY() > iArr2[1] && ev.getY() < iArr2[3]) {
                return;
            }
            Object systemService = context.getSystemService("input_method");
            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                inputMethodManager.hideSoftInputFromWindow(windowToken, 2);
            }
            editText.clearFocus();
            LIZ = null;
        }
    }
}
