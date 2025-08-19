package Y;

import X.InterfaceC1899980zQv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class AObjectS158S0300000_37 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS158S0300000_37 aObjectS158S0300000_37) {
        WeakReference weakReference = (WeakReference) aObjectS158S0300000_37.l0;
        InterfaceC1899980zQv interfaceC1899980zQv = (InterfaceC1899980zQv) aObjectS158S0300000_37.l1;
        Class cls = (Class) aObjectS158S0300000_37.l2;
        Object obj = weakReference.get();
        if (obj != null) {
            try {
                interfaceC1899980zQv.LIZ(obj);
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.mem13", "lambda$delayCleanWeak$1", "java/lang/Throwable", ProfileManager.VERSION);
                Ensure.ensureNotReachHere(th, "clean ".concat(cls.getName()));
                return null;
            }
        }
        return null;
    }

    public static final Object invoke$1(AObjectS158S0300000_37 aObjectS158S0300000_37) {
        InterfaceC1899980zQv interfaceC1899980zQv = (InterfaceC1899980zQv) aObjectS158S0300000_37.l0;
        Object obj = aObjectS158S0300000_37.l1;
        Class cls = (Class) aObjectS158S0300000_37.l2;
        try {
            interfaceC1899980zQv.LIZ(obj);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.mem13", "lambda$delayClean$0", "java/lang/Throwable", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(th, "clean ".concat(cls.getName()));
            return null;
        }
    }

    public AObjectS158S0300000_37(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj3;
        this.l2 = obj2;
    }
}
