package X;

import Y.AObjectS158S0300000_37;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.ThinMemoryLeakFix;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0zQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899970zQu {
    public final ConcurrentHashMap<Class<?>, CopyOnWriteArrayList<InterfaceC1899980zQv<?>>> LIZ = new ConcurrentHashMap<>();

    public final void LIZJ(Object obj) {
        if (obj == null) {
            return;
        }
        LIZIZ(null, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void LIZ(Class<T> cls, InterfaceC1899980zQv<T> interfaceC1899980zQv) {
        List<InterfaceC1899980zQv<?>> listLIZLLL = LIZLLL(cls, true);
        Objects.requireNonNull(listLIZLLL);
        if (listLIZLLL.contains(interfaceC1899980zQv)) {
            return;
        }
        listLIZLLL.add(interfaceC1899980zQv);
    }

    public final List<InterfaceC1899980zQv<?>> LIZLLL(Class<?> cls, boolean z) {
        CopyOnWriteArrayList<InterfaceC1899980zQv<?>> copyOnWriteArrayListPutIfAbsent;
        CopyOnWriteArrayList<InterfaceC1899980zQv<?>> copyOnWriteArrayList = this.LIZ.get(cls);
        if (copyOnWriteArrayList == null && z && (copyOnWriteArrayListPutIfAbsent = this.LIZ.putIfAbsent(cls, (copyOnWriteArrayList = new CopyOnWriteArrayList<>()))) != null) {
            return copyOnWriteArrayListPutIfAbsent;
        }
        return copyOnWriteArrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(Class cls, Object obj) {
        if (obj == null) {
            return;
        }
        if (cls == null) {
            cls = obj.getClass();
        }
        while (cls != Object.class && cls != null) {
            List<InterfaceC1899980zQv<?>> listLIZLLL = LIZLLL(cls, false);
            if (listLIZLLL != null) {
                for (InterfaceC1899980zQv<?> interfaceC1899980zQv : listLIZLLL) {
                    if (!interfaceC1899980zQv.isMainThread()) {
                        try {
                            interfaceC1899980zQv.LIZ(obj);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.mem13", "cle1focla", "java/lang/Throwable", ProfileManager.VERSION);
                            Ensure.ensureNotReachHere(th, "clean ".concat(cls.getName()));
                        }
                    } else if (!((Boolean) ThinMemoryLeakFix.LIZ.getValue()).booleanValue()) {
                        C978530bSi c978530bSi = C978530bSi.LIZ;
                        AObjectS158S0300000_37 aObjectS158S0300000_37 = new AObjectS158S0300000_37(interfaceC1899980zQv, cls, obj, 1);
                        c978530bSi.getClass();
                        C978530bSi.LIZJ(aObjectS158S0300000_37);
                    } else {
                        WeakReference weakReference = new WeakReference(obj);
                        C978530bSi c978530bSi2 = C978530bSi.LIZ;
                        AObjectS158S0300000_37 aObjectS158S0300000_372 = new AObjectS158S0300000_37(weakReference, cls, interfaceC1899980zQv, 0);
                        c978530bSi2.getClass();
                        C978530bSi.LIZJ(aObjectS158S0300000_372);
                    }
                }
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                LIZIZ(cls2, obj);
            }
            cls = cls.getSuperclass();
        }
    }
}
