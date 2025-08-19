package X;

import com.ss.android.image.BaseImageManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;

/* renamed from: X.1H1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2355341H1t extends TransmitThread {
    public CallbackRunnable _d_p;
    public final BaseImageManager u;
    public final /* synthetic */ C2355351H1u v;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final void LIZLLL() {
        System.currentTimeMillis();
        long cacheSize = this.u.getCacheSize();
        System.currentTimeMillis();
        this.v.getClass();
        this.v.f.set(cacheSize);
        C2355351H1u.k.set(0L);
        C2355351H1u c2355351H1u = this.v;
        c2355351H1u.g.post(c2355351H1u.i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2355341H1t(C2355351H1u c2355351H1u, BaseImageManager baseImageManager) {
        super("CacheSizeThread");
        this.v = c2355351H1u;
        this.u = baseImageManager;
    }
}
