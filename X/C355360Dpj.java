package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.EditText;
import com.GlobalProxyLancet;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dpj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355360Dpj {
    public static WeakReference<EditText> LIZ;
    public static boolean LIZIZ;
    public static Function1<? super Integer, Unit> LIZJ;

    public static Integer LIZ() {
        EditText editText;
        WeakReference<EditText> weakReference = LIZ;
        if (weakReference != null && (editText = weakReference.get()) != null) {
            return Integer.valueOf(C337620D5h.LJIILJJIL(editText.getText().toString(), 0));
        }
        return null;
    }

    public static boolean LIZIZ(Context context, MotionEvent ev) {
        EditText editText;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ev, "ev");
        WeakReference<EditText> weakReference = LIZ;
        if (weakReference != null && (editText = weakReference.get()) != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(editText, iArr);
            int[] iArr2 = {iArr[0], iArr[1], iArr[0] + editText.getWidth(), iArr[1] + editText.getHeight()};
            editText.getWindowToken();
            if (ev.getX() > iArr2[0] && ev.getX() < iArr2[2] && ev.getY() > iArr2[1] && ev.getY() < iArr2[3]) {
                return true;
            }
        }
        return false;
    }
}
