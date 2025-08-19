package X;

import android.view.View;
import android.view.autofill.AutofillManager;

/* renamed from: X.0FMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393070FMo extends AutofillManager.AutofillCallback {
    public static final C393070FMo LIZ = new C393070FMo();

    public final void LIZ(C0FMZ c0fmz) {
        c0fmz.LIZJ.registerCallback(this);
    }

    public final void LIZIZ(C0FMZ c0fmz) {
        c0fmz.LIZJ.unregisterCallback(this);
    }

    @Override // android.view.autofill.AutofillManager.AutofillCallback
    public void onAutofillEvent(View view, int i, int i2) {
        super.onAutofillEvent(view, i, i2);
    }
}
