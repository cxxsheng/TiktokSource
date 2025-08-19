package X;

import com.bytedance.android.ec.sdk.plugin.PluginBridgeMethod$task$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC594060NBp implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 a;

    public RunnableC594060NBp(PluginBridgeMethod$task$1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        this.a.invoke();
    }
}
