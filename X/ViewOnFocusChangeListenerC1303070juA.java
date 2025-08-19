package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0juA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class ViewOnFocusChangeListenerC1303070juA implements View.OnFocusChangeListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ View.OnFocusChangeListener b;
    public final /* synthetic */ AmeSSActivity c;

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0juB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InputMethodManager inputMethodManager;
                if (this.a.c.isViewValid() && (inputMethodManager = (InputMethodManager) this.a.c.getSystemService("input_method")) != null) {
                    inputMethodManager.showSoftInput(this.a.a, 1);
                }
            }
        });
        View.OnFocusChangeListener onFocusChangeListener = this.b;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z);
        }
    }

    public ViewOnFocusChangeListenerC1303070juA(AmeSSActivity ameSSActivity, View view, View.OnFocusChangeListener onFocusChangeListener) {
        this.c = ameSSActivity;
        this.a = view;
        this.b = onFocusChangeListener;
    }
}
