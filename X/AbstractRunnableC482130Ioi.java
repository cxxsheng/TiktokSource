package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ioi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractRunnableC482130Ioi implements Runnable {
    public CallbackRunnable _d_p;
    public Condition a;
    public final String b;
    public final List<String> c;
    public final AtomicInteger d;

    public AbstractRunnableC482130Ioi() {
        this.d = new AtomicInteger(0);
        this.b = "bind_view";
        this.c = CollectionsKt__CollectionsKt.emptyList();
    }

    public final String toString() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{tag=");
        sb.append(this.b);
        sb.append(" depend=");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.c, null, null, null, 0, null, null, 63, null));
        sb.append(" count=");
        sb.append(this.d);
        sb.append(" sync=");
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AbstractRunnableC482130Ioi(List dependencies) {
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        this.d = new AtomicInteger(0);
        this.b = "environment_ready";
        this.c = dependencies;
    }

    public AbstractRunnableC482130Ioi(String tag, String dependency) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        this.d = new AtomicInteger(0);
        this.b = tag;
        this.c = CollectionsKt__CollectionsJVMKt.listOf(dependency);
    }
}
