package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544310LGg extends C1783510wP4 {
    public static final C544310LGg LIZJ = new C544310LGg();

    public C544310LGg() {
        super(C20845416av.LIZIZ, "");
    }

    public final void LJIIL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(", work in ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        LIZ(StringBuilderCache.release(sb));
    }

    public final void LJIILIIL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(", work in ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        LIZIZ("ImageTemplateProviderTask", StringBuilderCache.release(sb));
    }

    public final void LJIILJJIL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(", work in ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        LJ(StringBuilderCache.release(sb));
    }

    public final void LJIILL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(", work in ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        LJFF("ImageTemplateProviderTask", StringBuilderCache.release(sb));
    }
}
