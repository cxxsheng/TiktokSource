package X;

import android.os.Looper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0JGD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JGD extends TransmitHandler {
    public final List<C0JGN> r;
    public final C0JGL s;

    /* renamed from: t, reason: collision with root package name */
    public long f1619t;
    public boolean u;
    public final C0JGF v;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0JGF] */
    public C0JGD(C0JGL c0jgl, Looper looper, long j, List<C0JGN> list) {
        super(looper);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.r = copyOnWriteArrayList;
        this.v = new Runnable() { // from class: X.0JGF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList = new ArrayList(this.a.r);
                for (int i = 0; i < arrayList.size(); i++) {
                    C0JGN c0jgn = (C0JGN) arrayList.get(i);
                    c0jgn.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - c0jgn.c >= c0jgn.b) {
                        c0jgn.c = jCurrentTimeMillis;
                        c0jgn.LIZ();
                    }
                }
                this.a.s.LIZ(arrayList);
                C0JGD c0jgd = this.a;
                c0jgd.postDelayed(this, c0jgd.f1619t);
            }
        };
        this.s = c0jgl;
        this.f1619t = j;
        copyOnWriteArrayList.addAll(list);
    }
}
