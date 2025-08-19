package X;

import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21174417mt implements InterfaceC21179317ng {
    public final C21174517mu LIZ;
    public final InterfaceC21186917ou LIZIZ;

    @Override // X.InterfaceC21179317ng
    public final C21174517mu getOrder() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        if ((this.LIZ.LJ.LIZIZ == Order.State.Accepted || this.LIZ.LJ.LIZIZ == Order.State.Transmitting) && this.LIZ.LIZLLL == this) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        if (LIZIZ()) {
            C21174517mu c21174517mu = this.LIZ;
            if (c21174517mu.LJ.LIZIZ == Order.State.Accepted) {
                c21174517mu.LIZLLL = null;
                c21174517mu.LJ.setValue(Order.State.Open);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("drop: order = ");
                sb.append(c21174517mu);
                C21223317um.LIZ("Recharge/OrderService", StringBuilderCache.release(sb));
                c21174517mu.LIZLLL();
            }
        }
    }

    @Override // X.InterfaceC21179317ng
    public final void Ng(Object obj) {
        if (LIZIZ()) {
            this.LIZ.LIZJ(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC21179317ng
    public final void Og(Object result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (LIZIZ()) {
            C21174517mu c21174517mu = this.LIZ;
            c21174517mu.getClass();
            if (!((Order.State) c21174517mu.LJ.LIZIZ).isClosed()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("progress: order = ");
                sb.append(c21174517mu);
                sb.append(", progress = ");
                sb.append(result);
                C21223317um.LIZ("Recharge/OrderService", StringBuilderCache.release(sb));
                c21174517mu.LJI.setValue(result);
            }
        }
    }

    @Override // X.InterfaceC21179317ng
    public final void Pg(InterfaceC21186917ou processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        if (LIZIZ()) {
            C21174517mu c21174517mu = this.LIZ;
            c21174517mu.getClass();
            if (c21174517mu.LJ.LIZIZ == Order.State.Accepted) {
                C21174417mt c21174417mt = new C21174417mt(c21174517mu, processor);
                c21174517mu.LIZLLL = c21174417mt;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("transfer: order = ");
                sb.append(c21174517mu);
                sb.append(", processor = ");
                sb.append(processor);
                C21223317um.LIZ("Recharge/OrderService", StringBuilderCache.release(sb));
                processor.LIZIZ(c21174517mu, c21174417mt);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC21179317ng
    public final void Rg(Object obj) {
        C21174517mu c21174517mu = this.LIZ;
        if (!((Order.State) c21174517mu.LJ.LIZIZ).isClosed()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transmit: order = ");
            sb.append(c21174517mu);
            sb.append(", result = ");
            sb.append(obj);
            C21223317um.LIZ("Recharge/OrderService", StringBuilderCache.release(sb));
            c21174517mu.LJFF = obj;
            c21174517mu.LJ.setValue(Order.State.Transmitting);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC21179317ng
    public final void Qg(Object result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (LIZIZ()) {
            C21174517mu c21174517mu = this.LIZ;
            c21174517mu.getClass();
            if (!((Order.State) c21174517mu.LJ.LIZIZ).isClosed()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("succeed: order = ");
                sb.append(c21174517mu);
                sb.append(", result = ");
                sb.append(result);
                C21223317um.LIZLLL("Recharge/OrderService", StringBuilderCache.release(sb));
                c21174517mu.LJFF = result;
                c21174517mu.LJ.setValue(Order.State.Successful);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC21179317ng
    public final void Sg(Object result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (LIZIZ()) {
            C21174517mu c21174517mu = this.LIZ;
            c21174517mu.getClass();
            if (!((Order.State) c21174517mu.LJ.LIZIZ).isClosed()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fail: order = ");
                sb.append(c21174517mu);
                sb.append(", result = ");
                sb.append(result);
                C21223317um.LJ("Recharge/OrderService", StringBuilderCache.release(sb), null);
                c21174517mu.LJFF = result;
                c21174517mu.LJ.setValue(Order.State.Failed);
            }
        }
    }

    public C21174417mt(C21174517mu order, InterfaceC21186917ou processor) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.LIZ = order;
        this.LIZIZ = processor;
    }
}
