package X;

import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Msr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC586620Msr implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ECMallFeed a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function0<Unit> d;

    public RunnableC586620Msr(ECMallFeed eCMallFeed, String str, boolean z, Function0<Unit> function0) {
        this.a = eCMallFeed;
        this.b = str;
        this.c = z;
        this.d = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJ(this.b, this.d, this.c);
    }
}
