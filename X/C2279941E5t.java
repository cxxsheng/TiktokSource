package X;

import com.ss.android.ugc.aweme.rips.DuplicateDIException;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2279941E5t implements InterfaceC2279861E5l {
    public final C2279951E5u LIZ;
    public final C2279951E5u LIZIZ;
    public final Function1<Class<? extends RipsServiceLogic>, RipsServiceLogic> LIZJ;

    @Override // X.InterfaceC1866910yZa
    public final void clear() {
        C2279951E5u c2279951E5u = this.LIZ;
        c2279951E5u.LIZ.clear();
        c2279951E5u.LIZIZ.clear();
        C2279951E5u c2279951E5u2 = this.LIZIZ;
        c2279951E5u2.LIZ.clear();
        c2279951E5u2.LIZIZ.clear();
    }

    @Override // X.InterfaceC1866910yZa
    public final <T> void LJFF(T t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        RipsDslKt.exposeApi(this.LIZ, t2);
    }

    @Override // X.InterfaceC2279861E5l
    public <T> T LJIIIIZZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.LIZ.LIZIZ(clazz, null);
    }

    @Override // X.InterfaceC2279861E5l
    public <T> T getService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.LIZ.LIZ(clazz, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2279941E5t(Function1<? super Class<? extends RipsServiceLogic>, ? extends RipsServiceLogic> serviceLogicProvider) {
        Intrinsics.checkNotNullParameter(serviceLogicProvider, "serviceLogicProvider");
        this.LIZJ = serviceLogicProvider;
        this.LIZ = new C2279951E5u(serviceLogicProvider);
        this.LIZIZ = new C2279951E5u(serviceLogicProvider);
    }

    @Override // X.InterfaceC1866910yZa
    public final void LIZIZ(RipsServiceLogic t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        for (Class<?> superclass = t2.getClass(); superclass != null && (!Intrinsics.areEqual(superclass, RipsServiceLogic.class)); superclass = superclass.getSuperclass()) {
            this.LIZ.LIZLLL(superclass, t2, null);
        }
    }

    @Override // X.InterfaceC2279861E5l
    public <T> T LIZ(Class<T> clazz, String str) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.LIZIZ.LIZIZ(clazz, str);
    }

    @Override // X.InterfaceC2279861E5l
    public <T> T get(Class<T> clazz, String str) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.LIZIZ.LIZ(clazz, str);
    }

    @Override // X.InterfaceC1866910yZa
    public InterfaceC1867400yaN LIZLLL(Class clazz, Object t2, String str) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(t2, "t");
        return this.LIZIZ.LIZLLL(clazz, t2, str);
    }

    @Override // X.InterfaceC1866910yZa
    public <T> void LJII(Class<T> clazz, String str, Function0<? extends T> t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(t2, "t");
        C2279951E5u c2279951E5u = this.LIZIZ;
        c2279951E5u.getClass();
        C550401yV c550401yV = new C550401yV(str, clazz);
        if (c2279951E5u.LIZIZ.putIfAbsent(c550401yV, t2) != null && (!Intrinsics.areEqual(r0, t2))) {
            throw new DuplicateDIException(clazz);
        }
        InterfaceC1728480uyJ.LIZ.LIZ().execute(new C1E60(c2279951E5u, t2, clazz, c550401yV));
    }
}
