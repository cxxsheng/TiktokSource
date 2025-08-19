package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0JSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496460JSf {
    public static void LIZ(Activity activity) {
        AppBrandLogger.d("tmg_InputMethodUtil", "hideSoftKeyboard");
        if (activity != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getApplication().getSystemService("input_method");
            View currentFocus = activity.getCurrentFocus();
            if (currentFocus != null) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    public static void LIZJ(final View view, final Context context) {
        AppBrandLogger.d("tmg_InputMethodUtil", "showSoftKeyboard");
        System.currentTimeMillis();
        if (view.requestFocus()) {
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JSg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((InputMethodManager) context.getSystemService("input_method")).showSoftInput(view, 1);
                }
            });
        }
    }

    public static void LIZIZ(EditText editText, Context context) {
        AppBrandLogger.d("tmg_InputMethodUtil", "hideSoftKeyboard1");
        if (editText != null) {
            AppBrandLogger.d("tmg_InputMethodUtil", "hideSoftKeyboard1 mEditText != null");
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }
}
