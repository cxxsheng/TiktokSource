package X;

import android.os.Looper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class HandlerC493300JGb extends TransmitHandler {
    public final C0JGQ r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public final List<C0JGM> f1620t;
    public final RunnableC493290JGa u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0JGa] */
    public HandlerC493300JGb(C0JGC mPacker, Looper looper, long j, List initTasks) {
        super(looper);
        Intrinsics.checkNotNullParameter(mPacker, "mPacker");
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(initTasks, "initTasks");
        this.r = mPacker;
        this.s = j;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f1620t = copyOnWriteArrayList;
        this.u = new Runnable() { // from class: X.0JGa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList = new ArrayList(this.a.f1620t);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((C0JGM) arrayList.get(i)).LIZ();
                }
                this.a.r.LIZ(arrayList);
                HandlerC493300JGb handlerC493300JGb = this.a;
                handlerC493300JGb.postDelayed(this, handlerC493300JGb.s);
            }
        };
        copyOnWriteArrayList.addAll(initTasks);
    }
}
