package X;

import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0NDW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NDW implements Runnable {
    public static final C0NDW a = new C0NDW();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        PitayaCoreFactory.getCore("1128").removeMessageHandler("aweme_ecom_preload");
    }
}
