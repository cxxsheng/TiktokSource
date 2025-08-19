package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.09Iz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2392609Iz<T> {
    public final Function0<T> LIZ;
    public volatile Object LIZIZ;
    public final C2392609Iz<T> LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final T LIZ() {
        /*
            r6 = this;
            r5 = 0
            java.lang.Object r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L26
            X.09J0 r2 = X.C09J0.LIZ     // Catch: java.lang.Throwable -> L26
            if (r0 == r2) goto Lb
            if (r0 == 0) goto La
            return r0
        La:
            return r5
        Lb:
            X.09Iz<T> r1 = r6.LIZJ     // Catch: java.lang.Throwable -> L26
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L26
            java.lang.Object r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L23
            if (r0 == r2) goto L13
            goto L1e
        L13:
            kotlin.jvm.functions.Function0<T> r0 = r6.LIZ     // Catch: java.lang.Throwable -> L23
            java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L20
            r6.LIZIZ = r0     // Catch: java.lang.Throwable -> L23
            goto L21
        L1e:
            if (r0 != 0) goto L21
        L20:
            r0 = r5
        L21:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L26
            return r0
        L23:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L26
            throw r0     // Catch: java.lang.Throwable -> L26
        L26:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.lv.th.ut.try3"
            java.lang.String r2 = "gva"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r6.LIZIZ = r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2392609Iz.LIZ():java.lang.Object");
    }

    public final Object LIZIZ(KProperty kProperty) {
        Intrinsics.checkNotNullParameter(kProperty, "kProperty");
        return LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2392609Iz(Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ = block;
        this.LIZIZ = C09J0.LIZ;
        this.LIZJ = this;
    }
}
