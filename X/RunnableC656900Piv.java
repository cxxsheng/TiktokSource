package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Piv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC656900Piv implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C656890Piu a;

    public RunnableC656900Piv(C656890Piu c656890Piu) {
        this.a = c656890Piu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSizeTask run w:");
        sb.append(this.a.getMeasuredWidth());
        sb.append(", h:");
        sb.append(this.a.getMeasuredHeight());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C656890Piu.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        C656890Piu c656890Piu = this.a;
        Iterator<Function2<Integer, Integer, Unit>> it = c656890Piu.b.iterator();
        while (it.hasNext()) {
            it.next().invoke(Integer.valueOf(c656890Piu.getMeasuredWidth()), Integer.valueOf(c656890Piu.getMeasuredHeight()));
        }
        this.a.b.clear();
    }
}
