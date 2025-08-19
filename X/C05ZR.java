package X;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.fragment.app.Fragment;
import com.bytedance.dataplatform.panel.ExperimentActivity;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.05ZR, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05ZR implements TextWatcher {
    public final /* synthetic */ ExperimentActivity a;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public C05ZR(ExperimentActivity experimentActivity) {
        this.a = experimentActivity;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        QmiHandler.removeCallbacksAndMessages2(this.a.c, null);
        final String string = editable.toString();
        this.a.c.postDelayed(new Runnable() { // from class: X.05ZQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (Fragment fragment : this.b.a.getSupportFragmentManager().getFragments()) {
                    if (fragment instanceof C05ZP) {
                        ((C05ZP) fragment).uV(string);
                    }
                }
            }
        }, 1000L);
    }
}
