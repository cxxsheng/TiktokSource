package X;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnectionWrapper;

/* renamed from: X.11y6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19715111y6 extends InputConnectionWrapper {
    public InterfaceC19715011y5 LIZ;

    public C19715111y6() {
        super(null, true);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        InterfaceC19715011y5 interfaceC19715011y5;
        if (keyEvent != null && keyEvent.getKeyCode() == 67 && keyEvent.getAction() == 0 && (interfaceC19715011y5 = this.LIZ) != null && interfaceC19715011y5.onBack()) {
            return true;
        }
        return super.sendKeyEvent(keyEvent);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        InterfaceC19715011y5 interfaceC19715011y5;
        if (i == 1 && i2 == 0 && (interfaceC19715011y5 = this.LIZ) != null && interfaceC19715011y5.onBack()) {
            return true;
        }
        return super.deleteSurroundingText(i, i2);
    }
}
