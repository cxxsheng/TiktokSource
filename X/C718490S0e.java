package X;

import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0S0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718490S0e {
    /* JADX WARN: Type inference failed for: r0v5, types: [T, X.0Gjb] */
    public static InterfaceC428000Gjb LIZ(Context context, Integer num, Integer num2, List buttons, DialogInterfaceOnDismissListenerC753220TZt dialogInterfaceOnDismissListenerC753220TZt) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        C05EE c05ee = new C05EE(context);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Iterator it = buttons.iterator();
        while (it.hasNext()) {
            C718500S0f c718500S0f = (C718500S0f) it.next();
            c05ee.LIZJ(new C05EF(1, c718500S0f.LIZ, c718500S0f.LIZIZ, c718500S0f.LIZJ, c718500S0f.LIZLLL, new ALambdaS490S0200000_17(c718500S0f, (C718500S0f) objectRef, (Ref.ObjectRef<InterfaceC428000Gjb>) 385), 32));
        }
        C1DRD c1drd = new C1DRD();
        if (num != null) {
            String string = context.getApplicationContext().getString(num.intValue());
            if (string != null && string.length() > 0) {
                c1drd.LIZ.LIZIZ = string;
            }
        }
        if (num2 != null) {
            String string2 = context.getApplicationContext().getString(num2.intValue());
            if (string2 != null && string2.length() > 0) {
                c1drd.LIZ.LIZ = string2;
            }
        }
        c1drd.LIZJ(c05ee);
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LJIILJJIL = false;
        c2260271DSc.LJIIZILJ = false;
        c2260271DSc.LJIILL = true;
        c2260271DSc.LJIJJ = dialogInterfaceOnDismissListenerC753220TZt;
        ?? LIZ = CreativeStyleDialogFactory.LIZ(context, 1216, c1drd);
        objectRef.element = LIZ;
        return LIZ;
    }
}
