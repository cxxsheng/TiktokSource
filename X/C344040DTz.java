package X;

import android.os.Handler;
import com.bytedance.android.ec.opt.asyncInflate.AsyncInflaterImpl;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344040DTz implements InflateTransaction {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final List<Pair<Integer, Integer>> LIZJ = new ArrayList();
    public final /* synthetic */ AsyncInflaterImpl LIZLLL;

    @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
    public final void commit() {
        if (this.LIZ) {
            if (this.LIZIZ) {
                final AsyncInflaterImpl asyncInflaterImpl = this.LIZLLL;
                asyncInflaterImpl.getClass();
                ShoppingAsyncTask.INSTANCE.run(new Task() { // from class: X.0DTy
                    public CallbackRunnable _d_p;

                    @Override // com.bytedance.android.ec.opt.asynctask.Task
                    public final IReady policy() {
                        return Policy.Companion.get().timeliness().heavy();
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((Handler) asyncInflaterImpl.g.getValue()).post(new AsyncInflaterImpl.InflateTask(asyncInflaterImpl, this));
                    }
                });
                return;
            }
            AsyncInflaterImpl asyncInflaterImpl2 = this.LIZLLL;
            asyncInflaterImpl2.getClass();
            AsyncInflaterImpl.InflateTask inflateTask = new AsyncInflaterImpl.InflateTask(asyncInflaterImpl2, this);
            ((ArrayList) asyncInflaterImpl2.e).add(inflateTask);
            ShoppingAsyncTask.INSTANCE.run(inflateTask);
            return;
        }
        AsyncInflaterImpl asyncInflaterImpl3 = this.LIZLLL;
        asyncInflaterImpl3.getClass();
        AsyncInflaterImpl.InflateTask inflateTask2 = new AsyncInflaterImpl.InflateTask(asyncInflaterImpl3, this);
        ((ArrayList) asyncInflaterImpl3.e).add(inflateTask2);
        ((Handler) asyncInflaterImpl3.f.getValue()).post(inflateTask2);
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
    public final InflateTransaction addTarget(int i) {
        this.LIZLLL.d.put(Integer.valueOf(i), "");
        ((ArrayList) this.LIZJ).add(TuplesKt.to(Integer.valueOf(i), 1));
        return this;
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
    public final InflateTransaction addTarget(int i, int i2) {
        this.LIZLLL.d.put(Integer.valueOf(i), "");
        ((ArrayList) this.LIZJ).add(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)));
        return this;
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
    public final InflateTransaction addTarget(int i, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZLLL.d.put(Integer.valueOf(i), name);
        ((ArrayList) this.LIZJ).add(TuplesKt.to(Integer.valueOf(i), 1));
        return this;
    }

    public C344040DTz(AsyncInflaterImpl asyncInflaterImpl, boolean z, boolean z2) {
        this.LIZLLL = asyncInflaterImpl;
        this.LIZ = z;
        this.LIZIZ = z2;
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.InflateTransaction
    public final InflateTransaction addTarget(int i, int i2, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZLLL.d.put(Integer.valueOf(i), name);
        ((ArrayList) this.LIZJ).add(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)));
        return this;
    }
}
