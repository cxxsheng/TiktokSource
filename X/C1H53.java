package X;

import rx.exceptions.Exceptions;
import rx.plugins.RxJavaHooks$12;
import rx.plugins.RxJavaHooks$16;

/* renamed from: X.1H53, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H53 {
    public final C1H55 LIZ;

    public C1H53(C1H55 c1h55) {
        RxJavaHooks$16 rxJavaHooks$16 = C2356161H4x.LIZLLL;
        if (rxJavaHooks$16 != null) {
            rxJavaHooks$16.call(c1h55);
            c1h55 = c1h55;
        }
        this.LIZ = c1h55;
    }

    public final void LIZ(InterfaceC2356841H7n interfaceC2356841H7n) throws Throwable {
        try {
            C1H55 c1h55 = this.LIZ;
            C1H52 c1h52 = C2356161H4x.LJI;
            if (c1h52 != null) {
                c1h52.call(this, c1h55);
                c1h55 = c1h55;
            }
            c1h55.call(interfaceC2356841H7n);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            th = th;
            Exceptions.throwIfFatal(th);
            RxJavaHooks$12 rxJavaHooks$12 = C2356161H4x.LJIIL;
            if (rxJavaHooks$12 != null) {
                rxJavaHooks$12.call(th);
                th = th;
            }
            C2356161H4x.LIZ(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
