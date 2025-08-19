package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E36, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E36 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0E37 a;

    public C0E36(C0E37 c0e37) {
        this.a = c0e37;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (this.a.LIZIZ.size() > 0) {
            final InterfaceC362450E2u interfaceC362450E2uPoll = this.a.LIZIZ.poll();
            if (interfaceC362450E2uPoll != null) {
                final C0E37 c0e37 = this.a;
                if (c0e37.LIZ.isEmpty()) {
                    c0e37.LIZJ.post(new Runnable() { // from class: X.0E30
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0E34 c0e34;
                            interfaceC362450E2uPoll.init();
                            InterfaceC362450E2u interfaceC362450E2u = interfaceC362450E2uPoll;
                            Intrinsics.checkNotNull(interfaceC362450E2u, "null cannot be cast to non-null type com.bytedance.android.shopping.yata.biz.popup.PopupCard");
                            C362460E2v c362460E2v = (C362460E2v) interfaceC362450E2u;
                            C0E37 queue = c0e37;
                            c362460E2v.getClass();
                            Intrinsics.checkNotNullParameter(queue, "queue");
                            c362460E2v.LIZLLL = queue;
                            ViewOnClickListenerC362470E2w viewOnClickListenerC362470E2w = ((C362460E2v) interfaceC362450E2uPoll).LJI;
                            if (viewOnClickListenerC362470E2w != null && (c0e34 = viewOnClickListenerC362470E2w.d) != null) {
                                c0e34.LIZ(viewOnClickListenerC362470E2w.b, new RunnableC362480E2x(viewOnClickListenerC362470E2w));
                            }
                        }
                    });
                    c0e37.LIZ.offer(interfaceC362450E2uPoll);
                } else {
                    if (c0e37.LIZ.size() > 10) {
                        Object objLast = CollectionsKt___CollectionsKt.last(c0e37.LIZ);
                        Intrinsics.checkNotNullExpressionValue(objLast, "last(...)");
                        final InterfaceC362450E2u interfaceC362450E2u = (InterfaceC362450E2u) objLast;
                        if (c0e37.LIZ.remove(interfaceC362450E2u)) {
                            c0e37.LIZJ.post(new Runnable() { // from class: X.0E35
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    interfaceC362450E2u.dismiss();
                                }
                            });
                        }
                    }
                    c0e37.LIZJ.post(new Runnable() { // from class: X.0E30
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0E34 c0e34;
                            interfaceC362450E2uPoll.init();
                            InterfaceC362450E2u interfaceC362450E2u2 = interfaceC362450E2uPoll;
                            Intrinsics.checkNotNull(interfaceC362450E2u2, "null cannot be cast to non-null type com.bytedance.android.shopping.yata.biz.popup.PopupCard");
                            C362460E2v c362460E2v = (C362460E2v) interfaceC362450E2u2;
                            C0E37 queue = c0e37;
                            c362460E2v.getClass();
                            Intrinsics.checkNotNullParameter(queue, "queue");
                            c362460E2v.LIZLLL = queue;
                            ViewOnClickListenerC362470E2w viewOnClickListenerC362470E2w = ((C362460E2v) interfaceC362450E2uPoll).LJI;
                            if (viewOnClickListenerC362470E2w != null && (c0e34 = viewOnClickListenerC362470E2w.d) != null) {
                                c0e34.LIZ(viewOnClickListenerC362470E2w.b, new RunnableC362480E2x(viewOnClickListenerC362470E2w));
                            }
                        }
                    });
                    c0e37.LIZ.offer(interfaceC362450E2uPoll);
                }
            }
        }
    }
}
