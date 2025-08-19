package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2272831Dqw<R> extends AbstractC2272821Dqv<R> {
    public CallbackRunnable _d_p;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f4750m;
    public final Function0<? extends R> n;

    @Override // X.InterfaceRunnableC2272951Dr8
    public final void onRelease() {
    }

    @Override // X.AbstractC2272821Dqv
    public final int LJII() {
        return this.k;
    }

    @Override // X.AbstractC2272821Dqv, X.InterfaceRunnableC2272951Dr8
    public final int getPriority() {
        return this.f4750m;
    }

    @Override // X.AbstractC2272821Dqv, X.InterfaceRunnableC2272951Dr8
    public final int getTaskType() {
        return this.l;
    }

    @Override // X.AbstractRunnableC2272891Dr2
    public final R LJFF() {
        return this.n.invoke();
    }

    public C2272831Dqw(int i, int i2, int i3, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.k = i;
        this.l = i2;
        this.f4750m = i3;
        this.n = action;
    }
}
