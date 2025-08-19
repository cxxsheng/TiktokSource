package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319001FjD extends AbstractC2318991FjC<AbstractC2319571Fk8> {
    /* JADX WARN: Illegal instructions before constructor call */
    public C2319001FjD(String taskType) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(taskType);
        sb.append("_task");
        super(StringBuilderCache.release(sb), "plugin_prepare_task_state");
    }
}
