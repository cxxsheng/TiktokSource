package X;

import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SZY, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SZY implements InterfaceC721760SCt {
    public static ExecutorService LIZJ;
    public static final C0SZY LIZ = new C0SZY();
    public static final int LIZIZ = 2;
    public static final ArrayDeque<Runnable> LIZLLL = new ArrayDeque<>();
    public static final ArrayDeque<Runnable> LJ = new ArrayDeque<>();

    public final synchronized int LJ() {
        return LJ.size();
    }

    public final synchronized ExecutorService LIZJ() {
        ExecutorService executorService;
        if (LIZJ == null) {
            ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
            builderNewBuilder.LIZIZ = "VEImagePublishEditPresenter";
            builderNewBuilder.nThread(2);
            LIZJ = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        }
        executorService = LIZJ;
        Intrinsics.checkNotNull(executorService);
        return executorService;
    }

    public final void LIZLLL() {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<Runnable> it = LIZLLL.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Runnable next = it.next();
                ArrayDeque<Runnable> arrayDeque = LJ;
                if (arrayDeque.size() >= LIZIZ) {
                    break;
                }
                it.remove();
                Intrinsics.checkNotNull(next);
                arrayList.add(next);
                arrayDeque.add(next);
            }
            LIZ.LJ();
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            LIZJ().execute((Runnable) arrayList.get(i));
        }
    }

    @Override // X.InterfaceC721760SCt
    public final void LIZ(Runnable call) {
        Intrinsics.checkNotNullParameter(call, "call");
        ArrayDeque<Runnable> arrayDeque = LJ;
        synchronized (this) {
            if (!arrayDeque.remove(call)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        LIZLLL();
    }

    public final void LIZIZ(Runnable call) {
        Intrinsics.checkNotNullParameter(call, "call");
        synchronized (this) {
            LIZLLL.add(call);
        }
        LIZLLL();
    }
}
