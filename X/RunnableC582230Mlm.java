package X;

import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.model.NativeMallApiException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;

/* renamed from: X.0Mlm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC582230Mlm implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final /* synthetic */ ECMallFragment b;
    public final /* synthetic */ boolean c;

    @Override // java.lang.Runnable
    public final void run() throws NativeMallApiException {
        boolean z;
        ECHybridListEngine eCHybridListEngine;
        if (this.a) {
            return;
        }
        ECMallFragment eCMallFragment = this.b;
        if (!eCMallFragment.H2 && ((eCHybridListEngine = eCMallFragment.P0) == null || eCHybridListEngine.getData() == null)) {
            this.b.PV(this.c);
        } else {
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NFR c0nfr = C0NFR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("won't invoke handleCacheData, timestamp = ");
            sb.append(System.currentTimeMillis());
            sb.append(", isHomepageReceive = ");
            sb.append(this.b.H2);
            sb.append(", listDataIsNull = ");
            ECHybridListEngine eCHybridListEngine2 = this.b.P0;
            if (eCHybridListEngine2 != null && eCHybridListEngine2.getData() != null) {
                z = false;
            } else {
                z = true;
            }
            sb.append(z);
            ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb));
        }
        this.a = true;
    }

    public RunnableC582230Mlm(ECMallFragment eCMallFragment, boolean z) {
        this.b = eCMallFragment;
        this.c = z;
    }
}
