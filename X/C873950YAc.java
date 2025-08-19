package X;

import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;

/* renamed from: X.0YAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873950YAc {
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C0YAV c0yav) {
        LynxBaseUI lynxBaseUI;
        LynxContext lynxContext = null;
        if ((c0yav instanceof LynxBaseUI) && (lynxBaseUI = (LynxBaseUI) c0yav) != null) {
            lynxContext = lynxBaseUI.getLynxContext();
        }
        c0yav.tryBindSessionIdFromParent(lynxContext);
    }
}
