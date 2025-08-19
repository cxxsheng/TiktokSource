package X;

import android.view.View;
import android.widget.HorizontalScrollView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10qO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19412510qO {
    public final HorizontalScrollView LIZ;
    public final C19407810pd LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19407810pd LIZ() {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19412510qO.LIZ():X.10pd");
    }

    public C19412510qO(HorizontalScrollView scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        this.LIZIZ = new C19407810pd();
        this.LIZ = scrollView;
    }

    public static int LIZIZ(C19274810Md c19274810Md) {
        int left;
        View view;
        int left2 = c19274810Md.getLeft();
        Object parent = c19274810Md.getPointView().getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            left = view.getLeft();
        } else {
            left = 0;
        }
        return left2 + left;
    }
}
