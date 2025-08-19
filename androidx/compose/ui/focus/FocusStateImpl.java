package androidx.compose.ui.focus;

import X.C0FLC;
import X.InterfaceC372160Ebj;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes54.dex */
public enum FocusStateImpl implements InterfaceC372160Ebj {
    Active,
    ActiveParent,
    Captured,
    Inactive;

    public boolean getHasFocus() {
        int i = C0FLC.LIZ[ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        if (i == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean isCaptured() {
        int i = C0FLC.LIZ[ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2 && i != 3 && i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return false;
    }

    @Override // X.InterfaceC372160Ebj
    public boolean isFocused() {
        int i = C0FLC.LIZ[ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        if (i != 3 && i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return false;
    }
}
