package X;

import android.view.ViewGroup;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1G, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O1G implements InterfaceC616940O1p<ViewGroup.MarginLayoutParams, Object> {
    public static final C0O1G LIZ = new C0O1G();

    @Override // X.InterfaceC616940O1p
    public final ViewGroup.LayoutParams LIZJ(C0O1Z uiParam) {
        Intrinsics.checkNotNullParameter(uiParam, "uiParam");
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(uiParam.LIZ, uiParam.LIZIZ);
        C0O0M.LIZIZ(uiParam.LJFF, marginLayoutParams);
        return marginLayoutParams;
    }

    @Override // X.InterfaceC616940O1p
    public final void LIZIZ(Object obj, ViewGroup.LayoutParams lp, List allElements) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        Intrinsics.checkNotNullParameter(allElements, "allElements");
    }
}
