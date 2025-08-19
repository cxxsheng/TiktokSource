package X;

import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C590350Mys {
    public final TransmitHandler LIZ;
    public final C590360Myt LIZIZ;
    public final RunnableC589860My5 LIZJ;
    public final LinkedList<AbstractRunnableC590370Myu> LIZLLL;
    public final LinkedList<AbstractRunnableC590370Myu> LJ;
    public Function2<? super Long, ? super Boolean, Unit> LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Myt] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0My5] */
    public C590350Mys() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECHLIdleManager_<init>_mainHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new MessageQueue.IdleHandler(this) { // from class: X.0Myt
            public final C590350Mys LIZ;

            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                AbstractRunnableC590370Myu abstractRunnableC590370MyuPoll = this.LIZ.LIZLLL.poll();
                if (abstractRunnableC590370MyuPoll == null) {
                    C590350Mys c590350Mys = this.LIZ;
                    c590350Mys.getClass();
                    Looper.myQueue().removeIdleHandler(c590350Mys.LIZIZ);
                    c590350Mys.LJIIIIZZ = false;
                    return true;
                }
                SystemClock.uptimeMillis();
                abstractRunnableC590370MyuPoll.run();
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(this, "IdleManager");
                this.LIZ = this;
            }
        };
        this.LIZJ = new Runnable(this) { // from class: X.0My5
            public CallbackRunnable _d_p;
            public final C590350Mys a;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractRunnableC590370Myu abstractRunnableC590370MyuPoll = this.a.LJ.poll();
                if (abstractRunnableC590370MyuPoll == null) {
                    return;
                }
                abstractRunnableC590370MyuPoll.run();
                if (!this.a.LJ.isEmpty()) {
                    this.a.LIZ.post(this);
                    return;
                }
                Function2<? super Long, ? super Boolean, Unit> function2 = this.a.LJFF;
                if (function2 != null) {
                    function2.invoke(Long.valueOf(System.currentTimeMillis()), Boolean.FALSE);
                }
                this.a.LJI = true;
            }

            {
                Intrinsics.checkNotNullParameter(this, "idleManager");
                this.a = this;
            }
        };
        this.LIZLLL = new LinkedList<>();
        this.LJ = new LinkedList<>();
    }

    public final void LIZJ() {
        Looper.myQueue().removeIdleHandler(this.LIZIZ);
        final String str = "default_group";
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZIZ("default_group");
        } else {
            this.LIZ.post(new Runnable() { // from class: X.0Myv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(str);
                }
            });
        }
        QmiHandler.removeCallbacks2(this.LIZ, this.LIZJ);
        this.LJ.clear();
    }

    public final void LIZ(AbstractRunnableC590370Myu abstractRunnableC590370Myu) {
        if (!this.LJIIIIZZ) {
            Looper.myQueue().removeIdleHandler(this.LIZIZ);
            Looper.myQueue().addIdleHandler(this.LIZIZ);
            this.LJIIIIZZ = true;
        }
        this.LIZLLL.offer(abstractRunnableC590370Myu);
    }

    public final void LIZIZ(String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        Iterator<AbstractRunnableC590370Myu> it = this.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractRunnableC590370Myu next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (Intrinsics.areEqual(next.a, group)) {
                it.remove();
            }
        }
    }
}
