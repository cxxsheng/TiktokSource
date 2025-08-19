package X;

import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Wei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC832650Wei implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 a;

    public RunnableC832650Wei(Function0 function0) {
        this.a = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(this.a);
    }
}
