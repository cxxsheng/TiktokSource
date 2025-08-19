package X;

import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.GroupOnFullLinkMobSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002760c5n extends ViewModel {
    public final boolean a;
    public RecyclerView b;
    public final Queue<C1002780c5p> c;
    public final Queue<C1002780c5p> d;
    public final Queue<InterfaceC1002810c5s> e;
    public final TransmitHandler f;
    public boolean g;
    public final C1002800c5r h;

    public C1002760c5n() {
        this(false);
    }

    public final void Zk1() {
        InterfaceC1002810c5s interfaceC1002810c5s = (InterfaceC1002810c5s) ((LinkedList) this.e).poll();
        if (interfaceC1002810c5s != null) {
            bl1(interfaceC1002810c5s);
        }
    }

    public final void destroy() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.unregisterAdapterDataObserver(this.h);
        }
        this.b = null;
    }

    public final void al1() {
        C1002780c5p c1002780c5p;
        int iHashCode;
        if ((!this.c.isEmpty()) && (c1002780c5p = (C1002780c5p) ((LinkedList) this.c).poll()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1002780c5p.LIZIZ = Long.valueOf(jCurrentTimeMillis);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRvDispatchDraw: ");
            InterfaceC1002810c5s interfaceC1002810c5s = c1002780c5p.LIZ;
            if (interfaceC1002810c5s != null) {
                iHashCode = interfaceC1002810c5s.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            sb.append("  ");
            sb.append(jCurrentTimeMillis);
            sb.append(' ');
            StringBuilderCache.release(sb);
            ((LinkedList) this.d).add(c1002780c5p);
            if (this.a && this.g) {
                this.g = false;
                new RunnableC1002770c5o(this).run();
            }
            InterfaceC1002810c5s interfaceC1002810c5s2 = c1002780c5p.LIZ;
            if (interfaceC1002810c5s2 != null) {
                interfaceC1002810c5s2.LIZ();
            }
        }
    }

    public final void cl1(InterfaceC1002810c5s drawListener) {
        Intrinsics.checkNotNullParameter(drawListener, "drawListener");
        if (!((LinkedList) this.e).contains(drawListener)) {
            ((LinkedList) this.e).add(drawListener);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0c5r] */
    public C1002760c5n(boolean z) {
        this.a = z;
        this.c = new LinkedList();
        this.d = new LinkedList();
        this.e = new LinkedList();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "C2FeedDrawMonitorHelper_<init>_handler");
        this.f = transmitHandler;
        this.h = new RecyclerView.AdapterDataObserver() { // from class: X.0c5r
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.Zk1();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                this.LIZ.Zk1();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                this.LIZ.Zk1();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                this.LIZ.Zk1();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                this.LIZ.Zk1();
            }
        };
    }

    public final void Yk1(RecyclerView recyclerView) {
        RecyclerView.Adapter adapter;
        RecyclerView.Adapter adapter2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init: ------>");
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        sb.append(adapter);
        StringBuilderCache.release(sb);
        if (recyclerView != null && (adapter2 = recyclerView.getAdapter()) != null) {
            adapter2.registerAdapterDataObserver(this.h);
        }
        this.b = recyclerView;
    }

    public final void bl1(InterfaceC1002810c5s interfaceC1002810c5s) {
        C1002780c5p c1002780c5p = new C1002780c5p(interfaceC1002810c5s);
        if (!((LinkedList) this.c).contains(c1002780c5p)) {
            ((LinkedList) this.c).add(c1002780c5p);
            if (((GroupOnFullLinkMobSetting.Config) GroupOnFullLinkMobSetting.LIZIZ.getValue()).getPostOpt()) {
                this.f.post(new Runnable() { // from class: X.0c5q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1002760c5n c1002760c5n = this.a;
                        c1002760c5n.f.post(new RunnableC1002770c5o(c1002760c5n));
                    }
                });
            } else {
                this.f.post(new RunnableC1002770c5o(this));
            }
        }
    }
}
