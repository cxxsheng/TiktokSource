package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.dux.tools.ViewExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dsF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071240dsF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (ViewExtensionsKt.LJI(view)) {
            return;
        }
        ViewExtensionsKt.makeGone(view);
    }

    public static ViewTreeObserver LIZ(View view) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            boolValueOf = Boolean.valueOf(viewTreeObserver.isAlive());
        } else {
            boolValueOf = null;
        }
        if (!C0G0D.LIZLLL(boolValueOf)) {
            return null;
        }
        return viewTreeObserver;
    }
}
