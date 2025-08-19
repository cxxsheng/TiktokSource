package X;

import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.RequestLevel;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385391IJi<T> implements InterfaceC2385431IJm<T> {
    public final InterfaceC2385431IJm<T> LIZ;

    public C2385391IJi(C2385341IJd delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
    }

    @Override // X.InterfaceC2385431IJm
    public final void LIZ(final InterfaceC1101530ef6<T> consumer, final InterfaceC2385461IJp context, RequestLevel requestLevel) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestLevel, "requestLevel");
        ImThreadManager.LIZ().execute(new Runnable() { // from class: X.1IJk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                context.LIZ("InlineThreadHandoffProducer call next");
                InterfaceC2385431IJm<T> interfaceC2385431IJm = this.LIZ;
                final InterfaceC2385461IJp interfaceC2385461IJp = context;
                final InterfaceC1101530ef6<T> interfaceC1101530ef6 = consumer;
                interfaceC2385431IJm.LIZ(new InterfaceC1101530ef6<T>() { // from class: X.0efB
                    @Override // X.InterfaceC1101530ef6
                    public final void onResult(final T t2) {
                        final InterfaceC2385461IJp interfaceC2385461IJp2 = interfaceC2385461IJp;
                        final InterfaceC1101530ef6<T> interfaceC1101530ef62 = interfaceC1101530ef6;
                        C580930Mjg.LIZIZ(new Runnable() { // from class: X.0efA
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                interfaceC2385461IJp2.LIZ("InlineThreadHandoffProducer onResult");
                                interfaceC1101530ef62.onResult(t2);
                            }
                        });
                    }
                }, interfaceC2385461IJp, RequestLevel.FullFetch);
            }
        });
    }
}
