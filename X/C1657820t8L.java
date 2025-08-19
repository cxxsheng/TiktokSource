package X;

import com.bytedance.android.horizon.util.HorizonExecutors;
import com.bytedance.android.horizon.vm.HorizonLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0t8L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657820t8L<T> extends HorizonLiveData<T> {
    public C1657820t8L() {
    }

    public C1657820t8L(T t2) {
        super(t2);
    }

    @Override // com.bytedance.android.horizon.vm.HorizonLiveData
    public final void LJI(T t2) {
        super.LJI(t2);
    }

    public final void LJII(final T t2) {
        HorizonExecutors.LIZ.post(new Runnable() { // from class: X.0t8M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.LJI(t2);
            }
        });
    }
}
