package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444930HQa {
    public static final void LIZ(String tag, String s) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append("][");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append("] ");
        sb.append(s);
        ALog.d("UNSLIDABLE_FEED", StringBuilderCache.release(sb));
    }

    public static final void LIZIZ(String tag, String s) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append("][");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append("] ");
        sb.append(s);
        ALog.e("UNSLIDABLE_FEED", StringBuilderCache.release(sb));
    }

    public static final void LIZJ(String tag, String s, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append("][");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append("] ");
        sb.append(s);
        StringBuilderCache.release(sb);
        if (th == null) {
            ALog.e("UNSLIDABLE_FEED", s);
        } else {
            ALog.e("UNSLIDABLE_FEED", s, th);
        }
    }
}
