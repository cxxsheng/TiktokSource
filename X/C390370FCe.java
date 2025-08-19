package X;

import android.view.PointerIcon;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390370FCe {
    public static final C390370FCe LIZ = new C390370FCe();

    public final void LIZ(View view, InterfaceC390350FCc interfaceC390350FCc) {
        PointerIcon systemIcon;
        if (interfaceC390350FCc instanceof C1982407it) {
            interfaceC390350FCc.getClass();
            systemIcon = null;
        } else if (interfaceC390350FCc instanceof C0FCZ) {
            systemIcon = PointerIcon.getSystemIcon(view.getContext(), ((C0FCZ) interfaceC390350FCc).LIZIZ);
        } else {
            systemIcon = PointerIcon.getSystemIcon(view.getContext(), 1000);
        }
        if (!Intrinsics.areEqual(view.getPointerIcon(), systemIcon)) {
            view.setPointerIcon(systemIcon);
        }
    }
}
