package X;

import android.content.Context;
import android.os.Build;
import android.widget.Toast;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SU7, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SU7 {
    public static Context LIZ;
    public static InterfaceC726260SUb LIZIZ = new InterfaceC726260SUb() { // from class: X.0SU8
        public static Toast LIZIZ;

        @Override // X.InterfaceC726260SUb
        public final void LIZ(String message, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(message, "message");
            if (Build.VERSION.SDK_INT < 28) {
                if (LIZIZ == null) {
                    LIZIZ = Toast.makeText(context, "", 0);
                }
                Toast toast = LIZIZ;
                if (toast != null) {
                    toast.setText(message);
                }
            } else {
                Toast toast2 = LIZIZ;
                if (toast2 != null) {
                    toast2.cancel();
                    LIZIZ = null;
                }
                Toast toastMakeText = Toast.makeText(context, "", 0);
                LIZIZ = toastMakeText;
                if (toastMakeText != null) {
                    toastMakeText.setText(message);
                }
            }
            Toast toast3 = LIZIZ;
            if (toast3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast3);
            }
        }
    };

    public static Context LIZ() {
        Context context = LIZ;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    @JvmStatic
    public static final void LIZJ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LIZIZ.LIZ(message, LIZ());
    }

    @JvmStatic
    public static final void LIZIZ(int i) {
        String string = LIZ().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZJ(string);
    }
}
