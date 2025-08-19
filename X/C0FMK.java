package X;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;

/* renamed from: X.0FMK, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FMK {
    public static final C0FMK LIZ = new C0FMK();

    public final AutofillId LIZ(ViewStructure viewStructure) {
        return viewStructure.getAutofillId();
    }

    public final boolean LIZIZ(AutofillValue autofillValue) {
        return autofillValue.isDate();
    }

    public final boolean LIZJ(AutofillValue autofillValue) {
        return autofillValue.isList();
    }

    public final boolean LIZLLL(AutofillValue autofillValue) {
        return autofillValue.isText();
    }

    public final boolean LJ(AutofillValue autofillValue) {
        return autofillValue.isToggle();
    }

    public final CharSequence LJIIIIZZ(AutofillValue autofillValue) {
        return autofillValue.getTextValue();
    }

    public final void LJFF(ViewStructure viewStructure, String[] strArr) {
        viewStructure.setAutofillHints(strArr);
    }

    public final void LJII(ViewStructure viewStructure, int i) {
        viewStructure.setAutofillType(i);
    }

    public final void LJI(ViewStructure viewStructure, AutofillId autofillId, int i) {
        viewStructure.setAutofillId(autofillId, i);
    }
}
