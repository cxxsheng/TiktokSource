package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CtV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332220CtV {
    public static Integer LIZ(C332170CtQ it) {
        int i;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJIIIIZZ != null) {
            return 8;
        }
        if (it.LIZLLL != null) {
            return 2;
        }
        if (it.LIZ != null) {
            if (C337620D5h.LIZJ(it.LIZIZ)) {
                i = 7;
            } else if (C337620D5h.LIZJ(it.LJ)) {
                i = 5;
            } else {
                i = 1;
            }
            return Integer.valueOf(i);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Rect LIZIZ(android.view.View r3) {
        /*
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            boolean r0 = r3 instanceof com.facebook.drawee.view.GenericDraweeView
            if (r0 == 0) goto L2b
            r0 = r3
            com.facebook.drawee.view.DraweeView r0 = (com.facebook.drawee.view.DraweeView) r0
            if (r0 == 0) goto L2b
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r0.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            if (r0 == 0) goto L2b
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.getActualImageBounds(r1)
            float r0 = r1.width()
            int r2 = (int) r0
            float r0 = r1.height()
            int r1 = (int) r0
            if (r1 == 0) goto L2b
            if (r2 != 0) goto L33
        L2b:
            int r2 = r3.getWidth()
            int r1 = r3.getHeight()
        L33:
            r0 = 1
            android.graphics.Rect r0 = com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionUtils.LIZ(r3, r2, r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C332220CtV.LIZIZ(android.view.View):android.graphics.Rect");
    }
}
