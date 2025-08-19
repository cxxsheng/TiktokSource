package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.WeakHashMap;

/* renamed from: X.0zQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1900020zQz {
    public static final Object LIZJ = new Object();
    public final WeakHashMap<Fragment, Object> LIZ = new WeakHashMap<>();
    public final WeakHashMap<View, Object> LIZIZ = new WeakHashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean LIZ() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.WeakHashMap<android.view.View, java.lang.Object> r0 = r1.LIZIZ     // Catch: java.lang.Throwable -> L16
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L13
            java.util.WeakHashMap<androidx.fragment.app.Fragment, java.lang.Object> r0 = r1.LIZ     // Catch: java.lang.Throwable -> L16
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            monitor-exit(r1)
            return r0
        L16:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1900020zQz.LIZ():boolean");
    }
}
