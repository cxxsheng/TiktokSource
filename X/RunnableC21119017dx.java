package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.17dx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class RunnableC21119017dx implements Runnable {
    public CallbackRunnable _d_p;
    public Disposable a;
    public final Function0<Unit> b;
    public final /* synthetic */ C21118917dw c;

    @Override // java.lang.Runnable
    public final void run() {
        Disposable disposable;
        LinkedList<C21119217dz> linkedList;
        Disposable disposable2;
        Disposable disposable3;
        this.c.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.c.b.tryLock()) {
        }
        try {
            try {
                this.b.invoke();
                InterfaceC21119317e0 interfaceC21119317e0 = this.c.p;
                if (interfaceC21119317e0 != null) {
                    interfaceC21119317e0.LIZ(jCurrentTimeMillis);
                }
                linkedList = this.c.e;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.anya.in.AnyaExecutor$UIRunnable", "ru", "java/lang/Exception", ProfileManager.VERSION);
                this.c.LJIIIIZZ(e, "ui action exception");
                linkedList = this.c.e;
                synchronized (linkedList) {
                    if (C21112417ct.LIZIZ && (disposable2 = this.a) != null) {
                        this.c.f.remove(disposable2);
                    }
                    this.c.h = Boolean.FALSE;
                    this.c.g = false;
                    this.c.b.unlock();
                    this.c.LJFF();
                }
            }
            synchronized (linkedList) {
                if (C21112417ct.LIZIZ && (disposable3 = this.a) != null) {
                    this.c.f.remove(disposable3);
                }
                this.c.h = Boolean.FALSE;
                this.c.g = false;
                this.c.b.unlock();
                this.c.LJFF();
            }
        } catch (Throwable th) {
            synchronized (this.c.e) {
                if (C21112417ct.LIZIZ && (disposable = this.a) != null) {
                    this.c.f.remove(disposable);
                }
                this.c.h = Boolean.FALSE;
                this.c.g = false;
                this.c.b.unlock();
                this.c.LJFF();
                throw th;
            }
        }
    }

    public RunnableC21119017dx(C21118917dw c21118917dw, Function0<Unit> function0) {
        this.c = c21118917dw;
        this.b = function0;
    }
}
