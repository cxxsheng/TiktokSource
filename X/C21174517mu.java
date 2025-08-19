package X;

import com.bytedance.android.live.recharge.order.BusinessType;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21174517mu implements Order {
    public final AbstractC21156117jw LIZ;
    public final C21167817lp LIZIZ;
    public final ArrayDeque<InterfaceC21186917ou> LIZJ;
    public C21174417mt LIZLLL;
    public final C21158117kG LJ;
    public Object LJFF;
    public final C21158117kG LJI;

    @Override // com.bytedance.android.live.recharge.order.Order
    public final C21167817lp LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.recharge.order.Order
    public final AbstractC21156117jw getDeal() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.recharge.order.Order
    public final C21158117kG getProgress() {
        return this.LJI;
    }

    @Override // com.bytedance.android.live.recharge.order.Order
    public final Object getResult() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.live.recharge.order.Order
    public final C21158117kG getState() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Order@");
        sb.append(C21184917oa.LIZ(this));
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL() {
        InterfaceC21186917ou interfaceC21186917ouRemoveFirstOrNull;
        if (this.LJ.LIZIZ == Order.State.Open && (interfaceC21186917ouRemoveFirstOrNull = this.LIZJ.removeFirstOrNull()) != null) {
            C21174417mt c21174417mt = new C21174417mt(this, interfaceC21186917ouRemoveFirstOrNull);
            this.LIZLLL = c21174417mt;
            this.LJ.setValue(Order.State.Accepted);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryInvokeNextProcessor: order = ");
            sb.append(this);
            sb.append(", processor = ");
            sb.append(interfaceC21186917ouRemoveFirstOrNull);
            C21223317um.LIZ("Recharge/OrderService", StringBuilderCache.release(sb));
            interfaceC21186917ouRemoveFirstOrNull.LIZIZ(this, c21174417mt);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(InterfaceC21186917ou processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        if (((Order.State) this.LJ.LIZIZ).isClosed()) {
            return;
        }
        this.LIZJ.add(processor);
        LIZLLL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(Object obj) {
        if (((Order.State) this.LJ.LIZIZ).isClosed()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel: order = ");
        sb.append(this);
        sb.append(", result = ");
        sb.append(obj);
        C21223317um.LIZLLL("Recharge/OrderService", StringBuilderCache.release(sb));
        this.LJFF = obj;
        this.LJ.setValue(Order.State.Canceled);
    }

    public C21174517mu(AbstractC21156117jw deal, C21167817lp entranceParams, BusinessType businessType) {
        Intrinsics.checkNotNullParameter(deal, "deal");
        Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        this.LIZ = deal;
        this.LIZIZ = entranceParams;
        this.LIZJ = new ArrayDeque<>();
        this.LJ = new C21158117kG(Order.State.Open);
        this.LJI = new C21158117kG(C21191217pb.LIZ);
    }
}
