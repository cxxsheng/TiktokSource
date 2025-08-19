package X;

import android.text.Spannable;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ej4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2293431Ej4 extends InputConnectionWrapper {
    public InterfaceC2293641EjP LIZ;

    public C2293431Ej4() {
        super(null, true);
    }

    public static boolean LIZ(Spannable text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int composingSpanStart = BaseInputConnection.getComposingSpanStart(text);
        int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(text);
        if (composingSpanStart != -1 && composingSpanEnd != -1) {
            return true;
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent event) {
        InterfaceC2293641EjP interfaceC2293641EjP;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getKeyCode() == 67 && event.getAction() == 0 && (interfaceC2293641EjP = this.LIZ) != null) {
            Intrinsics.checkNotNull(interfaceC2293641EjP);
            if (interfaceC2293641EjP.LIZ()) {
                return true;
            }
        }
        return super.sendKeyEvent(event);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        return super.commitText(charSequence, i);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        return super.setComposingRegion(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        return super.setComposingText(charSequence, i);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        InterfaceC2293641EjP interfaceC2293641EjP;
        if (i == 1 && i2 == 0 && (interfaceC2293641EjP = this.LIZ) != null) {
            Intrinsics.checkNotNull(interfaceC2293641EjP);
            if (interfaceC2293641EjP.LIZ()) {
                return true;
            }
        }
        return super.deleteSurroundingText(i, i2);
    }
}
