package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0hkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220130hkO {
    public static Activity LIZ(Context context) {
        while (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static int LIZIZ(Context context) {
        return context.getResources().getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android"));
    }

    public static void LIZLLL(View view) {
        if (view != null) {
            view.getLayoutParams().height = LIZIZ(view.getContext());
        }
    }

    public static void LIZJ(Activity activity, View view) {
        if (activity != null && view != null) {
            ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static void LJ(final int i, final View view) {
        final InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
        if (!inputMethodManager.showSoftInput(view, i)) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0hkP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    inputMethodManager.showSoftInput(view, i);
                }
            }, 100L);
        }
    }
}
