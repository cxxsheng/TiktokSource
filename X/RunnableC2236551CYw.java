package X;

import com.ss.android.ugc.aweme.minigame_api.merge.feed.MglFeedCardConfigUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CYw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class RunnableC2236551CYw implements Runnable {
    public static final RunnableC2236551CYw a = new RunnableC2236551CYw();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C2236531CYu c2236531CYu = C2236531CYu.a;
        AFLambdaS407S0000000_48 block = AFLambdaS407S0000000_48.get$arr$(95);
        Intrinsics.checkNotNullParameter(block, "block");
        MglFeedCardConfigUtil.getConfig(block);
    }
}
