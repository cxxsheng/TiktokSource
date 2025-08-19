package X;

import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SZX, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SZX implements InterfaceC721760SCt {
    public ExecutorService LIZIZ;
    public final int LIZ = 1;
    public final ArrayDeque<Runnable> LIZJ = new ArrayDeque<>();
    public final ArrayDeque<Runnable> LIZLLL = new ArrayDeque<>();

    public final synchronized int LIZLLL() {
        return this.LIZLLL.size();
    }

    public final synchronized ExecutorService LIZIZ() {
        ExecutorService executorService;
        if (this.LIZIZ == null) {
            ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
            builderNewBuilder.LIZIZ = "VEImagePublishEditPresenter";
            builderNewBuilder.nThread(1);
            this.LIZIZ = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        }
        executorService = this.LIZIZ;
        Intrinsics.checkNotNull(executorService);
        return executorService;
    }

    public final void LIZJ() {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<Runnable> it = this.LIZJ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Runnable next = it.next();
                if (this.LIZLLL.size() >= this.LIZ) {
                    break;
                }
                it.remove();
                Intrinsics.checkNotNull(next);
                arrayList.add(next);
                this.LIZLLL.add(next);
            }
            LIZLLL();
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            LIZIZ().execute((Runnable) arrayList.get(i));
        }
    }

    @Override // X.InterfaceC721760SCt
    public final void LIZ(Runnable call) {
        Intrinsics.checkNotNullParameter(call, "call");
        synchronized (this) {
            if (!this.LIZLLL.remove(call)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        LIZJ();
    }
}
