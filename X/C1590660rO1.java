package X;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.publicscreen.ui.TextMessageLayoutManager;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rO1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590660rO1 implements InterfaceC1588360rKJ, WeakHandler.IHandler {
    public final DataCenter a;
    public final ViewGroup b;
    public final InterfaceC1590720rO7 c;
    public final C1588900rLB d;
    public final LinearLayoutManager e;
    public InterfaceC1590650rO0 f;
    public final Lazy g;
    public InterfaceC1590650rO0 h;

    public final WeakHandler LIZIZ() {
        return (WeakHandler) this.g.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 1) {
            LIZJ(null, false);
        }
    }

    @Override // X.InterfaceC1588360rKJ
    public final boolean LIZ(InterfaceC1590650rO0 interfaceC1590650rO0) {
        boolean zLIZJ;
        if (interfaceC1590650rO0 == null) {
            this.h = null;
            return false;
        }
        if (Intrinsics.areEqual(interfaceC1590650rO0, this.h)) {
            return false;
        }
        this.h = interfaceC1590650rO0;
        long jLJIIIIZZ = interfaceC1590650rO0.LJIIIIZZ();
        if (!interfaceC1590650rO0.LJ() && jLJIIIIZZ > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryPin type=");
            sb.append(interfaceC1590650rO0.getType());
            sb.append(" priority=");
            sb.append(interfaceC1590650rO0.getPriority());
            C1589570rMG.LIZ(StringBuilderCache.release(sb));
            InterfaceC1590650rO0 interfaceC1590650rO02 = this.f;
            if (interfaceC1590650rO02 != null) {
                if (interfaceC1590650rO02.getPriority() >= interfaceC1590650rO0.getPriority()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("pin failed. cur: type=");
                    sb2.append(interfaceC1590650rO02.getType());
                    sb2.append(" priority=");
                    sb2.append(interfaceC1590650rO02.getPriority());
                    C1589570rMG.LIZ(StringBuilderCache.release(sb2));
                } else {
                    zLIZJ = LIZJ(null, true);
                }
            } else {
                zLIZJ = false;
            }
            this.b.setVisibility(0);
            if (this.b.getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
            }
            View viewLJIIIZ = interfaceC1590650rO0.LJIIIZ(new C1589430rM2(this.b));
            if (viewLJIIIZ.getParent() == null) {
                this.b.addView(viewLJIIIZ);
            }
            interfaceC1590650rO0.LJFF(new C1588980rLJ(jLJIIIIZZ, viewLJIIIZ, this.a, this.d.e.LJIIL));
            final AbstractC1587520rIx<?> message = interfaceC1590650rO0.getMessage();
            if (zLIZJ) {
                LIZIZ().post(new Runnable() { // from class: X.0rO2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1590660rO1 c1590660rO1 = this.a;
                        AbstractC1587520rIx<?> abstractC1587520rIx = message;
                        c1590660rO1.getClass();
                        if (abstractC1587520rIx instanceof C1588430rKQ) {
                            c1590660rO1.c.LJJIIJZLJL(new C1578320r47(abstractC1587520rIx));
                        } else {
                            c1590660rO1.c.LJIILL(abstractC1587520rIx.LIZIZ);
                        }
                    }
                });
            } else if (message instanceof C1588430rKQ) {
                this.c.LJJIIJZLJL(new C1578320r47(message));
            } else {
                this.c.LJIILL(message.LIZIZ);
            }
            LIZIZ().sendEmptyMessageDelayed(1, jLJIIIIZZ);
            interfaceC1590650rO0.LIZ();
            this.f = interfaceC1590650rO0;
            return true;
        }
        return false;
    }

    public final boolean LIZJ(Boolean bool, boolean z) {
        boolean zLIZIZ;
        InterfaceC1590650rO0 interfaceC1590650rO0 = this.f;
        if (interfaceC1590650rO0 == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unpin. evict=");
        sb.append(z);
        sb.append(" type=");
        sb.append(interfaceC1590650rO0.getType());
        C1589570rMG.LIZ(StringBuilderCache.release(sb));
        interfaceC1590650rO0.LIZLLL(new C0ZPB(z, this.a));
        this.b.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
        if (bool != null) {
            zLIZIZ = bool.booleanValue();
        } else {
            zLIZIZ = interfaceC1590650rO0.LIZIZ();
        }
        if (zLIZIZ) {
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.e.findFirstVisibleItemPosition(), 0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("insert to message list. pos=");
            sb2.append(iCoerceAtLeast);
            C1589570rMG.LIZ(StringBuilderCache.release(sb2));
            this.c.LJJII(interfaceC1590650rO0.getMessage(), iCoerceAtLeast);
            this.d.notifyDataSetChanged();
        }
        this.f = null;
        if (z) {
            QmiHandler.removeMessages2(LIZIZ(), 1);
        }
        return zLIZIZ;
    }

    public C1590660rO1(DataCenter dataCenter, ViewGroup pinContainer, InterfaceC1590720rO7 presenter, C1588900rLB adapter, TextMessageLayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        this.a = dataCenter;
        this.b = pinContainer;
        this.c = presenter;
        this.d = adapter;
        this.e = layoutManager;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 297));
    }
}
