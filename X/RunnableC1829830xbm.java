package X;

import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;

/* renamed from: X.0xbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1829830xbm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1829800xbj a;
    public final /* synthetic */ YataStoreData b;
    public final /* synthetic */ LinkedHashSet c;

    public RunnableC1829830xbm(C1829800xbj c1829800xbj, YataStoreData yataStoreData, LinkedHashSet linkedHashSet) {
        this.a = c1829800xbj;
        this.b = yataStoreData;
        this.c = linkedHashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJIIIIZZ(this.b, this.c);
    }
}
