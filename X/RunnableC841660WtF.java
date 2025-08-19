package X;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WtF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC841660WtF implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ EditText a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) C826900WPd.LIZLLL().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this.a, 1);
        }
    }

    public RunnableC841660WtF(EditText editText) {
        this.a = editText;
    }
}
