package X;

import com.bytedance.android.livesdk.room.Task.base.LiveTask;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0BC0, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BC0<T extends LiveContext, R extends LiveContext> extends LiveTask {
    public T LJ;
    public R LJFF;

    public final R LJ() {
        R r = this.LJFF;
        if (r != null) {
            return r;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bizContext is null, please check your task init:");
        sb.append(taskID());
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public final T LJI() {
        T t2 = this.LJ;
        if (t2 != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liveContext is null, please check your task init:");
        sb.append(taskID());
        throw new RuntimeException(StringBuilderCache.release(sb));
    }
}
