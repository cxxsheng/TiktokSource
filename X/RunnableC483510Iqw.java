package X;

import com.minigame.merge.miniapphost.process.InteractHostProcessProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC483510Iqw implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    public RunnableC483510Iqw(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InteractHostProcessProvider interactHostProcessProviderLIZ = C483500Iqv.LIZ();
        String str = this.a;
        Intrinsics.checkNotNull(str);
        interactHostProcessProviderLIZ.saveSidJson(str, this.b);
    }
}
