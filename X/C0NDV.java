package X;

import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0NDV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NDV implements Runnable {
    public static final C0NDV a = new C0NDV();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        PitayaCoreFactory.getCore("2329").removeMessageHandler("lite_coupon_dispatch");
    }
}
