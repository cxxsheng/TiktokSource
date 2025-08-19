package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.17dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class CallableC21119117dy implements Callable<Unit> {
    public Disposable a;
    public final Function0<Unit> b;
    public final /* synthetic */ C21118917dw c;

    @Override // java.util.concurrent.Callable
    public final Unit call() {
        Disposable disposable;
        LinkedList<C21119217dz> linkedList;
        Disposable disposable2;
        Disposable disposable3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.c.b.tryLock()) {
        }
        try {
            try {
                this.b.invoke();
                InterfaceC21119317e0 interfaceC21119317e0 = this.c.p;
                if (interfaceC21119317e0 != null) {
                    interfaceC21119317e0.LIZIZ(jCurrentTimeMillis);
                }
                linkedList = this.c.e;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.anya.in.AnyaExecutor$WorkerCallable", "cal", "java/lang/Exception", ProfileManager.VERSION);
                this.c.LJIIIIZZ(e, "worker action exception");
                linkedList = this.c.e;
                synchronized (linkedList) {
                    if (C21112417ct.LIZIZ && (disposable2 = this.a) != null) {
                        this.c.f.remove(disposable2);
                    }
                    this.c.h = Boolean.TRUE;
                    this.c.g = false;
                    this.c.b.unlock();
                    this.c.LJFF();
                }
            }
            synchronized (linkedList) {
                if (C21112417ct.LIZIZ && (disposable3 = this.a) != null) {
                    this.c.f.remove(disposable3);
                }
                this.c.h = Boolean.TRUE;
                this.c.g = false;
                this.c.b.unlock();
                this.c.LJFF();
                C21118917dw c21118917dw = this.c;
                System.currentTimeMillis();
                c21118917dw.getClass();
                return Unit.INSTANCE;
            }
        } catch (Throwable th) {
            synchronized (this.c.e) {
                if (C21112417ct.LIZIZ && (disposable = this.a) != null) {
                    this.c.f.remove(disposable);
                }
                this.c.h = Boolean.TRUE;
                this.c.g = false;
                this.c.b.unlock();
                this.c.LJFF();
                C21118917dw c21118917dw2 = this.c;
                System.currentTimeMillis();
                c21118917dw2.getClass();
                throw th;
            }
        }
    }

    public CallableC21119117dy(C21118917dw c21118917dw, Function0<Unit> function0) {
        this.c = c21118917dw;
        this.b = function0;
    }
}
