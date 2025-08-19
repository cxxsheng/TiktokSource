package X;

import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HJC, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HJC implements C1HJY {
    public static final List<C1HJF<? extends InterfaceC2359841HJb>> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new C1HJF[]{new C1HJF<C1HJG<?, ?>>() { // from class: X.1HJD
        public final Class<C1HJG<?, ?>> LIZ = C1HJG.class;

        @Override // X.C1HJF
        public final Class<C1HJG<?, ?>> LIZ() {
            return this.LIZ;
        }

        @Override // X.C1HJF
        public final C1HJG<?, ?> LIZIZ(C874120YAt moduleManager) {
            Object next;
            Intrinsics.checkNotNullParameter(moduleManager, "moduleManager");
            Iterator<T> it = moduleManager.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC887880Ylb) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC887880Ylb)) {
                next = null;
            }
            InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
            if (interfaceC887880Ylb == null) {
                return null;
            }
            return new C1HJE(interfaceC887880Ylb);
        }
    }, new C1HJF<C1HJJ<?>>() { // from class: X.1HJB
        public final Class<C1HJJ<?>> LIZ = C1HJJ.class;

        @Override // X.C1HJF
        public final Class<C1HJJ<?>> LIZ() {
            return this.LIZ;
        }

        @Override // X.C1HJF
        public final C1HJJ<?> LIZIZ(C874120YAt moduleManager) {
            Object next;
            Intrinsics.checkNotNullParameter(moduleManager, "moduleManager");
            Iterator<T> it = moduleManager.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 == null) {
                return null;
            }
            return new C1HJA(interfaceC891850Ys0);
        }
    }});
    public final C874120YAt LIZIZ;

    public C1HJC(C874120YAt moduleManager) {
        Intrinsics.checkNotNullParameter(moduleManager, "moduleManager");
        this.LIZIZ = moduleManager;
        LogLevel logLevel = LogLevel.VERBOSE;
    }

    public final <T extends InterfaceC2359841HJb> T LIZ(Class<T> type) {
        Object next;
        T t2;
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<T> it = LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1HJF) next).LIZ(), type)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1HJF c1hjf = (C1HJF) next;
        if (c1hjf == null || (t2 = (T) c1hjf.LIZIZ(this.LIZIZ)) == null || !type.isAssignableFrom(t2.getClass())) {
            return null;
        }
        return t2;
    }
}
