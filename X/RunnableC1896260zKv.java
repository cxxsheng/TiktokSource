package X;

import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.context.SlcHook;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0zKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1896260zKv implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SlcRenderContext a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ String c;

    public RunnableC1896260zKv(SlcRenderContext slcRenderContext, Function0 function0, String str) {
        this.a = slcRenderContext;
        this.b = function0;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map<String, ? extends Object> map = (Map) this.b.invoke();
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null) {
            config.logEvent(this.c, map);
        }
        SlcHook hook = this.a.getHook();
        if (hook != null) {
            hook.LIZ(this.c, map);
        }
    }
}
