package X;

import android.content.Context;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0D4I, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D4I implements Task {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;

    @Override // com.bytedance.android.ec.opt.asynctask.Task
    public final IReady policy() {
        return Policy.Companion.get().startup();
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        if (context != null) {
            KevaSpAopHook.getSharedPreferences(context, "js_kv_methods_20191113", 0);
        }
    }

    public C0D4I(Context context) {
        this.a = context;
    }
}
