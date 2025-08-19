package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0kCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class ViewOnFocusChangeListenerC1314630kCo implements View.OnFocusChangeListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ View.OnFocusChangeListener b;
    public final /* synthetic */ AbstractC1314610kCm c;

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0kCp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.c.getActivity() == null || !this.a.c.isViewValid() || !this.a.c.isActive()) {
                    return;
                }
                ((InputMethodManager) this.a.c.getActivity().getSystemService("input_method")).showSoftInput(this.a.a, 1);
            }
        });
        View.OnFocusChangeListener onFocusChangeListener = this.b;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z);
        }
    }

    public ViewOnFocusChangeListenerC1314630kCo(AbstractC1314610kCm abstractC1314610kCm, View view, View.OnFocusChangeListener onFocusChangeListener) {
        this.c = abstractC1314610kCm;
        this.a = view;
        this.b = onFocusChangeListener;
    }
}
