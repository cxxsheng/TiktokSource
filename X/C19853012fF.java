package X;

import android.os.Looper;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12fF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19853012fF {
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static final C19853012fF LIZ = new C19853012fF();
    public static final LinkedBlockingQueue<Runnable> LIZIZ = new LinkedBlockingQueue<>();
    public static final ChoreographerFrameCallbackC19852812fD LJ = ChoreographerFrameCallbackC19852812fD.a;

    public static void LIZIZ() {
        if (LIZJ) {
            return;
        }
        LIZJ = true;
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            Choreographer choreographer = Choreographer.getInstance();
            Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance(...)");
            LIZLLL = C2272091Dpk.LIZ(choreographer, LJ);
            return;
        }
        QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.12fG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Choreographer choreographer2 = Choreographer.getInstance();
                Intrinsics.checkNotNullExpressionValue(choreographer2, "getInstance(...)");
                C19853012fF.LIZLLL = C2272091Dpk.LIZ(choreographer2, C19853012fF.LJ);
            }
        });
    }

    public static void LIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        LIZIZ.add(runnable);
        LIZIZ();
    }

    public static void LIZJ(Function0 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        QExecutor.INSTANCE.main().post(new RunnableC19852912fE(runnable));
    }

    public static void LJ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        LinkedBlockingQueue<Runnable> linkedBlockingQueue = LIZIZ;
        if (linkedBlockingQueue.contains(runnable)) {
            linkedBlockingQueue.remove(runnable);
        }
    }

    public static void LIZLLL(Function0 runnable, boolean z) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (z) {
            LIZJ(runnable);
        } else {
            LIZ(new RunnableC19852912fE(runnable));
        }
    }
}
