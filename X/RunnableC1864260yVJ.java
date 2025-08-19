package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yVJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1864260yVJ implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final List<C1865900yXx<?>> b;

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(" di preload start");
        IMLog.i(StringBuilderCache.release(sb));
        Iterator<C1865900yXx<?>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
    }

    public RunnableC1864260yVJ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.a = tag;
        this.b = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(" start di collect");
        IMLog.i(StringBuilderCache.release(sb));
    }
}
