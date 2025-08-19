package X;

import android.graphics.Point;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184331AUa {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static Point LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof InterfaceC2184341AUb) {
            return ((InterfaceC2184341AUb) view).getCenterPoint();
        }
        return C903520ZPv.LIZ(view);
    }
}
