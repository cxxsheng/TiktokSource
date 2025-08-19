package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Psp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C663040Psp {
    public final List<Class<?>> LIZ = new ArrayList();
    public final List<AbstractC664780Pvd<?>> LIZIZ = new ArrayList();

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC664780Pvd LIZ(X.AbstractC664820Pvh r5) {
        /*
            r4 = this;
            java.lang.Class r3 = r5.getClass()
            java.util.List<java.lang.Class<?>> r0 = r4.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r2 = r0.indexOf(r3)
            r1 = -1
            if (r2 != r1) goto L2d
            r2 = 0
        L10:
            java.util.List<java.lang.Class<?>> r0 = r4.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r2 >= r0) goto L3a
            java.util.List<java.lang.Class<?>> r0 = r4.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r2)
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 != 0) goto L2d
            int r2 = r2 + 1
            goto L10
        L2d:
            if (r2 == r1) goto L3a
            java.util.List<X.0Pvd<?>> r0 = r4.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r2)
            X.0Pvd r0 = (X.AbstractC664780Pvd) r0
            return r0
        L3a:
            com.bytedance.android.live.liveinteract.plantform.commonwindow.diffutils.DifferNotFoundException r1 = new com.bytedance.android.live.liveinteract.plantform.commonwindow.diffutils.DifferNotFoundException
            java.lang.Class r0 = r5.getClass()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C663040Psp.LIZ(X.0Pvh):X.0Pvd");
    }

    public final <T extends AbstractC664820Pvh> void LIZIZ(Class<? extends T> cls, AbstractC664780Pvd<T> abstractC664780Pvd) {
        while (true) {
            int iIndexOf = ((ArrayList) this.LIZ).indexOf(cls);
            if (iIndexOf != -1) {
                ((ArrayList) this.LIZ).remove(iIndexOf);
                ((ArrayList) this.LIZIZ).remove(iIndexOf);
            } else {
                ((ArrayList) this.LIZ).add(cls);
                ((ArrayList) this.LIZIZ).add(abstractC664780Pvd);
                return;
            }
        }
    }
}
