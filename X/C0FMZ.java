package X;

import android.view.View;
import android.view.autofill.AutofillManager;

/* renamed from: X.0FMZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FMZ implements InterfaceC392640FKx {
    public final View LIZ;
    public final C392980FMf LIZIZ;
    public final AutofillManager LIZJ;

    public C0FMZ(View view, C392980FMf c392980FMf) {
        this.LIZ = view;
        this.LIZIZ = c392980FMf;
        AutofillManager autofillManager = (AutofillManager) view.getContext().getSystemService(AutofillManager.class);
        if (autofillManager != null) {
            this.LIZJ = autofillManager;
            view.setImportantForAutofill(1);
        } else {
            "Autofill service could not be located.".toString();
            throw new IllegalStateException("Autofill service could not be located.");
        }
    }
}
